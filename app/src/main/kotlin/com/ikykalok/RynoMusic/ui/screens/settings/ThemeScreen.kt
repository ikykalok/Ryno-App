@file:OptIn(
  ExperimentalMaterial3ExpressiveApi::class,
  ExperimentalLayoutApi::class,
  ExperimentalMaterial3Api::class,
)

package com.ikykalok.RynoMusic.ui.screens.settings

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BrightnessAuto
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.InvertColors
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ikykalok.RynoMusic.R
import echo.music.iad1tya.constants.DarkModeKey
import echo.music.iad1tya.constants.InkWipeDurationMsKey
import echo.music.iad1tya.constants.InkWipeEnabledKey
import echo.music.iad1tya.constants.IsMonochromeThemeKey
import echo.music.iad1tya.constants.IsNothingThemeKey
import echo.music.iad1tya.constants.IsNotypeThemeKey
import echo.music.iad1tya.constants.PureBlackKey
import echo.music.iad1tya.constants.PureBlackMiniPlayerKey
import echo.music.iad1tya.constants.SelectedThemeColorKey
import com.ikykalok.RynoMusic.ui.component.LocalInkWipeController
import com.ikykalok.RynoMusic.ui.component.NothingDottedDivider
import com.ikykalok.RynoMusic.ui.component.NothingSectionHeader
import com.ikykalok.RynoMusic.ui.component.NothingSwitch
import com.ikykalok.RynoMusic.ui.component.SquashSwitch
import com.ikykalok.RynoMusic.ui.component.captureTapOriginInRoot
import com.ikykalok.RynoMusic.ui.theme.DefaultThemeColor
import com.ikykalok.RynoMusic.ui.theme.NothingDarkTokens
import com.ikykalok.RynoMusic.ui.theme.NothingFonts
import com.ikykalok.RynoMusic.ui.theme.NothingLightTokens
import com.ikykalok.RynoMusic.ui.theme.NothingRed
import com.ikykalok.RynoMusic.ui.theme.NothingTextStyles
import com.ikykalok.RynoMusic.ui.theme.NotypeFjordGreen
import com.ikykalok.RynoMusic.ui.theme.NotypeFonts
import com.ikykalok.RynoMusic.ui.theme.NotypeLightTokens
import com.ikykalok.RynoMusic.ui.theme.NotypeTextStyles
import com.ikykalok.RynoMusic.ui.theme.isNothingTheme
import com.ikykalok.RynoMusic.ui.theme.isNotypeTheme
import com.ikykalok.RynoMusic.ui.theme.nothing
import com.ikykalok.RynoMusic.ui.theme.notype
import com.ikykalok.RynoMusic.utils.rememberEnumPreference
import com.ikykalok.RynoMusic.utils.rememberPreference
import java.util.Locale
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ThemeScreen(navController: NavController, highlightKey: String? = null) {
  val (darkMode, onDarkModeChange) = rememberEnumPreference(DarkModeKey, DarkMode.AUTO)
  val (pureBlack, onPureBlackChangeRaw) = rememberPreference(PureBlackKey, defaultValue = false)
  val (_, onPureBlackMiniPlayerChange) =
    rememberPreference(PureBlackMiniPlayerKey, defaultValue = false)
  val (isMonochrome, onMonochromeChange) =
    rememberPreference(IsMonochromeThemeKey, defaultValue = false)
  val (isNothingTheme, onNothingThemeChange) =
    rememberPreference(IsNothingThemeKey, defaultValue = false)
  val (isNotypeTheme, onNotypeThemeChange) =
    rememberPreference(IsNotypeThemeKey, defaultValue = false)
  val (inkWipeEnabled, onInkWipeEnabledChange) =
    rememberPreference(InkWipeEnabledKey, defaultValue = true)
  val (inkWipeDurationMs, onInkWipeDurationMsChange) =
    rememberPreference(InkWipeDurationMsKey, defaultValue = 1500)
  val inkWipeController = LocalInkWipeController.current

  val onPureBlackChange: (Boolean) -> Unit = { enabled ->
    onPureBlackChangeRaw(enabled)
    onPureBlackMiniPlayerChange(enabled)
  }
  val (selectedThemeColorInt, onSelectedThemeColorChange) =
    rememberPreference(SelectedThemeColorKey, DefaultThemeColor.toArgb())

  val selectedThemeColor = Color(selectedThemeColorInt)

  val handleColorSelection: (Color) -> Unit = { color ->
    onNothingThemeChange(false)
    onNotypeThemeChange(false)
    onMonochromeChange(false)
    onSelectedThemeColorChange(color.toArgb())
  }

  val isNothing = MaterialTheme.isNothingTheme
  val isNotype = MaterialTheme.isNotypeTheme
  val tokens = MaterialTheme.nothing
  val notypeTokens = MaterialTheme.notype

  Scaffold(
    containerColor =
      when {
        isNothing -> tokens.canvas
        isNotype -> notypeTokens.canvas
        else -> MaterialTheme.colorScheme.surface
      },
    topBar = {
      TopAppBar(
        title = {
          Text(
            text =
              if (isNothing) stringResource(R.string.theme_colors).uppercase()
              else stringResource(R.string.theme_colors),
            style =
              when {
                isNothing -> NothingTextStyles.screenTitle
                isNotype -> NotypeTextStyles.screenTitle
                else -> MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
              },
          )
        },
        navigationIcon = {
          IconButton(onClick = { navController.navigateUp() }) {
            Icon(
              painterResource(R.drawable.arrow_back),
              contentDescription = stringResource(R.string.cd_back),
            )
          }
        },
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor =
              when {
                isNothing -> tokens.canvas
                isNotype -> notypeTokens.canvas
                else -> Color.Transparent
              },
            scrolledContainerColor =
              when {
                isNothing -> tokens.canvas
                isNotype -> notypeTokens.canvas
                else -> MaterialTheme.colorScheme.surface
              },
          ),
      )
    },
  ) { innerPadding ->
    LazyColumn(
      modifier =
        Modifier.fillMaxSize()
          .then(
            when {
              isNothing -> Modifier.background(tokens.canvas)
              isNotype -> Modifier.background(notypeTokens.canvas)
              else ->
                Modifier.background(
                  Brush.verticalGradient(
                    colors =
                      listOf(
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f),
                        MaterialTheme.colorScheme.surface,
                      ),
                  ),
                )
            },
          )
          .padding(innerPadding),
      contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 120.dp),
      verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
      item {
        if (isNothing) {
          NothingSectionHeader(
            title = stringResource(R.string.theme_mode),
            showLiveDot = true,
            modifier = Modifier.padding(bottom = 14.dp),
          )
        } else {
          Text(
            text = stringResource(R.string.theme_mode),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp, start = 4.dp),
          )
        }

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
          val triggerThemeSwitch: (Offset, () -> Unit) -> Unit = { tapOrigin, apply ->
            val ctrl = inkWipeController
            if (ctrl != null) {
              ctrl.trigger(tapOrigin, apply)
            } else {
              apply()
            }
          }

          Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            var nothingDarkOrigin by remember { mutableStateOf(Offset.Unspecified) }
            NothingThemeModeCard(
              modifier =
                Modifier.weight(1f)
                  .fillMaxHeight()
                  .captureTapOriginInRoot { nothingDarkOrigin = it },
              title = stringResource(R.string.theme_mode_nothing),
              darkPreview = true,
              isSelected = isNothingTheme && darkMode != DarkMode.OFF,
              onClick = {
                triggerThemeSwitch(nothingDarkOrigin) {
                  onNotypeThemeChange(false)
                  onNothingThemeChange(true)
                  onDarkModeChange(DarkMode.ON)
                  onPureBlackChange(true)
                  onMonochromeChange(false)
                }
              },
            )
            var nothingLightOrigin by remember { mutableStateOf(Offset.Unspecified) }
            NothingThemeModeCard(
              modifier =
                Modifier.weight(1f)
                  .fillMaxHeight()
                  .captureTapOriginInRoot { nothingLightOrigin = it },
              title = stringResource(R.string.theme_mode_nothing_light),
              darkPreview = false,
              isSelected = isNothingTheme && darkMode == DarkMode.OFF,
              onClick = {
                triggerThemeSwitch(nothingLightOrigin) {
                  onNotypeThemeChange(false)
                  onNothingThemeChange(true)
                  onDarkModeChange(DarkMode.OFF)
                  onPureBlackChange(false)
                  onMonochromeChange(false)
                }
              },
            )
          }

          Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            var followSystemOrigin by remember { mutableStateOf(Offset.Unspecified) }
            ThemeModeCard(
              modifier =
                Modifier.weight(1f)
                  .fillMaxHeight()
                  .captureTapOriginInRoot { followSystemOrigin = it },
              title = stringResource(R.string.dark_theme_follow_system),
              icon = Icons.Rounded.BrightnessAuto,
              isSelected =
                !isNothingTheme && !isNotypeTheme && darkMode == DarkMode.AUTO && !isMonochrome,
              onClick = {
                triggerThemeSwitch(followSystemOrigin) {
                  onNotypeThemeChange(false)
                  onNothingThemeChange(false)
                  onDarkModeChange(DarkMode.AUTO)
                  onPureBlackChange(false)
                  onMonochromeChange(false)
                }
              },
            )
            var lightOrigin by remember { mutableStateOf(Offset.Unspecified) }
            ThemeModeCard(
              modifier =
                Modifier.weight(1f)
                  .fillMaxHeight()
                  .captureTapOriginInRoot { lightOrigin = it },
              title = "Light",
              icon = Icons.Rounded.LightMode,
              isSelected =
                !isNothingTheme && !isNotypeTheme && darkMode == DarkMode.OFF && !isMonochrome,
              onClick = {
                triggerThemeSwitch(lightOrigin) {
                  onNotypeThemeChange(false)
                  onNothingThemeChange(false)
                  onDarkModeChange(DarkMode.OFF)
                  onPureBlackChange(false)
                  onMonochromeChange(false)
                }
              },
            )
          }

          Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            var darkOrigin by remember { mutableStateOf(Offset.Unspecified) }
            ThemeModeCard(
              modifier =
                Modifier.weight(1f)
                  .fillMaxHeight()
                  .captureTapOriginInRoot { darkOrigin = it },
              title = "Dark",
              icon = Icons.Rounded.DarkMode,
              isSelected =
                !isNothingTheme &&
                  !isNotypeTheme &&
                  darkMode == DarkMode.ON &&
                  !pureBlack &&
                  !isMonochrome,
              onClick = {
                triggerThemeSwitch(darkOrigin) {
                  onNotypeThemeChange(false)
                  onNothingThemeChange(false)
                  onDarkModeChange(DarkMode.ON)
                  onPureBlackChange(false)
                  onMonochromeChange(false)
                }
              },
            )
            var amoledOrigin by remember { mutableStateOf(Offset.Unspecified) }
            ThemeModeCard(
              modifier =
                Modifier.weight(1f)
                  .fillMaxHeight()
                  .captureTapOriginInRoot { amoledOrigin = it },
              title = "AMOLED",
              icon = Icons.Rounded.Contrast,
              isSelected = !isNothingTheme && !isNotypeTheme && pureBlack && !isMonochrome,
              onClick = {
                triggerThemeSwitch(amoledOrigin) {
                  onNotypeThemeChange(false)
                  onNothingThemeChange(false)
                  onDarkModeChange(DarkMode.ON)
                  onPureBlackChange(true)
                  onMonochromeChange(false)
                }
              },
            )
          }

          Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            var notypeOrigin by remember { mutableStateOf(Offset.Unspecified) }
            NotypeThemeModeCard(
              modifier =
                Modifier.weight(1f)
                  .fillMaxHeight()
                  .captureTapOriginInRoot { notypeOrigin = it },
              title = stringResource(R.string.theme_mode_notype),
              isSelected = isNotypeTheme,
              onClick = {
                triggerThemeSwitch(notypeOrigin) {
                  onNotypeThemeChange(true)
                  onNothingThemeChange(false)
                  onMonochromeChange(false)
                  onPureBlackChange(false)
                  onDarkModeChange(DarkMode.OFF)
                }
              },
            )
            var monoOrigin by remember { mutableStateOf(Offset.Unspecified) }
            ThemeModeCard(
              modifier =
                Modifier.weight(1f)
                  .fillMaxHeight()
                  .captureTapOriginInRoot { monoOrigin = it },
              title = stringResource(R.string.theme_mode_monochrome),
              painter = painterResource(R.drawable.ic_monochrome_mode),
              isSelected = !isNothingTheme && !isNotypeTheme && isMonochrome && !pureBlack,
              onClick = {
                triggerThemeSwitch(monoOrigin) {
                  onNotypeThemeChange(false)
                  onNothingThemeChange(false)
                  onMonochromeChange(true)
                  onPureBlackChange(false)
                }
              },
            )
          }

          Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            var monoOledOrigin by remember { mutableStateOf(Offset.Unspecified) }
            ThemeModeCard(
              modifier =
                Modifier.weight(1f)
                  .fillMaxHeight()
                  .captureTapOriginInRoot { monoOledOrigin = it },
              title = "Monochrome OLED",
              painter = painterResource(R.drawable.ic_monochrome_mode),
              isSelected = !isNothingTheme && !isNotypeTheme && isMonochrome && pureBlack,
              onClick = {
                triggerThemeSwitch(monoOledOrigin) {
                  onNotypeThemeChange(false)
                  onNothingThemeChange(false)
                  onDarkModeChange(DarkMode.ON)
                  onMonochromeChange(true)
                  onPureBlackChange(true)
                }
              },
            )
            Spacer(modifier = Modifier.weight(1f))
          }
        }
      }

      item {
        when {
          isNothing ->
            NothingSectionHeader(
              title = stringResource(R.string.theme_transition),
              modifier = Modifier.padding(bottom = 14.dp),
            )
          isNotype ->
            Text(
              text = stringResource(R.string.theme_transition),
              style = MaterialTheme.typography.titleMedium,
              color = notypeTokens.accentPrimary,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(bottom = 14.dp, start = 4.dp),
            )
          else ->
            Text(
              text = stringResource(R.string.theme_transition),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(bottom = 14.dp, start = 4.dp),
            )
        }

        Card(
          modifier = Modifier.fillMaxWidth(),
          shape =
            RoundedCornerShape(
              when {
                isNothing -> tokens.cardRadius
                isNotype -> notypeTokens.cardRadius
                else -> 32.dp
              },
            ),
          colors =
            CardDefaults.cardColors(
              containerColor =
                when {
                  isNothing -> tokens.surface1
                  isNotype -> notypeTokens.surface1
                  else -> MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.6f)
                },
            ),
          elevation = CardDefaults.cardElevation(0.dp),
          border =
            BorderStroke(
              1.dp,
              when {
                isNothing -> tokens.border
                isNotype -> notypeTokens.border
                else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f)
              },
            ),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            Row(
              modifier =
                Modifier.fillMaxWidth()
                  .clip(RoundedCornerShape(16.dp))
                  .clickable { onInkWipeEnabledChange(!inkWipeEnabled) }
                  .padding(6.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                modifier = Modifier.weight(1f).padding(end = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
              ) {
                Box(
                  modifier =
                    Modifier.size(40.dp)
                      .clip(RoundedCornerShape(12.dp))
                      .background(
                        when {
                          isNothing -> tokens.surface2
                          isNotype -> notypeTokens.panel
                          else -> MaterialTheme.colorScheme.primaryContainer
                        },
                      ),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Rounded.InvertColors,
                    contentDescription = null,
                    tint =
                      when {
                        isNothing -> tokens.textPrimary
                        isNotype -> notypeTokens.accentPrimary
                        else -> MaterialTheme.colorScheme.onPrimaryContainer
                      },
                    modifier = Modifier.size(22.dp),
                  )
                }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                  Text(
                    text = stringResource(R.string.ink_wipe_transition),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = stringResource(R.string.ink_wipe_transition_desc),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
              SquashSwitch(
                checked = inkWipeEnabled,
                onCheckedChange = onInkWipeEnabledChange,
              )
            }

            AnimatedVisibility(visible = inkWipeEnabled) {
              val speedSeconds = (inkWipeDurationMs / 1000f).coerceIn(0.1f, 5.0f)
              val accentColor =
                when {
                  isNothing -> NothingRed
                  isNotype -> notypeTokens.accentPrimary
                  else -> MaterialTheme.colorScheme.primary
                }
              Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = stringResource(R.string.ink_wipe_speed),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Box(
                    modifier =
                      Modifier.clip(CircleShape)
                        .background(accentColor.copy(alpha = 0.14f))
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                  ) {
                    Text(
                      text = String.format(Locale.US, "%.1fs", speedSeconds),
                      style = MaterialTheme.typography.labelMedium,
                      fontWeight = FontWeight.Bold,
                      color = accentColor,
                    )
                  }
                }
                Slider(
                  value = speedSeconds,
                  onValueChange = { raw ->
                    val tenths = (raw * 10f).roundToInt().coerceIn(1, 50)
                    onInkWipeDurationMsChange(tenths * 100)
                  },
                  valueRange = 0.1f..5.0f,
                  steps = 48,
                  colors =
                    SliderDefaults.colors(
                      thumbColor = accentColor,
                      activeTrackColor = accentColor,
                      inactiveTrackColor =
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                    ),
                )
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = "0.1s",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                  Text(
                    text = "1.5s",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                  Text(
                    text = "5.0s",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      }

      item {
        when {
          isNothing ->
            NothingDottedDivider(color = tokens.border, modifier = Modifier.padding(vertical = 8.dp))
          isNotype ->
            HorizontalDivider(
              modifier = Modifier.padding(vertical = 8.dp),
              color = notypeTokens.border,
            )
          else ->
            HorizontalDivider(
              modifier = Modifier.padding(vertical = 12.dp, horizontal = 16.dp),
              color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f),
            )
        }
      }

      item {
        when {
          isNothing ->
            NothingSectionHeader(
              title = stringResource(R.string.color_palette),
              subtitle = "LOCKED IN NOTHING",
              modifier = Modifier.padding(bottom = 14.dp),
            )
          isNotype ->
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              modifier = Modifier.padding(bottom = 14.dp, start = 4.dp),
            ) {
              Text(
                text = stringResource(R.string.color_palette),
                style = MaterialTheme.typography.titleMedium,
                color = notypeTokens.accentPrimary,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = "• LOCKED IN NOTYPE",
                style = NotypeTextStyles.label,
                color = notypeTokens.textSecondary,
              )
            }
          else ->
            Text(
              text = stringResource(R.string.color_palette),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(bottom = 16.dp, start = 4.dp),
            )
        }

        Card(
          modifier = Modifier.fillMaxWidth(),
          shape =
            RoundedCornerShape(
              when {
                isNothing -> tokens.cardRadius
                isNotype -> notypeTokens.cardRadius
                else -> 32.dp
              },
            ),
          colors =
            CardDefaults.cardColors(
              containerColor =
                when {
                  isNothing -> tokens.surface1
                  isNotype -> notypeTokens.surface1
                  else -> MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.6f)
                },
            ),
          elevation = CardDefaults.cardElevation(0.dp),
          border =
            BorderStroke(
              1.dp,
              when {
                isNothing -> tokens.border
                isNotype -> notypeTokens.border
                else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f)
              },
            ),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
          ) {
            if (isNothing) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(NothingRed))
                Text(
                  text = stringResource(R.string.theme_mode_nothing_desc),
                  style = NothingTextStyles.body,
                  color = tokens.textSecondary,
                )
              }
            } else if (isNotype) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Box(
                  modifier =
                    Modifier.size(8.dp).clip(CircleShape).background(notypeTokens.accentPrimary),
                )
                Text(
                  text = stringResource(R.string.theme_mode_notype_desc),
                  style = NotypeTextStyles.body,
                  color = notypeTokens.textSecondary,
                )
              }
            }
            val isDynamic = selectedThemeColor == DefaultThemeColor
            Row(
              modifier =
                Modifier.fillMaxWidth()
                  .clip(RoundedCornerShape(16.dp))
                  .alpha(if (isNotypeTheme) 0.55f else 1f)
                  .clickable(enabled = !isNotypeTheme) {
                    if (!isDynamic) {
                      handleColorSelection(DefaultThemeColor)
                    } else {
                      handleColorSelection(Color(0xFF1E88E5))
                    }
                  }
                  .padding(8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
              ) {
                Box(
                  modifier =
                    Modifier.size(40.dp)
                      .clip(RoundedCornerShape(12.dp))
                      .background(
                        when {
                          isNothing -> tokens.surface2
                          isNotype -> notypeTokens.panel
                          else -> MaterialTheme.colorScheme.primaryContainer
                        },
                      ),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    painter = painterResource(R.drawable.palette),
                    contentDescription = null,
                    tint =
                      when {
                        isNothing -> tokens.textPrimary
                        isNotype -> notypeTokens.accentPrimary
                        else -> MaterialTheme.colorScheme.onPrimaryContainer
                      },
                    modifier = Modifier.size(24.dp),
                  )
                }
                Text(
                  text = stringResource(R.string.palette_dynamic),
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Medium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              }
              if (isNothing) {
                NothingSwitch(
                  checked = isDynamic && !isNothingTheme,
                  onCheckedChange = { checked ->
                    if (checked) {
                      handleColorSelection(DefaultThemeColor)
                    } else {
                      handleColorSelection(Color(0xFF1E88E5))
                    }
                  },
                )
              } else {
                Switch(
                  checked = if (isNotypeTheme) false else isDynamic,
                  enabled = !isNotypeTheme,
                  onCheckedChange = { checked ->
                    if (isNotypeTheme) return@Switch
                    if (checked) {
                      handleColorSelection(DefaultThemeColor)
                    } else {
                      handleColorSelection(Color(0xFF1E88E5))
                    }
                  },
                )
              }
            }

            AnimatedVisibility(visible = !isDynamic && !isNothingTheme && !isNotypeTheme) {
              HsvColorPicker(
                initialColor =
                  if (selectedThemeColor == DefaultThemeColor) Color(0xFF1E88E5)
                  else selectedThemeColor,
                onColorCommit = { handleColorSelection(it) },
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun NotypeThemeModeCard(
  modifier: Modifier = Modifier,
  title: String,
  isSelected: Boolean,
  onClick: () -> Unit,
) {
  val previewTokens = NotypeLightTokens
  val scale by
    animateFloatAsState(
      targetValue = if (isSelected) 1.02f else 1f,
      animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
      label = "notypeCardScale",
    )

  Box(
    modifier =
      modifier
        .graphicsLayer {
          scaleX = scale
          scaleY = scale
        }
        .clip(RoundedCornerShape(previewTokens.cardRadius))
        .background(previewTokens.canvas)
        .border(
          width = if (isSelected) 2.dp else 1.dp,
          color = if (isSelected) NotypeFjordGreen else previewTokens.strongBorder,
          shape = RoundedCornerShape(previewTokens.cardRadius),
        )
        .clickable(onClick = onClick)
        .padding(vertical = 22.dp, horizontal = 12.dp),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier =
          Modifier.clip(CircleShape)
            .background(if (isSelected) NotypeFjordGreen else previewTokens.surface1)
            .border(
              1.dp,
              if (isSelected) NotypeFjordGreen else previewTokens.strongBorder,
              CircleShape,
            )
            .padding(horizontal = 12.dp, vertical = 6.dp),
      ) {
        Box(
          modifier =
            Modifier.size(7.dp)
              .clip(CircleShape)
              .background(if (isSelected) Color.White else NotypeFjordGreen),
        )
        Text(
          text = "notype",
          fontFamily = NotypeFonts.Serif,
          fontSize = 14.sp,
          fontWeight = FontWeight.Medium,
          color = if (isSelected) Color.White else previewTokens.textPrimary,
        )
      }
      Text(
        text = title,
        fontFamily = NotypeFonts.Display,
        fontSize = 16.sp,
        color = previewTokens.textPrimary,
      )
    }
  }
}

@Composable
private fun NothingThemeModeCard(
  modifier: Modifier = Modifier,
  title: String,
  darkPreview: Boolean,
  isSelected: Boolean,
  onClick: () -> Unit,
) {
  val previewTokens = if (darkPreview) NothingDarkTokens else NothingLightTokens
  val scale by
    animateFloatAsState(
      targetValue = if (isSelected) 1.02f else 1f,
      animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
      label = "nothingCardScale",
    )

  Box(
    modifier =
      modifier
        .graphicsLayer {
          scaleX = scale
          scaleY = scale
        }
        .clip(RoundedCornerShape(22.dp))
        .background(previewTokens.surface1)
        .border(
          width = if (isSelected) 2.dp else 1.dp,
          color = if (isSelected) NothingRed else previewTokens.border,
          shape = RoundedCornerShape(22.dp),
        )
        .clickable(onClick = onClick)
        .padding(vertical = 22.dp, horizontal = 12.dp),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      // Hardware dot-matrix badge preview
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier =
          Modifier.clip(CircleShape)
            .background(previewTokens.canvas)
            .border(1.dp, previewTokens.border, CircleShape)
            .padding(horizontal = 12.dp, vertical = 6.dp),
      ) {
        Box(modifier = Modifier.size(7.dp).clip(CircleShape).background(NothingRed))
        Text(
          text = "OS",
          fontFamily = NothingFonts.DotMatrix,
          fontSize = 13.sp,
          letterSpacing = 1.4.sp,
          color = previewTokens.textPrimary,
        )
      }
      Text(
        text = title.uppercase(),
        fontFamily = NothingFonts.DotMatrix,
        fontSize = 14.sp,
        letterSpacing = 1.2.sp,
        color = previewTokens.textPrimary,
      )
    }
  }
}

@Composable
fun ThemeModeCard(
  modifier: Modifier = Modifier,
  title: String,
  icon: ImageVector? = null,
  painter: androidx.compose.ui.graphics.painter.Painter? = null,
  isSelected: Boolean,
  onClick: () -> Unit,
) {
  val isNothing = MaterialTheme.isNothingTheme
  val isNotype = MaterialTheme.isNotypeTheme
  val tokens = MaterialTheme.nothing
  val notypeTokens = MaterialTheme.notype
  val scale by
    animateFloatAsState(
      targetValue = if (isSelected) 1.02f else 1f,
      animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
      label = "scale",
    )
  val borderWidth by
    animateDpAsState(
      targetValue = if (isSelected) 2.dp else 1.dp,
      animationSpec = spring(stiffness = Spring.StiffnessMedium),
      label = "borderWidth",
    )

  val borderColor =
    when {
      isNothing && isSelected -> NothingRed
      isNothing -> tokens.border
      isNotype && isSelected -> notypeTokens.accentPrimary
      isNotype -> notypeTokens.border
      isSelected -> MaterialTheme.colorScheme.primary
      else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
    }

  val backgroundBrush =
    when {
      isNothing ->
        Brush.linearGradient(
          colors =
            listOf(
              if (isSelected) tokens.surface2 else tokens.surface1,
              if (isSelected) tokens.surface2 else tokens.surface1,
            ),
        )
      isNotype ->
        Brush.linearGradient(
          colors =
            listOf(
              if (isSelected) notypeTokens.panel else notypeTokens.surface1,
              if (isSelected) notypeTokens.panel else notypeTokens.surface1,
            ),
        )
      isSelected ->
        Brush.linearGradient(
          colors =
            listOf(
              MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
              MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            ),
        )
      else ->
        Brush.linearGradient(
          colors =
            listOf(
              MaterialTheme.colorScheme.surfaceContainerLow,
              MaterialTheme.colorScheme.surfaceContainerLow,
            ),
        )
    }

  Box(
    modifier =
      modifier
        .graphicsLayer {
          scaleX = scale
          scaleY = scale
        }
        .clip(
          RoundedCornerShape(
            when {
              isNothing -> tokens.cardRadius
              isNotype -> notypeTokens.cardRadius
              else -> 24.dp
            },
          ),
        )
        .background(backgroundBrush)
        .border(
          borderWidth,
          borderColor,
          RoundedCornerShape(
            when {
              isNothing -> tokens.cardRadius
              isNotype -> notypeTokens.cardRadius
              else -> 24.dp
            },
          ),
        )
        .clickable(onClick = onClick)
        .padding(vertical = 24.dp, horizontal = 12.dp),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      if (painter != null) {
        Icon(
          painter = painter,
          contentDescription = null,
          tint =
            when {
              isNothing && isSelected -> tokens.textPrimary
              isNothing -> tokens.textSecondary
              isNotype && isSelected -> notypeTokens.accentPrimary
              isNotype -> notypeTokens.textSecondary
              isSelected -> MaterialTheme.colorScheme.primary
              else -> MaterialTheme.colorScheme.onSurfaceVariant
            },
          modifier = Modifier.size(32.dp),
        )
      } else if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint =
            when {
              isNothing && isSelected -> tokens.textPrimary
              isNothing -> tokens.textSecondary
              isNotype && isSelected -> notypeTokens.accentPrimary
              isNotype -> notypeTokens.textSecondary
              isSelected -> MaterialTheme.colorScheme.primary
              else -> MaterialTheme.colorScheme.onSurfaceVariant
            },
          modifier = Modifier.size(32.dp),
        )
      }
      Text(
        text = if (isNothing) title.uppercase() else title,
        style =
          when {
            isNothing -> NothingTextStyles.monoTimer.copy(fontWeight = FontWeight.Bold)
            isNotype -> NotypeTextStyles.trackTitle
            else -> MaterialTheme.typography.titleMedium
          },
        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
        color =
          when {
            isNothing && isSelected -> tokens.textPrimary
            isNothing -> tokens.textSecondary
            isNotype && isSelected -> notypeTokens.accentPrimary
            isNotype -> notypeTokens.textPrimary
            isSelected -> MaterialTheme.colorScheme.primary
            else -> MaterialTheme.colorScheme.onSurface
          },
      )
    }
  }
}

@Composable
fun HsvColorPicker(
  modifier: Modifier = Modifier,
  initialColor: Color,
  onColorCommit: (Color) -> Unit,
) {
  var hsv by remember {
    val h = FloatArray(3)
    android.graphics.Color.colorToHSV(initialColor.toArgb(), h)
    mutableStateOf(h)
  }

  LaunchedEffect(initialColor) {
    val currentC = android.graphics.Color.HSVToColor(hsv)
    if (currentC != initialColor.toArgb()) {
      val h = FloatArray(3)
      android.graphics.Color.colorToHSV(initialColor.toArgb(), h)
      hsv = h
    }
  }

  var hue by remember { mutableFloatStateOf(hsv[0]) }
  var saturation by remember { mutableFloatStateOf(hsv[1]) }
  var value by remember { mutableFloatStateOf(hsv[2]) }

  LaunchedEffect(hsv) {
    hue = hsv[0]
    saturation = hsv[1]
    value = hsv[2]
  }

  fun getLocalColor(): Color =
    Color(android.graphics.Color.HSVToColor(floatArrayOf(hue, saturation, value)))

  fun commitColor() {
    hsv = floatArrayOf(hue, saturation, value)
    onColorCommit(getLocalColor())
  }

  Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
    Box(
      modifier =
        Modifier.fillMaxWidth()
          .height(60.dp)
          .clip(RoundedCornerShape(16.dp))
          .background(getLocalColor()),
    )

    CustomColorSlider(
      value = hue,
      onValueChange = { hue = it },
      onValueChangeFinished = { commitColor() },
      valueRange = 0f..360f,
      label = "Hue",
      brush =
        Brush.horizontalGradient(
          colors =
            listOf(
              Color.Red,
              Color.Yellow,
              Color.Green,
              Color.Cyan,
              Color.Blue,
              Color.Magenta,
              Color.Red,
            ),
        ),
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomColorSlider(
  value: Float,
  onValueChange: (Float) -> Unit,
  onValueChangeFinished: () -> Unit,
  valueRange: ClosedFloatingPointRange<Float>,
  label: String,
  brush: Brush,
) {
  Column(modifier = Modifier.fillMaxWidth()) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      modifier = Modifier.padding(bottom = 8.dp),
    )
    Box(
      modifier =
        Modifier.fillMaxWidth().height(32.dp).clip(RoundedCornerShape(16.dp)).background(brush),
      contentAlignment = Alignment.CenterStart,
    ) {
      Slider(
        value = value,
        onValueChange = onValueChange,
        onValueChangeFinished = onValueChangeFinished,
        valueRange = valueRange,
        colors =
          SliderDefaults.colors(
            thumbColor = Color.White,
            activeTrackColor = Color.Transparent,
            inactiveTrackColor = Color.Transparent,
          ),
        modifier = Modifier.fillMaxWidth(),
      )
    }
  }
}
