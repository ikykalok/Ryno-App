package com.ikykalok.RynoMusic.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ikykalok.RynoMusic.R

val NotypeFjordGreen = Color(0xFF034F46)
val NotypeLacquerGreen = Color(0xFF162F2B)
val NotypeNightTeal = Color(0xFF4FB3A2)
val NotypePlum = Color(0xFF5E224A)

@Immutable
data class NotypeTokens(
  val isDark: Boolean,
  val canvas: Color,
  val panel: Color,
  val surface1: Color,
  val surface2: Color,
  val border: Color,
  val strongBorder: Color,
  val textPrimary: Color,
  val textSecondary: Color,
  val textMuted: Color,
  val accentPrimary: Color,
  val accentSecondary: Color,
  val error: Color,
  val cardRadius: Dp = 20.dp,
  val sheetRadius: Dp = 24.dp,
  val pillRadius: Dp = 999.dp,
  val borderWidth: Dp = 1.dp,
)

val NotypeLightTokens =
  NotypeTokens(
    isDark = false,
    canvas = Color(0xFFEFEADF),
    panel = Color(0xFFE2DCCF),
    surface1 = Color(0xFFFFFFFF),
    surface2 = Color(0xFFF6F2EA),
    border = Color(0xFF2A2825).copy(alpha = 0.14f),
    strongBorder = Color(0xFF2A2825).copy(alpha = 0.28f),
    textPrimary = Color(0xFF2A2825),
    textSecondary = Color(0xFF6B6458),
    textMuted = Color(0xFF7C7C74),
    accentPrimary = NotypeFjordGreen,
    accentSecondary = NotypeLacquerGreen,
    error = Color(0xFFA94442),
  )

val NotypeDarkTokens =
  NotypeTokens(
    isDark = true,
    canvas = Color(0xFF1E1D1A),
    panel = Color(0xFF252420),
    surface1 = Color(0xFF2A2825),
    surface2 = Color(0xFF34312D),
    border = Color(0xFFEFEADF).copy(alpha = 0.14f),
    strongBorder = Color(0xFFEFEADF).copy(alpha = 0.28f),
    textPrimary = Color(0xFFEFEADF),
    textSecondary = Color(0xFFB5ADA0),
    textMuted = Color(0xFF8C8478),
    accentPrimary = NotypeNightTeal,
    accentSecondary = Color(0xFF2B6F63),
    error = Color(0xFFE26A65),
  )

object NotypeFonts {
  val Display: FontFamily = FontFamily(Font(R.font.special_elite_regular, FontWeight.Normal))

  val Serif: FontFamily = FontFamily(Font(R.font.eb_garamond, FontWeight.Normal))

  val Typewriter: FontFamily =
    FontFamily(
      Font(R.font.courier_prime_regular, FontWeight.Normal),
      Font(R.font.courier_prime_regular, FontWeight.Medium),
      Font(R.font.courier_prime_bold, FontWeight.SemiBold),
      Font(R.font.courier_prime_bold, FontWeight.Bold),
    )

  val Sans: FontFamily =
    FontFamily(
      Font(R.font.figtree, FontWeight.Normal),
      Font(R.font.figtree, FontWeight.Medium),
      Font(R.font.figtree, FontWeight.SemiBold),
      Font(R.font.figtree, FontWeight.Bold),
    )
}

object NotypeTextStyles {
  val wordmark =
    TextStyle(
      fontFamily = NotypeFonts.Serif,
      fontWeight = FontWeight.Medium,
      fontSize = 22.sp,
      lineHeight = 26.sp,
      letterSpacing = (-0.3).sp,
    )

  val displayHeader =
    TextStyle(
      fontFamily = NotypeFonts.Display,
      fontWeight = FontWeight.Normal,
      fontSize = 30.sp,
      lineHeight = 36.sp,
      letterSpacing = (-0.4).sp,
    )

  val screenTitle =
    TextStyle(
      fontFamily = NotypeFonts.Display,
      fontWeight = FontWeight.Normal,
      fontSize = 23.sp,
      lineHeight = 29.sp,
      letterSpacing = (-0.3).sp,
    )

  val sectionHeader =
    TextStyle(
      fontFamily = NotypeFonts.Typewriter,
      fontWeight = FontWeight.Bold,
      fontSize = 13.sp,
      lineHeight = 18.sp,
      letterSpacing = 1.4.sp,
    )

  val trackTitle =
    TextStyle(
      fontFamily = NotypeFonts.Typewriter,
      fontWeight = FontWeight.Bold,
      fontSize = 15.5.sp,
      lineHeight = 21.sp,
      letterSpacing = 0.sp,
    )

  val body =
    TextStyle(
      fontFamily = NotypeFonts.Typewriter,
      fontWeight = FontWeight.Normal,
      fontSize = 14.sp,
      lineHeight = 20.sp,
      letterSpacing = 0.sp,
    )

  val label =
    TextStyle(
      fontFamily = NotypeFonts.Typewriter,
      fontWeight = FontWeight.Bold,
      fontSize = 12.sp,
      lineHeight = 16.sp,
      letterSpacing = 0.2.sp,
    )
}

val LocalIsNotypeTheme = staticCompositionLocalOf { false }
val LocalNotypeTokens = staticCompositionLocalOf { NotypeLightTokens }

val MaterialTheme.isNotypeTheme: Boolean
  @Composable @ReadOnlyComposable get() = LocalIsNotypeTheme.current

val MaterialTheme.notype: NotypeTokens
  @Composable @ReadOnlyComposable get() = LocalNotypeTokens.current

fun notypeColorScheme(darkTheme: Boolean): ColorScheme {
  val t = if (darkTheme) NotypeDarkTokens else NotypeLightTokens
  return if (darkTheme) {
    darkColorScheme(
      primary = t.accentPrimary,
      onPrimary = Color(0xFF0E1F1C),
      primaryContainer = t.accentSecondary.copy(alpha = 0.35f),
      onPrimaryContainer = t.textPrimary,
      inversePrimary = NotypeFjordGreen,
      secondary = t.accentSecondary,
      onSecondary = t.textPrimary,
      secondaryContainer = t.surface2,
      onSecondaryContainer = t.textPrimary,
      tertiary = t.textMuted,
      onTertiary = t.canvas,
      tertiaryContainer = t.panel,
      onTertiaryContainer = t.textPrimary,
      background = t.canvas,
      onBackground = t.textPrimary,
      surface = t.canvas,
      onSurface = t.textPrimary,
      surfaceVariant = t.surface2,
      onSurfaceVariant = t.textSecondary,
      surfaceTint = Color.Transparent,
      inverseSurface = t.textPrimary,
      inverseOnSurface = t.canvas,
      error = t.error,
      onError = Color.White,
      errorContainer = t.error.copy(alpha = 0.18f),
      onErrorContainer = t.error,
      outline = t.strongBorder,
      outlineVariant = t.border,
      scrim = Color.Black.copy(alpha = 0.65f),
      surfaceBright = t.surface2,
      surfaceDim = t.panel,
      surfaceContainerLowest = t.canvas,
      surfaceContainerLow = t.panel,
      surfaceContainer = t.surface2,
      surfaceContainerHigh = t.surface1,
      surfaceContainerHighest = t.surface2,
    )
  } else {
    lightColorScheme(
      primary = t.accentPrimary,
      onPrimary = Color.White,
      primaryContainer = t.panel,
      onPrimaryContainer = t.textPrimary,
      inversePrimary = NotypeNightTeal,
      secondary = t.accentSecondary,
      onSecondary = Color.White,
      secondaryContainer = t.panel,
      onSecondaryContainer = t.textPrimary,
      tertiary = t.textMuted,
      onTertiary = Color.White,
      tertiaryContainer = t.surface2,
      onTertiaryContainer = t.textPrimary,
      background = t.canvas,
      onBackground = t.textPrimary,
      surface = t.canvas,
      onSurface = t.textPrimary,
      surfaceVariant = t.surface2,
      onSurfaceVariant = t.textSecondary,
      surfaceTint = Color.Transparent,
      inverseSurface = t.textPrimary,
      inverseOnSurface = t.surface1,
      error = t.error,
      onError = Color.White,
      errorContainer = t.error.copy(alpha = 0.12f),
      onErrorContainer = t.error,
      outline = t.strongBorder,
      outlineVariant = t.border,
      scrim = Color(0xFF2A2825).copy(alpha = 0.45f),
      surfaceBright = t.surface1,
      surfaceDim = t.panel,
      surfaceContainerLowest = t.surface1,
      surfaceContainerLow = t.surface2,
      surfaceContainer = t.surface2,
      surfaceContainerHigh = t.surface1,
      surfaceContainerHighest = t.panel,
    )
  }
}

fun notypeTypography(): Typography =
  Typography(
    displayLarge =
      TextStyle(
        fontFamily = NotypeFonts.Display,
        fontWeight = FontWeight.Normal,
        fontSize = 48.sp,
        lineHeight = 56.sp,
        letterSpacing = (-0.5).sp,
      ),
    displayMedium =
      TextStyle(
        fontFamily = NotypeFonts.Display,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp,
        lineHeight = 44.sp,
        letterSpacing = (-0.4).sp,
      ),
    displaySmall =
      TextStyle(
        fontFamily = NotypeFonts.Display,
        fontWeight = FontWeight.Normal,
        fontSize = 30.sp,
        lineHeight = 36.sp,
        letterSpacing = (-0.3).sp,
      ),
    headlineLarge =
      TextStyle(
        fontFamily = NotypeFonts.Display,
        fontWeight = FontWeight.Normal,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = (-0.3).sp,
      ),
    headlineMedium =
      TextStyle(
        fontFamily = NotypeFonts.Display,
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.2).sp,
      ),
    headlineSmall =
      TextStyle(
        fontFamily = NotypeFonts.Display,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp,
      ),
    titleLarge =
      TextStyle(
        fontFamily = NotypeFonts.Typewriter,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        letterSpacing = 0.sp,
      ),
    titleMedium =
      TextStyle(
        fontFamily = NotypeFonts.Typewriter,
        fontWeight = FontWeight.Bold,
        fontSize = 15.5.sp,
        lineHeight = 21.sp,
        letterSpacing = 0.sp,
      ),
    titleSmall =
      TextStyle(
        fontFamily = NotypeFonts.Typewriter,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 19.sp,
        letterSpacing = 0.sp,
      ),
    bodyLarge =
      TextStyle(
        fontFamily = NotypeFonts.Typewriter,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp,
      ),
    bodyMedium =
      TextStyle(
        fontFamily = NotypeFonts.Typewriter,
        fontWeight = FontWeight.Normal,
        fontSize = 14.5.sp,
        lineHeight = 21.sp,
        letterSpacing = 0.sp,
      ),
    bodySmall =
      TextStyle(
        fontFamily = NotypeFonts.Typewriter,
        fontWeight = FontWeight.Normal,
        fontSize = 12.5.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.sp,
      ),
    labelLarge =
      TextStyle(
        fontFamily = NotypeFonts.Typewriter,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
      ),
    labelMedium =
      TextStyle(
        fontFamily = NotypeFonts.Typewriter,
        fontWeight = FontWeight.Bold,
        fontSize = 12.5.sp,
        lineHeight = 17.sp,
        letterSpacing = 0.sp,
      ),
    labelSmall =
      TextStyle(
        fontFamily = NotypeFonts.Typewriter,
        fontWeight = FontWeight.Bold,
        fontSize = 11.5.sp,
        lineHeight = 15.sp,
        letterSpacing = 0.sp,
      ),
  )

fun notypeShapes(): Shapes =
  Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )
