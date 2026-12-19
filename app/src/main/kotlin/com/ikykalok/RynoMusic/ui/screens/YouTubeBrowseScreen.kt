package com.ikykalok.RynoMusic.ui.screens


import echo.music.iad1tya.ui.screens.*
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.music.innertube.models.AlbumItem
import com.music.innertube.models.ArtistItem
import com.music.innertube.models.PlaylistItem
import com.music.innertube.models.SongItem
import com.ikykalok.RynoMusic.LocalPlayerAwareWindowInsets
import com.ikykalok.RynoMusic.LocalPlayerConnection
import com.ikykalok.RynoMusic.R
import echo.music.iad1tya.constants.GridItemSize
import echo.music.iad1tya.constants.GridItemsSizeKey
import echo.music.iad1tya.constants.GridThumbnailHeight
import echo.music.iad1tya.models.toMediaMetadata
import echo.music.iad1tya.playback.queues.YouTubeQueue
import com.ikykalok.RynoMusic.ui.component.IconButton
import com.ikykalok.RynoMusic.ui.component.LocalMenuState
import com.ikykalok.RynoMusic.ui.component.NavigationTitle
import com.ikykalok.RynoMusic.ui.component.YouTubeGridItem
import com.ikykalok.RynoMusic.ui.component.shimmer.GridItemPlaceHolder
import com.ikykalok.RynoMusic.ui.component.shimmer.ShimmerHost
import com.ikykalok.RynoMusic.ui.menu.YouTubeAlbumMenu
import com.ikykalok.RynoMusic.ui.menu.YouTubeArtistMenu
import com.ikykalok.RynoMusic.ui.menu.YouTubePlaylistMenu
import com.ikykalok.RynoMusic.ui.menu.YouTubeSongMenu
import com.ikykalok.RynoMusic.ui.utils.backToMain
import com.ikykalok.RynoMusic.utils.rememberEnumPreference
import com.ikykalok.RynoMusic.viewmodels.YouTubeBrowseViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun YouTubeBrowseScreen(
  navController: NavController,
  viewModel: YouTubeBrowseViewModel = hiltViewModel(),
) {
  val menuState = LocalMenuState.current
  val haptic = LocalHapticFeedback.current
  val playerConnection = LocalPlayerConnection.current ?: return
  val isPlaying by playerConnection.isEffectivelyPlaying.collectAsState()
  val mediaMetadata by playerConnection.mediaMetadata.collectAsState()

  val browseResult by viewModel.result.collectAsState()

  val coroutineScope = rememberCoroutineScope()
  val gridItemSize by rememberEnumPreference(GridItemsSizeKey, GridItemSize.BIG)

  // Sections (e.g. "Gym", "Cardio" on a mood page) with each item shown once, in its first one.
  val sections =
    remember(browseResult) {
      val seen = HashSet<String>()
      browseResult
        ?.items
        .orEmpty()
        .map { section -> section.title to section.items.filter { seen.add(it.id) } }
        .filter { (_, items) -> items.isNotEmpty() }
    }

  LazyVerticalGrid(
    columns =
      GridCells.Adaptive(
        minSize = GridThumbnailHeight + if (gridItemSize == GridItemSize.BIG) 24.dp else (-24).dp,
      ),
    contentPadding = LocalPlayerAwareWindowInsets.current.asPaddingValues(),
  ) {
    if (browseResult == null) {
      items(8) { ShimmerHost { GridItemPlaceHolder(fillMaxWidth = true) } }
    }

    sections.forEachIndexed { index, (title, sectionItems) ->
    if (title != null && sections.size > 1) {
      item(key = "section_$index", span = { GridItemSpan(maxLineSpan) }) {
        NavigationTitle(title = title)
      }
    }
    items(items = sectionItems, key = { it.id }) { item ->
      YouTubeGridItem(
        item = item,
        isActive =
          when (item) {
            is SongItem -> mediaMetadata?.id == item.id
            is AlbumItem -> mediaMetadata?.album?.id == item.id
            else -> false
          },
        isPlaying = isPlaying,
        fillMaxWidth = true,
        coroutineScope = coroutineScope,
        modifier =
          Modifier.combinedClickable(
              onClick = {
                when (item) {
                  is SongItem -> {
                    if (item.id == mediaMetadata?.id) {
                      playerConnection.togglePlayPause()
                    } else {
                      playerConnection.playQueue(YouTubeQueue.radio(item.toMediaMetadata()))
                    }
                  }
                  is AlbumItem -> navController.navigate("album/${item.id}")
                  is ArtistItem -> navController.navigate("artist/${item.id}")
                  is PlaylistItem -> navController.navigate("online_playlist/${item.id}")
                }
              },
              onLongClick = {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                menuState.show {
                  when (item) {
                    is SongItem ->
                      YouTubeSongMenu(
                        song = item,
                        navController = navController,
                        onDismiss = menuState::dismiss,
                      )
                    is AlbumItem ->
                      YouTubeAlbumMenu(
                        albumItem = item,
                        navController = navController,
                        onDismiss = menuState::dismiss,
                      )
                    is ArtistItem ->
                      YouTubeArtistMenu(
                        artist = item,
                        onDismiss = menuState::dismiss,
                      )
                    is PlaylistItem ->
                      YouTubePlaylistMenu(
                        playlist = item,
                        coroutineScope = coroutineScope,
                        onDismiss = menuState::dismiss,
                      )
                  }
                }
              },
            )
            .animateItem(),
      )
    }
    }
  }

  TopAppBar(
    title = { Text(browseResult?.title.orEmpty()) },
    navigationIcon = {
      IconButton(onClick = navController::navigateUp, onLongClick = navController::backToMain) {
        Icon(painterResource(R.drawable.arrow_back), contentDescription = null)
      }
    },
  )
}
