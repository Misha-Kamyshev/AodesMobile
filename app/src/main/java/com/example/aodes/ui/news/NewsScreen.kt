package com.example.aodes.ui.news

import com.example.aodes.ui.common.components.HeaderBlock
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.example.aodes.R
import com.example.aodes.data.model.news.DataNews
import com.example.aodes.ui.common.components.NewsCard

@Composable
fun NewsScreen(items: List<DataNews>) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            HeaderBlock(
                AnnotatedString("Новости".uppercase()),
                painterResource(R.drawable.bg_banner_news),
                Modifier.padding(bottom = 15.dp)
            )
        }
        items(items) { item ->
            NewsCard(item)
        }
    }
}
