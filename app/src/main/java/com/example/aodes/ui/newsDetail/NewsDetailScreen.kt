package com.example.aodes.ui.newsDetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.data.model.news.DataDetailNews
import com.example.aodes.ui.common.components.ContactsSection

@Composable
fun NewsDetailScreen(data: DataDetailNews, onclickPrivacy: () -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)

    ) {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 15.dp)
                .padding(bottom = 30.dp)
        ) {
            Text(
                modifier = Modifier.padding(top = 30.dp, bottom = 20.dp),
                text = data.title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            data.dataDetailText.forEach { block ->
                NewsBlock(block)
            }

            NewsFooterBlock(data.publishedAtRu)
        }
        ContactsSection(onClickPrivacy = onclickPrivacy)
    }
}
