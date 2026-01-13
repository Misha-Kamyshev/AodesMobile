package com.example.aodes.ui.main.components

import android.content.Context
import android.util.AttributeSet
import android.widget.LinearLayout
import com.example.aodes.R


class TopBarView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : LinearLayout(context, attrs) {
    init {
        inflate(context, R.layout.view_top_bar, this)
    }
}