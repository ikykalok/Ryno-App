package com.ikykalok.RynoMusic.utils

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
    assertEquals(59, values.size)
    assertEquals(values.size, values.toSet().size)
    assertEquals(58, AppIconType.ICON_58_EMERALD_BOUGH.value)
  }

  @Test
  fun setIconEnablesOnlySelectedAliasAndFallsBackSafely() {
    val context = RuntimeEnvironment.getApplication()
    val pm = context.packageManager

    IconUtils.setIcon(context, AppIconType.ICON_01_GOLDEN_FLOCK)

    val goldenComponent = ComponentName(context, "com.ikykalok.RynoMusic.MainActivityIcon01GoldenFlock")
    val defaultComponent = ComponentName(context, "com.ikykalok.RynoMusic.MainActivityAlias")
    assertEquals(
      PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
      pm.getComponentEnabledSetting(goldenComponent),
    )
    assertEquals(
      PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
      pm.getComponentEnabledSetting(defaultComponent),
    )

    IconUtils.setIcon(context, AppIconType.DEFAULT)
    assertEquals(
      PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
      pm.getComponentEnabledSetting(defaultComponent),
    )
    assertEquals(
      PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
      pm.getComponentEnabledSetting(goldenComponent),
    )
  }
}
