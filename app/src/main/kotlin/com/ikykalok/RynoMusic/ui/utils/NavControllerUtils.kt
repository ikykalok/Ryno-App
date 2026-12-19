package com.ikykalok.RynoMusic.ui.utils


import echo.music.iad1tya.ui.utils.*
import androidx.navigation.NavController
import com.ikykalok.RynoMusic.ui.screens.Screens

fun NavController.backToMain() {
  val mainRoutes = Screens.MainScreens.map { it.route }

  while (
    previousBackStackEntry != null && currentBackStackEntry?.destination?.route !in mainRoutes
  ) {
    popBackStack()
  }
}
