@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.ikykalok.RynoMusic.ui.screens.settings

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ikykalok.RynoMusic.BuildConfig
import com.ikykalok.RynoMusic.LocalPlayerAwareWindowInsets
import com.ikykalok.RynoMusic.R
import com.ikykalok.RynoMusic.ui.component.IconButton
import com.ikykalok.RynoMusic.ui.component.Material3SettingsGroup
import com.ikykalok.RynoMusic.ui.component.Material3SettingsItem
import com.ikykalok.RynoMusic.ui.utils.backToMain
import com.ikykalok.RynoMusic.ui.utils.safeOpenUri

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
  navController: NavController,
  scrollBehavior: TopAppBarScrollBehavior,
  onBack: (() -> Unit)? = null,
  highlightKey: String? = null
) {
  val context = LocalContext.current

  val openTelegram: () -> Unit = {
    try {
      val tgIntent =
        Intent(Intent.ACTION_VIEW, Uri.parse("tg://resolve?domain=Tero_music1")).apply {
          addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
      context.startActivity(tgIntent)
    } catch (_: ActivityNotFoundException) {
      context.safeOpenUri("https://t.me/Tero_music1")
    } catch (_: Exception) {
      context.safeOpenUri("https://t.me/Tero_music1")
    }
  }

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.surface,
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = stringResource(R.string.about),
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        },
        navigationIcon = {
          IconButton(
            onClick = { onBack?.invoke() ?: navController.navigateUp() },
            onLongClick = navController::backToMain,
          ) {
            Icon(painterResource(R.drawable.arrow_back), contentDescription = null)
          }
        },
        windowInsets = TopAppBarDefaults.windowInsets,
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainer,
          ),
        scrollBehavior = scrollBehavior,
      )
    },
  ) { innerPadding ->
    LazyColumn(
      modifier =
        Modifier.fillMaxSize()
          .windowInsetsPadding(
            LocalPlayerAwareWindowInsets.current.only(
              WindowInsetsSides.Horizontal,
            ),
          ),
      contentPadding =
        PaddingValues(
          start = 16.dp,
          top = innerPadding.calculateTopPadding() + 8.dp,
          end = 16.dp,
          bottom =
            androidx.compose.foundation.layout.WindowInsets.systemBars
              .asPaddingValues()
              .calculateBottomPadding() + 32.dp,
        ),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item { AboutAppCard() }

      item {
        Column(modifier = Modifier.fillMaxWidth()) {
          com.ikykalok.RynoMusic.ui.component.PreferenceGroupTitle(title = "Contributors")
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable { context.safeOpenUri("https://github.com/ikykalok") }
                .padding(vertical = 8.dp, horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Image(
              painter = painterResource(R.drawable.alok_avatar),
              contentDescription = "Alok (ikykalok)",
              modifier = Modifier.size(48.dp).clip(CircleShape),
              contentScale = ContentScale.Crop
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
              Text(
                text = "Alok",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
              )
              Text(
                text = "ikykalok",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }
      }

      item {
        Material3SettingsGroup(
          title = "Developer",
          items =
            listOf(
              Material3SettingsItem(
                icon = painterResource(R.drawable.github),
                title = { Text("GitHub") },
                description = { Text("github.com/ikykalok") },
                onClick = { context.safeOpenUri("https://github.com/ikykalok") }
              ),
              Material3SettingsItem(
                icon = painterResource(R.drawable.website),
                title = { Text("Website") },
                description = { Text("music.itsalok.in") },
                onClick = { context.safeOpenUri("https://music.itsalok.in") }
              ),
              Material3SettingsItem(
                icon = painterResource(R.drawable.ic_instagram_new),
                title = { Text("Instagram") },
                description = { Text("@ikyk.alok") },
                onClick = { context.safeOpenUri("https://www.instagram.com/ikyk.alok") }
              ),
              Material3SettingsItem(
                icon = painterResource(R.drawable.ic_x_new),
                title = { Text("X (Twitter)") },
                description = { Text("@ikykAlok") },
                onClick = { context.safeOpenUri("https://x.com/ikykAlok") }
              )
            )
        )
      }

      item {
        Material3SettingsGroup(
          title = "Support",
          items =
            listOf(
              Material3SettingsItem(
                icon = painterResource(R.drawable.coffee),
                title = { Text("Buy Me a Coffee") },
                description = { Text("buymeacoffee.com/ikyk") },
                onClick = { context.safeOpenUri("https://buymeacoffee.com/ikyk") }
              ),
              Material3SettingsItem(
                icon = painterResource(R.drawable.upi_new),
                title = { Text("UPI") },
                description = { Text("7014180967@fam") },
                onClick = {
                  context.safeOpenUri(
                    "https://intradeus.github.io/http-protocol-redirector/?r=upi://pay?pa=7014180967@fam&pn=Alok&am=&tn=Thank%20You%20so%20much%20for%20this%20support"
                  )
                }
              )
            )
        )
      }

      item {
        Material3SettingsGroup(
          title = "Community",
          items =
            listOf(
              Material3SettingsItem(
                icon = painterResource(R.drawable.ic_telegram_new),
                title = { Text("Telegram") },
                description = { Text("t.me/Tero_music1") },
                onClick = openTelegram
              )
            )
        )
      }

      /* item {
          AboutSectionCard(title = "App") {
              AboutActionRow(
                  icon = painterResource(R.drawable.github),
                  title = "GitHub",
                  subtitle = "EchoMusicApp/Echo-Music",
                  onClick = { uriHandler.openUri("https://github.com/EchoMusicApp/Echo-Music") },
              )
              AboutDivider()
              AboutActionRow(
                  icon = painterResource(R.drawable.ic_discord_new),
                  title = "Discord",
                  subtitle = "discord.gg/EcfV3AxH5c",
                  onClick = { uriHandler.openUri("https://discord.gg/EcfV3AxH5c") },
              )
              AboutDivider()
              AboutActionRow(
                  icon = painterResource(R.drawable.ic_telegram_new),
                  title = "Telegram",
                  subtitle = "t.me/EchoMusicApp",
                  onClick = { uriHandler.openUri("https://t.me/EchoMusicApp") },
              )
          }
      } */

    }
  }
}

@Composable
private fun AboutAppCard() {
  Column(
    modifier = Modifier.fillMaxWidth().padding(vertical = 28.dp, horizontal = 20.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f

    var isEasterEggActive by remember { mutableStateOf(false) }
    val rotation by
      animateFloatAsState(
        targetValue = if (isEasterEggActive) 180f else 0f,
        animationSpec =
          spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "flip"
      )

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by
      animateFloatAsState(
        targetValue = if (isPressed) 0.85f else 1f,
        animationSpec =
          spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
          ),
        label = "scale"
      )

    Box(
      modifier =
        Modifier.size(100.dp)
          .graphicsLayer {
            rotationY = rotation
            scaleX = scale
            scaleY = scale
            cameraDistance = 12f * density
          }
          .clip(CircleShape)
          .clickable(
            interactionSource = interactionSource,
            indication = null,
            onClick = { isEasterEggActive = !isEasterEggActive }
          ),
      contentAlignment = Alignment.Center
    ) {
      if (rotation <= 90f) {
        coil3.compose.AsyncImage(
          model = R.mipmap.ic_launcher,
          contentDescription = "Ryno Music",
          modifier = Modifier.fillMaxSize(),
          contentScale = ContentScale.Crop
        )
      } else {
        Image(
          painter = painterResource(R.drawable.alok_avatar),
          contentDescription = "Alok",
          modifier =
            Modifier.fillMaxSize().graphicsLayer { rotationY = 180f }, // Un-flip the backside image
          contentScale = ContentScale.Crop
        )
      }
    }

    Spacer(Modifier.height(4.dp))

    Text(
      text = if (rotation <= 90f) "Ryno Music" else "Developed by Alok",
      style = MaterialTheme.typography.titleLarge,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface,
    )
    Row(
      horizontalArrangement = Arrangement.spacedBy(6.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f),
      ) {
        Text(
          text = BuildConfig.VERSION_NAME,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.primary,
          fontWeight = FontWeight.Medium,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
        )
      }
      if (BuildConfig.DEBUG) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = MaterialTheme.colorScheme.error.copy(alpha = 0.10f),
        ) {
          Text(
            text = "DEBUG",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.error,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
          )
        }
      } else {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.10f),
        ) {
          Text(
            text = BuildConfig.ARCHITECTURE.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
          )
        }
      }
    }
  }
}
