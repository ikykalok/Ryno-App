@file:OptIn(ExperimentalMaterial3Api::class)

package com.ikykalok.RynoMusic.ui.screens.settings

import android.app.Activity
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.produceState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap
import androidx.navigation.NavController
import com.ikykalok.RynoMusic.LocalPlayerAwareWindowInsets
import com.ikykalok.RynoMusic.R
import echo.music.iad1tya.constants.AppIconTypeKey
import com.ikykalok.RynoMusic.utils.AppIconType
import com.ikykalok.RynoMusic.utils.CustomIconShortcut
import com.ikykalok.RynoMusic.utils.IconUtils
import com.ikykalok.RynoMusic.utils.rememberEnumPreference
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun AppIconSettingsScreen(
  navController: NavController,
  activity: Activity,
  snackbarHostState: SnackbarHostState,
) {
  val (appIconType, onAppIconTypeChange) =
    rememberEnumPreference(AppIconTypeKey, defaultValue = AppIconType.DEFAULT)
  val coroutineScope = rememberCoroutineScope()

  // The picture the user picked for a custom home-screen icon, while they are framing it.
  var customIconSource by remember { mutableStateOf<Bitmap?>(null) }
  val pickCustomIcon =
    rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
      if (uri == null) return@rememberLauncherForActivityResult
      coroutineScope.launch {
        val bitmap = withContext(Dispatchers.IO) { CustomIconShortcut.decode(activity, uri) }
        if (bitmap != null) {
          customIconSource = bitmap
        } else {
          snackbarHostState.showSnackbar(activity.getString(R.string.custom_icon_failed))
        }
      }
    }

  fun startCustomIcon() {
    if (!CustomIconShortcut.isSupported(activity)) {
      coroutineScope.launch {
        snackbarHostState.showSnackbar(activity.getString(R.string.custom_icon_unsupported))
      }
      return
    }
    pickCustomIcon.launch(
      PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
    )
  }

  fun addCustomIcon(source: Bitmap, zoom: Float, panX: Float, panY: Float, label: String) {
    coroutineScope.launch {
      val result =
        withContext(Dispatchers.IO) {
          val icon = CustomIconShortcut.render(source, zoom, panX, panY)
          CustomIconShortcut.pin(activity, icon, label)
        }
      val message =
        when (result) {
          CustomIconShortcut.PinResult.REQUESTED -> R.string.custom_icon_confirm
          CustomIconShortcut.PinResult.UPDATED -> R.string.custom_icon_updated
          CustomIconShortcut.PinResult.FAILED -> R.string.custom_icon_failed
        }
      snackbarHostState.showSnackbar(activity.getString(message))
    }
  }

  customIconSource?.let { source ->
    CustomIconEditorDialog(
      source = source,
      defaultLabel = activity.getString(R.string.app_name),
      onDismiss = { customIconSource = null },
      onConfirm = { zoom, panX, panY, label ->
        customIconSource = null
        addCustomIcon(source, zoom, panX, panY, label)
      },
    )
  }

  fun handleIconChange(iconType: AppIconType) {
    if (appIconType == iconType) return
    onAppIconTypeChange(iconType)
    IconUtils.setIcon(activity, iconType)
    coroutineScope.launch {
      val result =
        snackbarHostState.showSnackbar(
          message = "Icon updated, restart to apply",
          actionLabel = "Restart",
        )
      if (result == SnackbarResult.ActionPerformed) {
        val packageManager = activity.packageManager
        val intent = packageManager.getLaunchIntentForPackage(activity.packageName)
        if (intent != null) {
          val componentName = intent.component
          val mainIntent = android.content.Intent.makeRestartActivityTask(componentName)
          activity.startActivity(mainIntent)
          Runtime.getRuntime().exit(0)
        }
      }
    }
  }

  Scaffold(
    containerColor = MaterialTheme.colorScheme.surface,
    topBar = {
      TopAppBar(
        title = { Text("App Icon", fontWeight = FontWeight.Bold) },
        navigationIcon = {
          IconButton(onClick = { navController.navigateUp() }) {
            Icon(painter = painterResource(R.drawable.arrow_back), contentDescription = "Back")
          }
        },
        colors =
          TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface),
      )
    },
  ) { innerPadding ->
    val icons =
      listOf(
          AppIconOption(
            AppIconType.DEFAULT,
            "Ryno Music",
            "Classic official Ryno Music icon",
            R.mipmap.ic_launcher,
          ),
          AppIconOption(
            AppIconType.ICON_12_ALPINE_TRAIL,
            "Alpine Trail",
            "Classic oil painting of rugged mountain cliffs",
            R.mipmap.ic_launcher_ryno_12_alpine_trail,
          ),
          AppIconOption(
            AppIconType.ICON_06_AMBER_ALLEY,
            "Amber Alley",
            "Warm glowing lanterns along a quiet street",
            R.mipmap.ic_launcher_ryno_06_amber_alley,
          ),
          AppIconOption(
            AppIconType.ICON_33_AUTUMN_CANOPY,
            "Autumn Canopy",
            "Golden leaves framed against a crisp blue sky",
            R.mipmap.ic_launcher_ryno_33_autumn_canopy,
          ),
          AppIconOption(
            AppIconType.ICON_36_AZURE_WINGS,
            "Azure Wings",
            "Flock of white birds in watercolor sky",
            R.mipmap.ic_launcher_ryno_36_azure_wings,
          ),
          AppIconOption(
            AppIconType.ICON_27_BALLOON_VALLEY,
            "Balloon Valley",
            "Pastel hillside dotted with tiny hot air balloons",
            R.mipmap.ic_launcher_ryno_27_balloon_valley,
          ),
          AppIconOption(
            AppIconType.ICON_03_BLAZING_MIND,
            "Blazing Mind",
            "Surreal rooftop figure with starry flame",
            R.mipmap.ic_launcher_ryno_03_blazing_mind,
          ),
          AppIconOption(
            AppIconType.ICON_47_BLOSSOM_SHUTTER,
            "Blossom Shutter",
            "Blue wooden window framed by white flowers",
            R.mipmap.ic_launcher_ryno_47_blossom_shutter,
          ),
          AppIconOption(
            AppIconType.ICON_14_BREEZY_RIDGE,
            "Breezy Ridge",
            "Two figures gazing over a sunlit sea",
            R.mipmap.ic_launcher_ryno_14_breezy_ridge,
          ),
          AppIconOption(
            AppIconType.ICON_10_CELESTIAL_FRESCO,
            "Celestial Fresco",
            "Classical renaissance cloud and angel ceiling",
            R.mipmap.ic_launcher_ryno_10_celestial_fresco,
          ),
          AppIconOption(
            AppIconType.ICON_19_CHAINED_STRATEGY,
            "Chained Strategy",
            "Shackled hands sketching a red chess piece",
            R.mipmap.ic_launcher_ryno_19_chained_strategy,
          ),
          AppIconOption(
            AppIconType.ICON_21_CLOUD_BRIDGE,
            "Cloud Bridge",
            "Wooden walkway winding through towering clouds",
            R.mipmap.ic_launcher_ryno_21_cloud_bridge,
          ),
          AppIconOption(
            AppIconType.ICON_26_CLOUD_CARNIVAL,
            "Cloud Carnival",
            "Ferris wheel rising out of fluffy clouds",
            R.mipmap.ic_launcher_ryno_26_cloud_carnival,
          ),
          AppIconOption(
            AppIconType.ICON_18_CLOUD_PEEKER,
            "Cloud Peeker",
            "Surreal eye peeking through torn blue sky",
            R.mipmap.ic_launcher_ryno_18_cloud_peeker,
          ),
          AppIconOption(
            AppIconType.ICON_44_COASTAL_TOWER,
            "Coastal Tower",
            "Anime-style lighthouse overlooking turquoise waves",
            R.mipmap.ic_launcher_ryno_44_coastal_tower,
          ),
          AppIconOption(
            AppIconType.ICON_51_COBALT_AURA,
            "Cobalt Aura",
            "Painterly blue silhouette radiating bright light",
            R.mipmap.ic_launcher_ryno_51_cobalt_aura,
          ),
          AppIconOption(
            AppIconType.ICON_31_COSMIC_DRIFT,
            "Cosmic Drift",
            "Astronaut floating inside a swirling ocean vortex",
            R.mipmap.ic_launcher_ryno_31_cosmic_drift,
          ),
          AppIconOption(
            AppIconType.ICON_35_COZY_BUNNY,
            "Cozy Bunny",
            "Playful rabbit peeking behind pastel art blocks",
            R.mipmap.ic_launcher_ryno_35_cozy_bunny,
          ),
          AppIconOption(
            AppIconType.ICON_57_CRIMSON_BLOOMS,
            "Crimson Blooms",
            "Flame-red tree blossoms under paper-plane sky",
            R.mipmap.ic_launcher_ryno_57_crimson_blooms,
          ),
          AppIconOption(
            AppIconType.ICON_46_DOUBLE_THUMBS,
            "Double Thumbs",
            "Minimalist ink hands giving thumbs up afloat",
            R.mipmap.ic_launcher_ryno_46_double_thumbs,
          ),
          AppIconOption(
            AppIconType.ICON_58_EMERALD_BOUGH,
            "Emerald Bough",
            "Lush green treetop beneath drifting clouds",
            R.mipmap.ic_launcher_ryno_58_emerald_bough,
          ),
          AppIconOption(
            AppIconType.ICON_54_FLOATING_CASEMENT,
            "Floating Casement",
            "Surreal open window hovering over dark waves",
            R.mipmap.ic_launcher_ryno_54_floating_casement,
          ),
          AppIconOption(
            AppIconType.ICON_40_FLOWER_BOX,
            "Flower Box",
            "Pastel window box with butterfly and blooms",
            R.mipmap.ic_launcher_ryno_40_flower_box,
          ),
          AppIconOption(
            AppIconType.ICON_39_FRAYED_CORD,
            "Frayed Cord",
            "Minimalist quote art with parted rope",
            R.mipmap.ic_launcher_ryno_39_frayed_cord,
          ),
          AppIconOption(
            AppIconType.ICON_53_FREE_SPIRIT,
            "Free Spirit",
            "Oil painting of arms raised toward flying birds",
            R.mipmap.ic_launcher_ryno_53_free_spirit,
          ),
          AppIconOption(
            AppIconType.ICON_01_GOLDEN_FLOCK,
            "Golden Flock",
            "Birds soaring past a warm golden sun",
            R.mipmap.ic_launcher_ryno_01_golden_flock,
          ),
          AppIconOption(
            AppIconType.ICON_52_GOLDEN_WINDOW,
            "Golden Window",
            "Bluebird silhouettes and sunflower in warm light",
            R.mipmap.ic_launcher_ryno_52_golden_window,
          ),
          AppIconOption(
            AppIconType.ICON_56_IMPRESSIONIST_RIVER,
            "Impressionist River",
            "Soft pastel reflection of riverside trees",
            R.mipmap.ic_launcher_ryno_56_impressionist_river,
          ),
          AppIconOption(
            AppIconType.ICON_04_JAPANDI_PEAKS,
            "Japandi Peaks",
            "Minimalist misty mountains and flying birds",
            R.mipmap.ic_launcher_ryno_04_japandi_peaks,
          ),
          AppIconOption(
            AppIconType.ICON_29_LEAFY_CLOUD,
            "Leafy Cloud",
            "Green branch crossing a bright cumulus cloud",
            R.mipmap.ic_launcher_ryno_29_leafy_cloud,
          ),
          AppIconOption(
            AppIconType.ICON_41_MIDNIGHT_SWIRL,
            "Midnight Swirl",
            "Bare branches against a starry cobalt sky",
            R.mipmap.ic_launcher_ryno_41_midnight_swirl,
          ),
          AppIconOption(
            AppIconType.ICON_24_MISTY_BEACON,
            "Misty Beacon",
            "Monochrome textured lighthouse by calm water",
            R.mipmap.ic_launcher_ryno_24_misty_beacon,
          ),
          AppIconOption(
            AppIconType.ICON_09_OCEAN_SWELL,
            "Ocean Swell",
            "Painted deep blue waves and distant ship",
            R.mipmap.ic_launcher_ryno_09_ocean_swell,
          ),
          AppIconOption(
            AppIconType.ICON_15_PAPER_DRIFT,
            "Paper Drift",
            "Origami boat floating on calm glassy water",
            R.mipmap.ic_launcher_ryno_15_paper_drift,
          ),
          AppIconOption(
            AppIconType.ICON_48_PARK_BENCH,
            "Park Bench",
            "Watercolor green trees beside a quiet bench",
            R.mipmap.ic_launcher_ryno_48_park_bench,
          ),
          AppIconOption(
            AppIconType.ICON_45_PINE_HORIZON,
            "Pine Horizon",
            "White birds gliding over deep blue sea",
            R.mipmap.ic_launcher_ryno_45_pine_horizon,
          ),
          AppIconOption(
            AppIconType.ICON_07_ROBIN_PERCH,
            "Robin Perch",
            "Delicate watercolor robin on a twig",
            R.mipmap.ic_launcher_ryno_07_robin_perch,
          ),
          AppIconOption(
            AppIconType.ICON_50_ROOFTOP_EDGE,
            "Rooftop Edge",
            "Solitary figure perched against a vivid blue sky",
            R.mipmap.ic_launcher_ryno_50_rooftop_edge,
          ),
          AppIconOption(
            AppIconType.ICON_17_SACRED_GLOW,
            "Sacred Glow",
            "Warm backlit silhouettes in painterly teal",
            R.mipmap.ic_launcher_ryno_17_sacred_glow,
          ),
          AppIconOption(
            AppIconType.ICON_32_SAGE_FLIGHT,
            "Sage Flight",
            "Line of birds crossing a muted green moon",
            R.mipmap.ic_launcher_ryno_32_sage_flight,
          ),
          AppIconOption(
            AppIconType.ICON_08_SAGE_HORIZON,
            "Sage Horizon",
            "Botanical silhouette against a sage sun",
            R.mipmap.ic_launcher_ryno_08_sage_horizon,
          ),
          AppIconOption(
            AppIconType.ICON_02_SEASONAL_BRANCH,
            "Seasonal Branch",
            "Watercolor blossoms across four seasonal panels",
            R.mipmap.ic_launcher_ryno_02_seasonal_branch,
          ),
          AppIconOption(
            AppIconType.ICON_28_SHADOWED_WINDOW,
            "Shadowed Window",
            "Floral window framed by flying bird shadows",
            R.mipmap.ic_launcher_ryno_28_shadowed_window,
          ),
          AppIconOption(
            AppIconType.ICON_23_SKYLINE_PERCH,
            "Skyline Perch",
            "Boy with headphones sitting above the clouds",
            R.mipmap.ic_launcher_ryno_23_skyline_perch,
          ),
          AppIconOption(
            AppIconType.ICON_16_SKYLINE_WHEEL,
            "Skyline Wheel",
            "Pale blue ferris wheel against city clouds",
            R.mipmap.ic_launcher_ryno_16_skyline_wheel,
          ),
          AppIconOption(
            AppIconType.ICON_38_SKYWARD_CROWN,
            "Skyward Crown",
            "Silhouetted treetop reaching into bright clouds",
            R.mipmap.ic_launcher_ryno_38_skyward_crown,
          ),
          AppIconOption(
            AppIconType.ICON_05_SNOWY_SHRINE,
            "Snowy Shrine",
            "Lone traveler ascending a snowy torii path",
            R.mipmap.ic_launcher_ryno_05_snowy_shrine,
          ),
          AppIconOption(
            AppIconType.ICON_13_SOLAR_EMBRACE,
            "Solar Embrace",
            "Vibrant impasto figure greeting the sun",
            R.mipmap.ic_launcher_ryno_13_solar_embrace,
          ),
          AppIconOption(
            AppIconType.ICON_55_SONGBIRD_STUDY,
            "Songbird Study",
            "Vintage ornithology illustration of perched birds",
            R.mipmap.ic_launcher_ryno_55_songbird_study,
          ),
          AppIconOption(
            AppIconType.ICON_42_SPRING_CANOPY,
            "Spring Canopy",
            "Sunlit green leaves against vivid blue sky",
            R.mipmap.ic_launcher_ryno_42_spring_canopy,
          ),
          AppIconOption(
            AppIconType.ICON_30_STARRY_SUNFLOWER,
            "Starry Sunflower",
            "Van Gogh inspired blue night and lone bloom",
            R.mipmap.ic_launcher_ryno_30_starry_sunflower,
          ),
          AppIconOption(
            AppIconType.ICON_37_SUMMIT_CLIMB,
            "Summit Climb",
            "Minimalist climber scaling a steep ink ridge",
            R.mipmap.ic_launcher_ryno_37_summit_climb,
          ),
          AppIconOption(
            AppIconType.ICON_34_SUNLIT_SILL,
            "Sunlit Sill",
            "Cat silhouette sitting by a warm laundry window",
            R.mipmap.ic_launcher_ryno_34_sunlit_sill,
          ),
          AppIconOption(
            AppIconType.ICON_25_SUNLIT_VILLA,
            "Sunlit Villa",
            "Clean watercolor sketch of a modern home",
            R.mipmap.ic_launcher_ryno_25_sunlit_villa,
          ),
          AppIconOption(
            AppIconType.ICON_22_SUNSET_WINDOW,
            "Sunset Window",
            "Minimalist line sketch watching a crimson sun",
            R.mipmap.ic_launcher_ryno_22_sunset_window,
          ),
          AppIconOption(
            AppIconType.ICON_49_TWILIGHT_CLOUD,
            "Twilight Cloud",
            "Golden cloud and crescent moon through branches",
            R.mipmap.ic_launcher_ryno_49_twilight_cloud,
          ),
          AppIconOption(
            AppIconType.ICON_11_VINTAGE_FLORA,
            "Vintage Flora",
            "Botanical tapestry of muted pink blossoms",
            R.mipmap.ic_launcher_ryno_11_vintage_flora,
          ),
          AppIconOption(
            AppIconType.ICON_20_WINDING_INK,
            "Winding Ink",
            "Expressive sketch path through tangled woods",
            R.mipmap.ic_launcher_ryno_20_winding_ink,
          ),
          AppIconOption(
            AppIconType.ICON_43_WISTERIA_PANE,
            "Wisteria Pane",
            "Blue sky reflected in a flower-framed window",
            R.mipmap.ic_launcher_ryno_43_wisteria_pane,
          ),
        )

    LazyColumn(
      modifier =
        Modifier.fillMaxSize()
          .background(MaterialTheme.colorScheme.surface)
          .windowInsetsPadding(
            LocalPlayerAwareWindowInsets.current.only(WindowInsetsSides.Horizontal),
          )
          .padding(innerPadding)
          .padding(horizontal = 16.dp),
    ) {
      item(key = "custom_icon_card") {
        Spacer(modifier = Modifier.height(8.dp))

        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(24.dp),
          colors =
            CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
          elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        ) {
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clickable(onClick = ::startCustomIcon)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              painter = painterResource(R.drawable.insert_photo),
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(40.dp),
            )
            Spacer(modifier = Modifier.width(20.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = stringResource(R.string.custom_icon_title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = stringResource(R.string.custom_icon_desc),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
          text = "Choose your launcher icon",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.primary,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.padding(bottom = 12.dp, start = 4.dp),
        )
      }

      itemsIndexed(items = icons, key = { _, opt -> opt.type.name }) { index, option ->
        val shape =
          when {
            icons.size == 1 -> RoundedCornerShape(24.dp)
            index == 0 ->
              RoundedCornerShape(
                topStart = 24.dp,
                topEnd = 24.dp,
                bottomStart = 4.dp,
                bottomEnd = 4.dp,
              )
            index == icons.size - 1 ->
              RoundedCornerShape(
                topStart = 4.dp,
                topEnd = 4.dp,
                bottomStart = 24.dp,
                bottomEnd = 24.dp,
              )
            else -> RoundedCornerShape(4.dp)
          }

        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = shape,
          colors =
            CardDefaults.cardColors(
              containerColor =
                if (appIconType == option.type)
                  MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                else MaterialTheme.colorScheme.surfaceContainerHigh,
            ),
          elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        ) {
          AppIconRow(
            option = option,
            isSelected = (appIconType == option.type),
            onClick = { handleIconChange(option.type) },
          )
        }

        if (index < icons.size - 1) {
          Spacer(modifier = Modifier.height(2.dp))
        }
      }

      item(key = "footer") {
        Spacer(
          modifier =
            Modifier.windowInsetsPadding(
              LocalPlayerAwareWindowInsets.current.only(WindowInsetsSides.Bottom),
            ),
        )
        Spacer(modifier = Modifier.height(16.dp))
      }
    }
  }
}

data class AppIconOption(
  val type: AppIconType,
  val title: String,
  val description: String,
  val iconRes: Int,
)

@Composable
fun AppIconRow(option: AppIconOption, isSelected: Boolean, onClick: () -> Unit) {
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clickable(onClick = onClick)
        .padding(horizontal = 20.dp, vertical = 16.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    val context = LocalContext.current
    val bitmap by
      produceState<androidx.compose.ui.graphics.ImageBitmap?>(
        initialValue = null,
        key1 = option.iconRes,
      ) {
        value =
          withContext(Dispatchers.IO) {
            val drawable = ContextCompat.getDrawable(context, option.iconRes)
            drawable?.toBitmap(width = 120, height = 120)?.asImageBitmap()
          }
      }

    Box(
      modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)),
      contentAlignment = Alignment.Center,
    ) {
      bitmap?.let { loadedBitmap ->
        Image(
          bitmap = loadedBitmap,
          contentDescription = null,
          modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(12.dp)),
        )
      }
    }

    Spacer(modifier = Modifier.width(20.dp))

    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = option.title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = option.description,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }

    Spacer(modifier = Modifier.width(8.dp))
    RadioButton(selected = isSelected, onClick = onClick)
  }
}
