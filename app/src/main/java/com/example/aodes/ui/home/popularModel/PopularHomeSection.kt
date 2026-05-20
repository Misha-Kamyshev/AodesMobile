package com.example.aodes.ui.home.popularModel

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.ui.common.components.CatalogCard
import com.example.aodes.ui.common.components.DotsIndicator
import com.example.aodes.utils.buildAnnotatedText
import kotlinx.coroutines.launch

@Composable
fun PopularSection(items: List<DataCatalog>, onClickCatalog: () -> Unit, onClickProduct: (Int) -> Unit) {
    val pagerState = rememberPagerState(pageCount = { items.size })
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    var maxCardHeight by remember { mutableStateOf(0.dp) }
    val fullText = stringResource(R.string.popular_model)
    val coloredText = stringResource(R.string.popular_home_colored_text)

    Column(modifier = Modifier.padding(vertical = 30.dp)) {
        Text(
            text = buildAnnotatedText(
                fullText = fullText,
                spans = listOf(
                    DataSpanConfig(
                        start = 0,
                        end = coloredText.length,
                        color = MaterialTheme.colorScheme.primary
                    )
                )
            ),
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(bottom = 15.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        HorizontalPager(
            state = pagerState,
            pageSize = PageSize.Fill,
            contentPadding = PaddingValues(horizontal = 16.dp),
            pageSpacing = 7.dp,
            modifier = Modifier.fillMaxWidth(),
            beyondViewportPageCount = 1
        ) { page ->
            CatalogCard(
                item = items[page],
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = maxCardHeight)
                    .onSizeChanged { size ->
                        val heightDp = with(density) { size.height.toDp() }
                        if (heightDp > maxCardHeight)
                            maxCardHeight = heightDp
                    },
                isCatalog = false,
                onClickProduct = onClickProduct
            )
        }
        DotsIndicator(
            count = items.size,
            selectedIndex = pagerState.currentPage,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 15.dp),
            onDotClick = { index ->
                scope.launch {
                    pagerState.animateScrollToPage(index)
                }
            }
        )
        Button(
            onClick = onClickCatalog,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.onBackground
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
        ) {
            Text(
                text = stringResource(R.string.popular_home_button_catalog),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}
