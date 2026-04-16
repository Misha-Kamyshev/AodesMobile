package com.example.aodes.data.model

import androidx.annotation.ColorRes
import androidx.compose.ui.graphics.Color

data class DataSpanConfig(
    val start: Int,
    val end: Int,
    @field:ColorRes val colorRes: Int
)

data class DataSpanConfigCompose(
    val start: Int,
    val end: Int,
    val color: Color
)