package com.example.aodes.data.sealed

import com.example.aodes.ui.main.components.BottomBarItem

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object News : Screen("news")
    data object Category : Screen("category")
    data object Menu : Screen("menu")

    data object 
}
