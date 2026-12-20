package com.ikykalok.RynoMusic.utils

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

enum class AppIconType(val value: Int) {
  DEFAULT(0),
  ICON_01_GOLDEN_FLOCK(1),
  ICON_02_SEASONAL_BRANCH(2),
  ICON_03_BLAZING_MIND(3),
  ICON_04_JAPANDI_PEAKS(4),
  ICON_05_SNOWY_SHRINE(5),
  ICON_06_AMBER_ALLEY(6),
  ICON_07_ROBIN_PERCH(7),
  ICON_08_SAGE_HORIZON(8),
  ICON_09_OCEAN_SWELL(9),
  ICON_10_CELESTIAL_FRESCO(10),
  ICON_11_VINTAGE_FLORA(11),
  ICON_12_ALPINE_TRAIL(12),
  ICON_13_SOLAR_EMBRACE(13),
  ICON_14_BREEZY_RIDGE(14),
  ICON_15_PAPER_DRIFT(15),
  ICON_16_SKYLINE_WHEEL(16),
  ICON_17_SACRED_GLOW(17),
  ICON_18_CLOUD_PEEKER(18),
  ICON_19_CHAINED_STRATEGY(19),
  ICON_20_WINDING_INK(20),
  ICON_21_CLOUD_BRIDGE(21),
  ICON_22_SUNSET_WINDOW(22),
  ICON_23_SKYLINE_PERCH(23),
  ICON_24_MISTY_BEACON(24),
  ICON_25_SUNLIT_VILLA(25),
  ICON_26_CLOUD_CARNIVAL(26),
  ICON_27_BALLOON_VALLEY(27),
  ICON_28_SHADOWED_WINDOW(28),
  ICON_29_LEAFY_CLOUD(29),
  ICON_30_STARRY_SUNFLOWER(30),
  ICON_31_COSMIC_DRIFT(31),
  ICON_32_SAGE_FLIGHT(32),
  ICON_33_AUTUMN_CANOPY(33),
  ICON_34_SUNLIT_SILL(34),
  ICON_35_COZY_BUNNY(35),
  ICON_36_AZURE_WINGS(36),
  ICON_37_SUMMIT_CLIMB(37),
  ICON_38_SKYWARD_CROWN(38),
  ICON_39_FRAYED_CORD(39),
  ICON_40_FLOWER_BOX(40),
  ICON_41_MIDNIGHT_SWIRL(41),
  ICON_42_SPRING_CANOPY(42),
  ICON_43_WISTERIA_PANE(43),
  ICON_44_COASTAL_TOWER(44),
  ICON_45_PINE_HORIZON(45),
  ICON_46_DOUBLE_THUMBS(46),
  ICON_47_BLOSSOM_SHUTTER(47),
  ICON_48_PARK_BENCH(48),
  ICON_49_TWILIGHT_CLOUD(49),
  ICON_50_ROOFTOP_EDGE(50),
  ICON_51_COBALT_AURA(51),
  ICON_52_GOLDEN_WINDOW(52),
  ICON_53_FREE_SPIRIT(53),
  ICON_54_FLOATING_CASEMENT(54),
  ICON_55_SONGBIRD_STUDY(55),
  ICON_56_IMPRESSIONIST_RIVER(56),
  ICON_57_CRIMSON_BLOOMS(57),
  ICON_58_EMERALD_BOUGH(58)
}

object IconUtils {
  private const val DEFAULT_ALIAS = "com.ikykalok.RynoMusic.MainActivityAlias"

  private val aliasMap = mapOf(
    AppIconType.DEFAULT to "com.ikykalok.RynoMusic.MainActivityAlias",
    AppIconType.ICON_01_GOLDEN_FLOCK to "com.ikykalok.RynoMusic.MainActivityIcon01GoldenFlock",
    AppIconType.ICON_02_SEASONAL_BRANCH to "com.ikykalok.RynoMusic.MainActivityIcon02SeasonalBranch",
    AppIconType.ICON_03_BLAZING_MIND to "com.ikykalok.RynoMusic.MainActivityIcon03BlazingMind",
    AppIconType.ICON_04_JAPANDI_PEAKS to "com.ikykalok.RynoMusic.MainActivityIcon04JapandiPeaks",
    AppIconType.ICON_05_SNOWY_SHRINE to "com.ikykalok.RynoMusic.MainActivityIcon05SnowyShrine",
    AppIconType.ICON_06_AMBER_ALLEY to "com.ikykalok.RynoMusic.MainActivityIcon06AmberAlley",
    AppIconType.ICON_07_ROBIN_PERCH to "com.ikykalok.RynoMusic.MainActivityIcon07RobinPerch",
    AppIconType.ICON_08_SAGE_HORIZON to "com.ikykalok.RynoMusic.MainActivityIcon08SageHorizon",
    AppIconType.ICON_09_OCEAN_SWELL to "com.ikykalok.RynoMusic.MainActivityIcon09OceanSwell",
    AppIconType.ICON_10_CELESTIAL_FRESCO to "com.ikykalok.RynoMusic.MainActivityIcon10CelestialFresco",
    AppIconType.ICON_11_VINTAGE_FLORA to "com.ikykalok.RynoMusic.MainActivityIcon11VintageFlora",
    AppIconType.ICON_12_ALPINE_TRAIL to "com.ikykalok.RynoMusic.MainActivityIcon12AlpineTrail",
    AppIconType.ICON_13_SOLAR_EMBRACE to "com.ikykalok.RynoMusic.MainActivityIcon13SolarEmbrace",
    AppIconType.ICON_14_BREEZY_RIDGE to "com.ikykalok.RynoMusic.MainActivityIcon14BreezyRidge",
    AppIconType.ICON_15_PAPER_DRIFT to "com.ikykalok.RynoMusic.MainActivityIcon15PaperDrift",
    AppIconType.ICON_16_SKYLINE_WHEEL to "com.ikykalok.RynoMusic.MainActivityIcon16SkylineWheel",
    AppIconType.ICON_17_SACRED_GLOW to "com.ikykalok.RynoMusic.MainActivityIcon17SacredGlow",
    AppIconType.ICON_18_CLOUD_PEEKER to "com.ikykalok.RynoMusic.MainActivityIcon18CloudPeeker",
    AppIconType.ICON_19_CHAINED_STRATEGY to "com.ikykalok.RynoMusic.MainActivityIcon19ChainedStrategy",
    AppIconType.ICON_20_WINDING_INK to "com.ikykalok.RynoMusic.MainActivityIcon20WindingInk",
    AppIconType.ICON_21_CLOUD_BRIDGE to "com.ikykalok.RynoMusic.MainActivityIcon21CloudBridge",
    AppIconType.ICON_22_SUNSET_WINDOW to "com.ikykalok.RynoMusic.MainActivityIcon22SunsetWindow",
    AppIconType.ICON_23_SKYLINE_PERCH to "com.ikykalok.RynoMusic.MainActivityIcon23SkylinePerch",
    AppIconType.ICON_24_MISTY_BEACON to "com.ikykalok.RynoMusic.MainActivityIcon24MistyBeacon",
    AppIconType.ICON_25_SUNLIT_VILLA to "com.ikykalok.RynoMusic.MainActivityIcon25SunlitVilla",
    AppIconType.ICON_26_CLOUD_CARNIVAL to "com.ikykalok.RynoMusic.MainActivityIcon26CloudCarnival",
    AppIconType.ICON_27_BALLOON_VALLEY to "com.ikykalok.RynoMusic.MainActivityIcon27BalloonValley",
    AppIconType.ICON_28_SHADOWED_WINDOW to "com.ikykalok.RynoMusic.MainActivityIcon28ShadowedWindow",
    AppIconType.ICON_29_LEAFY_CLOUD to "com.ikykalok.RynoMusic.MainActivityIcon29LeafyCloud",
    AppIconType.ICON_30_STARRY_SUNFLOWER to "com.ikykalok.RynoMusic.MainActivityIcon30StarrySunflower",
    AppIconType.ICON_31_COSMIC_DRIFT to "com.ikykalok.RynoMusic.MainActivityIcon31CosmicDrift",
    AppIconType.ICON_32_SAGE_FLIGHT to "com.ikykalok.RynoMusic.MainActivityIcon32SageFlight",
    AppIconType.ICON_33_AUTUMN_CANOPY to "com.ikykalok.RynoMusic.MainActivityIcon33AutumnCanopy",
    AppIconType.ICON_34_SUNLIT_SILL to "com.ikykalok.RynoMusic.MainActivityIcon34SunlitSill",
    AppIconType.ICON_35_COZY_BUNNY to "com.ikykalok.RynoMusic.MainActivityIcon35CozyBunny",
    AppIconType.ICON_36_AZURE_WINGS to "com.ikykalok.RynoMusic.MainActivityIcon36AzureWings",
    AppIconType.ICON_37_SUMMIT_CLIMB to "com.ikykalok.RynoMusic.MainActivityIcon37SummitClimb",
    AppIconType.ICON_38_SKYWARD_CROWN to "com.ikykalok.RynoMusic.MainActivityIcon38SkywardCrown",
    AppIconType.ICON_39_FRAYED_CORD to "com.ikykalok.RynoMusic.MainActivityIcon39FrayedCord",
    AppIconType.ICON_40_FLOWER_BOX to "com.ikykalok.RynoMusic.MainActivityIcon40FlowerBox",
    AppIconType.ICON_41_MIDNIGHT_SWIRL to "com.ikykalok.RynoMusic.MainActivityIcon41MidnightSwirl",
    AppIconType.ICON_42_SPRING_CANOPY to "com.ikykalok.RynoMusic.MainActivityIcon42SpringCanopy",
    AppIconType.ICON_43_WISTERIA_PANE to "com.ikykalok.RynoMusic.MainActivityIcon43WisteriaPane",
    AppIconType.ICON_44_COASTAL_TOWER to "com.ikykalok.RynoMusic.MainActivityIcon44CoastalTower",
    AppIconType.ICON_45_PINE_HORIZON to "com.ikykalok.RynoMusic.MainActivityIcon45PineHorizon",
    AppIconType.ICON_46_DOUBLE_THUMBS to "com.ikykalok.RynoMusic.MainActivityIcon46DoubleThumbs",
    AppIconType.ICON_47_BLOSSOM_SHUTTER to "com.ikykalok.RynoMusic.MainActivityIcon47BlossomShutter",
    AppIconType.ICON_48_PARK_BENCH to "com.ikykalok.RynoMusic.MainActivityIcon48ParkBench",
    AppIconType.ICON_49_TWILIGHT_CLOUD to "com.ikykalok.RynoMusic.MainActivityIcon49TwilightCloud",
    AppIconType.ICON_50_ROOFTOP_EDGE to "com.ikykalok.RynoMusic.MainActivityIcon50RooftopEdge",
    AppIconType.ICON_51_COBALT_AURA to "com.ikykalok.RynoMusic.MainActivityIcon51CobaltAura",
    AppIconType.ICON_52_GOLDEN_WINDOW to "com.ikykalok.RynoMusic.MainActivityIcon52GoldenWindow",
    AppIconType.ICON_53_FREE_SPIRIT to "com.ikykalok.RynoMusic.MainActivityIcon53FreeSpirit",
    AppIconType.ICON_54_FLOATING_CASEMENT to "com.ikykalok.RynoMusic.MainActivityIcon54FloatingCasement",
    AppIconType.ICON_55_SONGBIRD_STUDY to "com.ikykalok.RynoMusic.MainActivityIcon55SongbirdStudy",
    AppIconType.ICON_56_IMPRESSIONIST_RIVER to "com.ikykalok.RynoMusic.MainActivityIcon56ImpressionistRiver",
    AppIconType.ICON_57_CRIMSON_BLOOMS to "com.ikykalok.RynoMusic.MainActivityIcon57CrimsonBlooms",
    AppIconType.ICON_58_EMERALD_BOUGH to "com.ikykalok.RynoMusic.MainActivityIcon58EmeraldBough"
  )

  fun setIcon(context: Context, iconType: AppIconType) {
    val pm = context.packageManager
    val targetAlias = aliasMap[iconType] ?: DEFAULT_ALIAS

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

  /**
   * Ensures at least one valid launcher alias is enabled (e.g., after upgrading from an
   * older version whose previously selected alternate icon was removed).
   */
  fun ensureValidLauncherIcon(context: Context) {
    val pm = context.packageManager
    val hasEnabledAlias = aliasMap.entries.any { (type, aliasName) ->
      try {
        val state = pm.getComponentEnabledSetting(ComponentName(context, aliasName))
        state == PackageManager.COMPONENT_ENABLED_STATE_ENABLED ||
          (type == AppIconType.DEFAULT && state == PackageManager.COMPONENT_ENABLED_STATE_DEFAULT)
      } catch (_: Exception) {
        false
      }
    }
    if (!hasEnabledAlias) {
      setIcon(context, AppIconType.DEFAULT)
    }
  }
}
