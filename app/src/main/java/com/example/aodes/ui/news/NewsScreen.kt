package com.example.aodes.ui.news

import com.example.aodes.ui.common.components.HeaderBlock
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import com.example.aodes.R
import com.example.aodes.data.model.news.DataNews
import com.example.aodes.ui.common.components.ContactsSection
import com.example.aodes.ui.common.components.NewsCard

@Composable
fun NewsScreen(items: List<DataNews>, onClickNews: (Int) -> Unit, onClickPrivacy: () -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            HeaderBlock(
                title = AnnotatedString(stringResource(R.string.news_title_header)),
                painter = painterResource(R.drawable.bg_banner_news),
                colorText = MaterialTheme.colorScheme.primary
            )
        }
        items(items) { item ->
            NewsCard(item = item, onClickNews = onClickNews)
        }
        item {
            ContactsSection(onClickPrivacy = onClickPrivacy)
        }
    }
}
