package com.example.aodes.ui.common.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.example.aodes.data.model.news.DataNews
import kotlinx.coroutines.launch

@Composable
fun NewsSection(items: List<DataNews>, onClickNews: (Int) -> Unit) {
    val pagerState = rememberPagerState(pageCount = { items.size })
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    var maxCardHeight by remember { mutableStateOf(0.dp) }

    Box(modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)) {
        Column(modifier = Modifier.padding(vertical = 30.dp)) {
            HorizontalPager(
                state = pagerState,
                pageSize = PageSize.Fill,
                contentPadding = PaddingValues(horizontal = 16.dp),
                pageSpacing = 7.dp,
                modifier = Modifier.fillMaxWidth(),
                beyondViewportPageCount = 1
            ) { page ->
                NewsCard(
                    item = items[page],
                    modifier = Modifier
                        .heightIn(min = maxCardHeight)
                        .onSizeChanged { size ->
                            val heightDp = with(density) { size.height.toDp() }
                            if (heightDp > maxCardHeight)
                                maxCardHeight = heightDp
                        },
                    onClickNews = onClickNews
                )
            }
            DotsIndicator(
                count = items.size,
                selectedIndex = pagerState.currentPage,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 8.dp, bottom = 12.dp),
                onDotClick = { index ->
                    scope.launch {
                        pagerState.animateScrollToPage(index)
                    }
                }
            )
        }
    }
}
