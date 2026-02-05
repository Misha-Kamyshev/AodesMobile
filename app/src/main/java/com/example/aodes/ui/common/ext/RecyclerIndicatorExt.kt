package com.example.aodes.ui.common.ext

import android.view.View
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import com.example.aodes.R
import com.google.android.material.tabs.TabLayout

fun TabLayout.setupDots(count: Int) {
    removeAllTabs()
    repeat(count) {
        val tab = newTab().apply {
            customView = View(context).apply {
                layoutParams = LinearLayout.LayoutParams(15.dp, 15.dp).apply {
                    marginStart = 1.dp
                    marginEnd = 1.dp
                }
                background =
                    ContextCompat.getDrawable(context, R.drawable.indicator_dot_selector)
            }
        }
        addTab(tab)
    }
    getTabAt(0)?.select()
}
