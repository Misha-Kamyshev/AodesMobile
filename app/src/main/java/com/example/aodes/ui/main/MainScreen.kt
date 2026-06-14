package com.example.aodes.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.aodes.ui.main.components.BottomBarItem
import com.example.aodes.ui.main.components.TopBar
import com.example.aodes.R
import com.example.aodes.ui.common.navigator.AppNavHost
import com.example.aodes.ui.main.components.BottomBar

@Composable
fun MainScreen(
    navController: NavHostController
) {
    var currentItem by remember { mutableStateOf(BottomBarItem.HOME) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        TopBar(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(colorResource(R.color.background_toolbars))
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            AppNavHost(navController)
        }

        BottomBar(
            currentItem = currentItem,
            onItemSelected = { currentItem = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
                .background(colorResource(R.color.background_toolbars))
        )
    }
}
