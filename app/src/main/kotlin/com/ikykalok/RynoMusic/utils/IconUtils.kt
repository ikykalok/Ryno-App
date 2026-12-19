package com.ikykalok.RynoMusic.utils


import echo.music.iad1tya.utils.*
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

enum class AppIconType(val value: Int) {
  DEFAULT(0),
  LEGACY(1),
  STATIC(2),
  CAT(3),
  CRAZY_BLUE(4),
  POOKIE(5),
  SKY(6),
  ECHO_CAT(7),
  BILLIE_EILISH(13),
  SABRINA_CARPENTER(14),
  SABRINA_CARPENTER_2(15),
  CRAFT(16),
  SADIE(17),
  NEON_GLASS(18),
  MILLIE_BOBBY_BROWN(19),
  POP_ART_MARILYN(20),
  EMERALD_MUSE(21),
  STARLIGHT_SMILE(22),
  CRIMSON_ROYAL(23),
  GOLDEN_AURA(24),
  AMBER_GLOW(25),
  COASTAL_SUN(26),
  SCARLET_GRACE(27),
  RETRO_SHADES(28),
  GTA_6(29)
}

object IconUtils {
  private val aliasMap = mapOf(
    AppIconType.DEFAULT to "com.ikykalok.RynoMusic.MainActivityAlias",
    AppIconType.LEGACY to "com.ikykalok.RynoMusic.MainActivityLegacy",
    AppIconType.STATIC to "com.ikykalok.RynoMusic.MainActivityStatic",
    AppIconType.CAT to "com.ikykalok.RynoMusic.MainActivityCat",
    AppIconType.CRAZY_BLUE to "com.ikykalok.RynoMusic.MainActivityCrazyBlue",
    AppIconType.POOKIE to "com.ikykalok.RynoMusic.MainActivityPookie",
    AppIconType.SKY to "com.ikykalok.RynoMusic.MainActivitySky",
    AppIconType.ECHO_CAT to "com.ikykalok.RynoMusic.MainActivityEchoCat",
    AppIconType.BILLIE_EILISH to "com.ikykalok.RynoMusic.MainActivityBillieEilish",
    AppIconType.SABRINA_CARPENTER to "com.ikykalok.RynoMusic.MainActivitySabrina",
    AppIconType.SABRINA_CARPENTER_2 to "com.ikykalok.RynoMusic.MainActivitySabrina2",
    AppIconType.CRAFT to "com.ikykalok.RynoMusic.MainActivityCraft",
    AppIconType.SADIE to "com.ikykalok.RynoMusic.MainActivitySadie",
    AppIconType.NEON_GLASS to "com.ikykalok.RynoMusic.MainActivityNeonGlass",
    AppIconType.MILLIE_BOBBY_BROWN to "com.ikykalok.RynoMusic.MainActivityMillie",
    AppIconType.POP_ART_MARILYN to "com.ikykalok.RynoMusic.MainActivityPopArtMarilyn",
    AppIconType.EMERALD_MUSE to "com.ikykalok.RynoMusic.MainActivityEmeraldMuse",
    AppIconType.STARLIGHT_SMILE to "com.ikykalok.RynoMusic.MainActivityStarlightSmile",
    AppIconType.CRIMSON_ROYAL to "com.ikykalok.RynoMusic.MainActivityCrimsonRoyal",
    AppIconType.GOLDEN_AURA to "com.ikykalok.RynoMusic.MainActivityGoldenAura",
    AppIconType.AMBER_GLOW to "com.ikykalok.RynoMusic.MainActivityAmberGlow",
    AppIconType.COASTAL_SUN to "com.ikykalok.RynoMusic.MainActivityCoastalSun",
    AppIconType.SCARLET_GRACE to "com.ikykalok.RynoMusic.MainActivityScarletGrace",
    AppIconType.RETRO_SHADES to "com.ikykalok.RynoMusic.MainActivityRetroShades",
    AppIconType.GTA_6 to "com.ikykalok.RynoMusic.MainActivityGta6"
  )

  fun setIcon(context: Context, iconType: AppIconType) {
    val pm = context.packageManager
    val targetAlias = aliasMap[iconType] ?: aliasMap.getValue(AppIconType.DEFAULT)

    // Enable the target alias first so there is never zero enabled launcher activities
    try {
      pm.setComponentEnabledSetting(
        ComponentName(context, targetAlias),
        PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
        PackageManager.DONT_KILL_APP
      )
    } catch (_: Exception) {
      return
    }

    for ((type, aliasName) in aliasMap) {
      if (type != iconType) {
        try {
          pm.setComponentEnabledSetting(
            ComponentName(context, aliasName),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
          )
        } catch (_: Exception) {
          // Ignore individual alias disable failures
        }
      }
    }
  }
}
