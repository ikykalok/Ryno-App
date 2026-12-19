package com.ikykalok.RynoMusic.utils


import echo.music.iad1tya.utils.*
import android.content.ComponentName
import android.content.pm.PackageManager
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28], manifest = Config.NONE)
class IconUtilsTest {
  @Test
  fun appIconTypesHaveUniquePersistedValues() {
    val values = AppIconType.entries.map { it.value }
    assertEquals(values.size, values.toSet().size)
    assertEquals(20, AppIconType.GTA_6.value)
  }

  @Test
  fun setIconEnablesOnlySelectedAliasIncludingGta6() {
    val context = RuntimeEnvironment.getApplication()
    val pm = context.packageManager

    val aliases =
      listOf(
        "com.ikykalok.RynoMusic.MainActivityAlias",
        "com.ikykalok.RynoMusic.MainActivityLegacy",
        "com.ikykalok.RynoMusic.MainActivityStatic",
        "com.ikykalok.RynoMusic.MainActivityCat",
        "com.ikykalok.RynoMusic.MainActivityCrazyBlue",
        "com.ikykalok.RynoMusic.MainActivityPookie",
        "com.ikykalok.RynoMusic.MainActivitySky",
        "com.ikykalok.RynoMusic.MainActivityEchoCat",
        "com.ikykalok.RynoMusic.MainActivityBillieEilish",
        "com.ikykalok.RynoMusic.MainActivitySabrina",
        "com.ikykalok.RynoMusic.MainActivitySabrina2",
        "com.ikykalok.RynoMusic.MainActivityCraft",
        "com.ikykalok.RynoMusic.MainActivitySadie",
        "com.ikykalok.RynoMusic.MainActivityNeonGlass",
        "com.ikykalok.RynoMusic.MainActivityMillie",
        "com.ikykalok.RynoMusic.MainActivityGta6",
      )

    IconUtils.setIcon(context, AppIconType.GTA_6)

    val gta6Component = ComponentName(context, "com.ikykalok.RynoMusic.MainActivityGta6")
    assertEquals(
      PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
      pm.getComponentEnabledSetting(gta6Component),
    )
    aliases
      .filter { it != "com.ikykalok.RynoMusic.MainActivityGta6" }
      .forEach { other ->
        assertEquals(
          PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
          pm.getComponentEnabledSetting(ComponentName(context, other)),
        )
      }

    IconUtils.setIcon(context, AppIconType.DEFAULT)
    assertEquals(
      PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
      pm.getComponentEnabledSetting(ComponentName(context, "com.ikykalok.RynoMusic.MainActivityAlias")),
    )
    assertEquals(
      PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
      pm.getComponentEnabledSetting(gta6Component),
    )
  }
}
