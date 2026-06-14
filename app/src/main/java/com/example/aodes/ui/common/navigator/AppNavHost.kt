package com.example.aodes.ui.common.navigator

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.aodes.ui.home.HomeScreen
import com.example.aodes.ui.viewmodel.HomeViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            val viewModel: HomeViewModel = viewModel() // или viewModels()
            HomeScreen(
                viewModel = viewModel,
                onOpenCategory = {},
                onOpenDealer = {},
                onOpenCatalog = { _, _ -> },
                onOpenDetailNews = {},
                onOpenProduct = {},
                onOpenPrivacy = {}
            )
        }
    }
}