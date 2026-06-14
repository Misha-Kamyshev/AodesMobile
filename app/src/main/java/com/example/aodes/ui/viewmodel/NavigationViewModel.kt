package com.example.aodes.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import com.example.aodes.ui.main.components.BottomBarItem

class NavigationViewModel : ViewModel() {
    val mainStack = mutableListOf<String>()
    val detailStack = mutableListOf<Fragment>()

    var selectedBottomItem by mutableStateOf<BottomBarItem?>(BottomBarItem.HOME)
        private set

    fun selectBottomItem(item: BottomBarItem?) {
        selectedBottomItem = item
    }
}
