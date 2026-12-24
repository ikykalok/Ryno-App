package com.ikykalok.RynoMusic.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.music.innertube.models.YTItem
import com.ikykalok.RynoMusic.R
import com.ikykalok.RynoMusic.ui.theme.NothingRed
import com.ikykalok.RynoMusic.ui.theme.NothingTextStyles
import com.ikykalok.RynoMusic.ui.theme.NotypeTextStyles
import com.ikykalok.RynoMusic.ui.theme.isNothingTheme
import com.ikykalok.RynoMusic.ui.theme.isNotypeTheme
import com.ikykalok.RynoMusic.ui.theme.nothing
import com.ikykalok.RynoMusic.ui.theme.notype
import echo.music.iad1tya.ui.utils.resize

/** Compact tile for the shortcut grid at the top of Home: cover on the left, title on the right. */
@Composable
fun HomeShortcutTile(
  item: YTItem,
  isPinned: Boolean,
  isActive: Boolean,
  isPlaying: Boolean,
  modifier: Modifier = Modifier,
) {
  val isNothing = MaterialTheme.isNothingTheme
  val isNotype = MaterialTheme.isNotypeTheme
  val tokens = MaterialTheme.nothing
  val notypeTokens = MaterialTheme.notype
  val tileShape = RoundedCornerShape(if (isNothing || isNotype) 16.dp else 8.dp)
  Row(
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp),
    modifier =
      modifier
        .height(56.dp)
        .clip(tileShape)
        .background(
          when {
            isNothing && isActive -> tokens.surface2
            isNothing -> tokens.surface1
            isNotype && isActive -> notypeTokens.panel
            isNotype -> notypeTokens.surface1
            isActive -> MaterialTheme.colorScheme.secondaryContainer
            else -> Color.Transparent
          },
        )
        .then(
          when {
            isNothing ->
              Modifier.border(
                1.dp,
                if (isActive) tokens.textPrimary.copy(alpha = 0.55f) else tokens.border,
                tileShape,
              )
            isNotype ->
              Modifier.border(
                1.dp,
                if (isActive) notypeTokens.accentPrimary else notypeTokens.border,
                tileShape,
              )
            else -> Modifier
          },
        ),
  ) {
    AsyncImage(
      model = item.thumbnail?.resize(226, 226),
      contentDescription = null,
      contentScale = ContentScale.Crop,
      modifier =
        Modifier.size(56.dp)
          .clip(RoundedCornerShape(if (isNothing || isNotype) 14.dp else 8.dp))
          .background(
            when {
              isNothing -> tokens.surface2
              isNotype -> notypeTokens.panel
              else -> MaterialTheme.colorScheme.surfaceVariant
            },
          ),
    )
    Text(
      text = item.title,
      style =
        when {
          isNothing -> NothingTextStyles.trackTitle.copy(fontSize = 13.sp)
          isNotype -> NotypeTextStyles.trackTitle.copy(fontSize = 13.5.sp)
          else -> MaterialTheme.typography.labelLarge
        },
      fontWeight = FontWeight.Bold,
      color =
        when {
          isNothing -> tokens.textPrimary
          isNotype && isActive -> notypeTokens.accentPrimary
          isNotype -> notypeTokens.textPrimary
          isActive -> MaterialTheme.colorScheme.onSecondaryContainer
          else -> MaterialTheme.colorScheme.onSurface
        },
      maxLines = 2,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f),
    )
    Box(
      modifier = Modifier.fillMaxHeight().padding(end = 8.dp),
      contentAlignment = Alignment.Center,
    ) {
      when {
        isActive && isPlaying ->
          if (isNothing) {
            NothingDotEqualizer(
              isPlaying = true,
              columns = 3,
              rows = 4,
              dotSize = 2.5.dp,
              dotSpacing = 1.5.dp,
            )
          } else {
            Icon(
              painter = painterResource(R.drawable.volume_up),
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(16.dp),
            )
          }
        isPinned ->
          Icon(
            painter = painterResource(R.drawable.ic_push_pin),
            contentDescription = null,
            tint = if (isNothing) NothingRed else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(14.dp),
          )
      }
    }
  }
}
