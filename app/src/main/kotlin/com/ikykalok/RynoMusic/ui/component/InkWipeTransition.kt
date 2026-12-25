package com.ikykalok.RynoMusic.ui.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.changedToDownIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.toggleableState
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.ikykalok.RynoMusic.ui.theme.NothingRed
import com.ikykalok.RynoMusic.ui.theme.isNothingTheme
import com.ikykalok.RynoMusic.ui.theme.isNotypeTheme
import com.ikykalok.RynoMusic.ui.theme.nothing
import com.ikykalok.RynoMusic.ui.theme.notype
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val InkFlowEasing = CubicBezierEasing(0.25f, 0.82f, 0.38f, 1.0f)

val LocalInkWipeController =
  staticCompositionLocalOf<InkWipeController?> { null }

internal data class InkDropletSpec(
  val angleRad: Float,
  val leadMultiplier: Float,
  val radiusDp: Float,
  val appearAt: Float,
  val swallowAt: Float,
  val aspect: Float,
)

@Stable
class InkWipeController(
  val graphicsLayer: GraphicsLayer,
  private val scope: CoroutineScope,
  initialEnabled: Boolean,
  initialDurationMs: Int,
) {
  var isEnabled by mutableStateOf(initialEnabled)
  var durationMs by mutableStateOf(initialDurationMs.coerceIn(100, 5000))

  internal var snapshot by mutableStateOf<ImageBitmap?>(null)
    private set

  internal var originInRoot by mutableStateOf(Offset.Unspecified)
    private set

  internal var progress by mutableFloatStateOf(0f)
    private set

  internal var animSeed by mutableLongStateOf(0L)
    private set

  internal var droplets by mutableStateOf<List<InkDropletSpec>>(emptyList())
    private set

  private var activeJob: Job? = null
  private val animatable = Animatable(0f)

  fun trigger(
    tapOriginInRoot: Offset,
    applyChange: () -> Unit,
  ) {
    if (!isEnabled) {
      activeJob?.cancel()
      detachAndRecycleSnapshot()
      applyChange()
      return
    }

    val targetDuration = durationMs.coerceIn(100, 5000)
    val oldJob = activeJob
    activeJob =
      scope.launch {
        oldJob?.cancel()
        val oldSnapshot = snapshot
        if (oldSnapshot != null) {
          snapshot = null
          withFrameNanos {}
          safeRecycleBitmap(oldSnapshot)
        }

        val captured = runCatching { graphicsLayer.toImageBitmap() }.getOrNull()
        applyChange()

        if (captured == null) return@launch

        val seed = Random.nextLong()
        val rng = Random(seed)
        droplets =
          List(14) { i ->
            val baseAngle = (i.toFloat() / 14f) * (2f * PI.toFloat()) + (rng.nextFloat() - 0.5f) * 0.35f
            InkDropletSpec(
              angleRad = baseAngle,
              leadMultiplier = 1.05f + rng.nextFloat() * 0.22f,
              radiusDp = 5f + rng.nextFloat() * 13f,
              appearAt = 0.06f + rng.nextFloat() * 0.28f,
              swallowAt = 0.68f + rng.nextFloat() * 0.24f,
              aspect = 0.86f + rng.nextFloat() * 0.28f,
            )
          }
        animSeed = seed
        originInRoot = tapOriginInRoot
        progress = 0f
        snapshot = captured

        try {
          // Hold the pre-switch screenshot for ~2 frames so DataStore-driven theme recomposition
          // settles completely underneath before the ink aperture opens.
          delay(24L)
          animatable.snapTo(0f)
          animatable.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = targetDuration, easing = InkFlowEasing),
          ) {
            progress = value
          }
        } finally {
          withContext(NonCancellable) {
            if (snapshot === captured) {
              snapshot = null
              progress = 0f
              withFrameNanos {}
            }
            safeRecycleBitmap(captured)
          }
        }
      }
  }

  private fun detachAndRecycleSnapshot() {
    val old = snapshot ?: return
    snapshot = null
    progress = 0f
    scope.launch {
      withFrameNanos {}
      safeRecycleBitmap(old)
    }
  }

  fun dispose() {
    activeJob?.cancel()
    val old = snapshot
    snapshot = null
    if (old != null) {
      safeRecycleBitmap(old)
    }
  }

  private fun safeRecycleBitmap(bitmap: ImageBitmap) {
    runCatching {
      val androidBitmap = bitmap.asAndroidBitmap()
      if (!androidBitmap.isRecycled) {
        androidBitmap.recycle()
      }
    }
  }
}

@Composable
fun rememberInkWipeController(
  enabled: Boolean,
  durationMs: Int,
): InkWipeController {
  val graphicsLayer = rememberGraphicsLayer()
  val scope = rememberCoroutineScope()
  val controller =
    remember(graphicsLayer, scope) {
      InkWipeController(
        graphicsLayer = graphicsLayer,
        scope = scope,
        initialEnabled = enabled,
        initialDurationMs = durationMs,
      )
    }
  controller.isEnabled = enabled
  controller.durationMs = durationMs.coerceIn(100, 5000)

  DisposableEffect(controller) {
    onDispose { controller.dispose() }
  }
  return controller
}

/**
 * Renders the outgoing theme snapshot above the live app and carves an expanding organic ink blot
 * (+ leading-edge droplets) out of it so the new theme emerges seamlessly underneath.
 */
@Composable
fun InkWipeOverlay(
  controller: InkWipeController,
  modifier: Modifier = Modifier,
) {
  val snap = controller.snapshot ?: return
  val progress = controller.progress
  val origin = controller.originInRoot
  val seed = controller.animSeed
  val droplets = controller.droplets
  val path = remember { Path() }

  Canvas(modifier = modifier.fillMaxSize()) {
    val w = size.width
    val h = size.height
    if (w <= 0f || h <= 0f) return@Canvas

    val center =
      if (origin != Offset.Unspecified) origin
      else Offset(w * 0.5f, h * 0.5f)

    buildOrganicInkPath(
      path = path,
      width = w,
      height = h,
      origin = center,
      progress = progress,
      seed = seed,
      droplets = droplets,
      densityPx = density,
    )

    clipPath(path = path, clipOp = ClipOp.Difference) {
      drawImage(
        image = snap,
        dstSize = IntSize(w.toInt().coerceAtLeast(1), h.toInt().coerceAtLeast(1)),
      )
    }
  }
}

private fun buildOrganicInkPath(
  path: Path,
  width: Float,
  height: Float,
  origin: Offset,
  progress: Float,
  seed: Long,
  droplets: List<InkDropletSpec>,
  densityPx: Float,
) {
  path.reset()
  if (progress <= 0.0005f) return

  val ox = origin.x.coerceIn(0f, width)
  val oy = origin.y.coerceIn(0f, height)

  val d1 = hypot(ox, oy)
  val d2 = hypot(width - ox, oy)
  val d3 = hypot(ox, height - oy)
  val d4 = hypot(width - ox, height - oy)
  val maxCornerDist = max(max(d1, d2), max(d3, d4))
  // Scale generously so even the deepest concave valley passes completely off-screen at progress = 1f.
  val baseRadius = progress * maxCornerDist * 1.28f

  val rng = Random(seed)
  val p1 = rng.nextFloat() * 6.283f
  val p2 = rng.nextFloat() * 6.283f
  val p3 = rng.nextFloat() * 6.283f
  val p4 = rng.nextFloat() * 6.283f

  val steps = 128
  val stepRad = (2f * PI.toFloat()) / steps
  val envelope = sin(PI * progress.coerceIn(0f, 1f)).toFloat()
  val irregularity = 0.14f + 0.13f * envelope

  val xs = FloatArray(steps)
  val ys = FloatArray(steps)

  for (i in 0 until steps) {
    val theta = i * stepRad
    val wave =
      0.40f * sin(3f * theta + p1) +
        0.28f * sin(5f * theta - p2 + progress * 2.1f) +
        0.20f * cos(8f * theta + p3) +
        0.12f * sin(13f * theta - p4 - progress * 1.4f)
    // Shift lobes slightly outward relative to baseRadius while keeping valleys >= (1 - irregularity) * baseRadius
    val r = baseRadius * (1f + irregularity * (wave + 0.12f))
    xs[i] = ox + r * cos(theta)
    ys[i] = oy + r * sin(theta)
  }

  val startMidX = (xs[steps - 1] + xs[0]) * 0.5f
  val startMidY = (ys[steps - 1] + ys[0]) * 0.5f
  path.moveTo(startMidX, startMidY)
  for (i in 0 until steps) {
    val next = (i + 1) % steps
    val midX = (xs[i] + xs[next]) * 0.5f
    val midY = (ys[i] + ys[next]) * 0.5f
    path.quadraticTo(xs[i], ys[i], midX, midY)
  }
  path.close()

  // Scattered organic droplets just beyond the expanding ink frontier.
  if (progress in 0.05f..0.93f) {
    for (d in droplets) {
      if (progress < d.appearAt || progress > d.swallowAt) continue
      val life = ((progress - d.appearAt) / (d.swallowAt - d.appearAt)).coerceIn(0f, 1f)
      val scaleIn = sin(PI * life).toFloat().coerceAtLeast(0f)
      val dist = baseRadius * d.leadMultiplier
      val dx = ox + dist * cos(d.angleRad)
      val dy = oy + dist * sin(d.angleRad)
      val r = d.radiusDp * densityPx * scaleIn
      if (r > 1.5f) {
        path.addOval(
          Rect(
            left = dx - r * d.aspect,
            top = dy - r,
            right = dx + r * d.aspect,
            bottom = dy + r,
          ),
        )
      }
    }
  }
}

/**
 * Tracks both card layout center (fallback for non-pointer accessibility clicks) and the exact
 * finger-down coordinate in root-window space so ink spreads directly from the user's tap.
 */
fun Modifier.captureTapOriginInRoot(
  onOriginUpdated: (Offset) -> Unit,
): Modifier = composed {
  var coords by remember { mutableStateOf<LayoutCoordinates?>(null) }

  this.onGloballyPositioned { layoutCoords ->
    coords = layoutCoords
    val size = layoutCoords.size
    if (size.width > 0 && size.height > 0) {
      onOriginUpdated(
        layoutCoords.localToRoot(Offset(size.width * 0.5f, size.height * 0.5f)),
      )
    }
  }.pointerInput(Unit) {
    awaitPointerEventScope {
      while (true) {
        val event = awaitPointerEvent(PointerEventPass.Initial)
        val down = event.changes.firstOrNull { it.changedToDownIgnoreConsumed() }
        if (down != null) {
          val lc = coords
          if (lc != null && lc.isAttached) {
            onOriginUpdated(lc.localToRoot(down.position))
          }
        }
      }
    }
  }
}

/**
 * Switch with velocity/displacement-driven Toggle Squash physics: while sliding across the track,
 * the thumb horizontally elongates and gently squashes vertically, then springs back into a crisp
 * circle on arrival.
 */
@Composable
fun SquashSwitch(
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
) {
  val haptics = LocalHapticFeedback.current
  val isNothing = MaterialTheme.isNothingTheme
  val isNotype = MaterialTheme.isNotypeTheme
  val nothingTokens = MaterialTheme.nothing
  val notypeTokens = MaterialTheme.notype

  val frontProgress by
    animateFloatAsState(
      targetValue = if (checked) 1f else 0f,
      animationSpec = spring(dampingRatio = 0.72f, stiffness = 700f),
      label = "squashFront",
    )
  val backProgress by
    animateFloatAsState(
      targetValue = if (checked) 1f else 0f,
      animationSpec = spring(dampingRatio = 0.56f, stiffness = 310f),
      label = "squashBack",
    )

  val activeTrackColor =
    when {
      isNothing -> NothingRed
      isNotype -> notypeTokens.accentPrimary
      else -> MaterialTheme.colorScheme.primary
    }
  val inactiveTrackColor =
    when {
      isNothing -> nothingTokens.surface2
      isNotype -> notypeTokens.panel
      else -> MaterialTheme.colorScheme.surfaceContainerHighest
    }
  val activeThumbColor =
    when {
      isNothing -> Color.White
      isNotype -> Color.White
      else -> MaterialTheme.colorScheme.onPrimary
    }
  val inactiveThumbColor =
    when {
      isNothing -> nothingTokens.textPrimary
      isNotype -> notypeTokens.textPrimary
      else -> MaterialTheme.colorScheme.outline
    }
  val trackBorderColor =
    when {
      isNothing -> if (checked) NothingRed else nothingTokens.border
      isNotype -> if (checked) notypeTokens.accentPrimary else notypeTokens.strongBorder
      else -> if (checked) Color.Transparent else MaterialTheme.colorScheme.outline
    }

  val trackColor by
    animateColorAsState(
      targetValue = if (checked) activeTrackColor else inactiveTrackColor,
      animationSpec = tween(durationMillis = 180),
      label = "squashTrackColor",
    )
  val thumbColor by
    animateColorAsState(
      targetValue = if (checked) activeThumbColor else inactiveThumbColor,
      animationSpec = tween(durationMillis = 180),
      label = "squashThumbColor",
    )

  val interactionSource = remember { MutableInteractionSource() }

  Box(
    modifier =
      modifier
        .width(52.dp)
        .height(32.dp)
        .semantics {
          toggleableState = if (checked) ToggleableState.On else ToggleableState.Off
        }
        .background(trackColor, CircleShape)
        .then(
          if (trackBorderColor != Color.Transparent) {
            Modifier.border(1.2.dp, trackBorderColor, CircleShape)
          } else {
            Modifier
          },
        )
        .clickable(
          enabled = enabled,
          role = Role.Switch,
          interactionSource = interactionSource,
          indication = null,
          onClick = {
            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            onCheckedChange(!checked)
          },
        ),
  ) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      val trackW = size.width
      val trackH = size.height
      val baseRadius = if (checked) trackH * 0.36f else trackH * 0.30f
      val pad = trackH * 0.5f
      val travel = (trackW - 2f * pad).coerceAtLeast(1f)

      val leftCenter = pad + min(frontProgress, backProgress) * travel
      val rightCenter = pad + max(frontProgress, backProgress) * travel
      val stretchDelta = (rightCenter - leftCenter).coerceAtLeast(0f)
      val stretchFraction = (stretchDelta / travel).coerceIn(0f, 1f)

      // Preserve perceived volume: elongate horizontally while subtly squashing vertically.
      val vRadius = baseRadius * (1f - 0.16f * stretchFraction)
      val left = (leftCenter - baseRadius).coerceAtLeast(trackH * 0.14f)
      val right = (rightCenter + baseRadius).coerceAtMost(trackW - trackH * 0.14f)
      val top = (trackH * 0.5f - vRadius)
      val bottom = (trackH * 0.5f + vRadius)

      drawRoundRect(
        color = thumbColor,
        topLeft = Offset(left, top),
        size = Size((right - left).coerceAtLeast(vRadius * 2f), bottom - top),
        cornerRadius = CornerRadius(vRadius, vRadius),
      )
    }
  }
}
