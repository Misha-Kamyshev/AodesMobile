package com.example.aodes.ui.common.components.composable

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.aodes.data.model.news.DataNews

@Composable
fun NewsSection(items: List<DataNews>) {
    LazyRow {
        items(items) { item ->
            NewsCard(item)
        }
    }
}
