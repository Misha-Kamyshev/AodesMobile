package com.example.aodes.ui.home.discount

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.aodes.R
import com.example.aodes.data.model.news.DataNews
import com.example.aodes.ui.common.components.DotsIndicator
import kotlinx.coroutines.launch

@Composable
fun DiscountSection(items: List<DataNews>, onClickDiscount: (Int) -> Unit) {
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
                DiscountCard(
                    item = items[page],
                    onClick = onClickDiscount,
                    modifier = Modifier.fillMaxWidth()
                        .heightIn(min = maxCardHeight)
                        .onSizeChanged { size ->
                            val heightDp = with(density) { size.height.toDp() }
                            if (heightDp > maxCardHeight)
                                maxCardHeight = heightDp
                        }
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

@Composable
private fun DiscountCard(
    item: DataNews,
    onClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(25.dp)

    Box(
        modifier = modifier
            .padding(vertical = 10.dp)
            .clip(cardShape)
            .background(MaterialTheme.colorScheme.primary)
    ) {
        DiscountPatternBackground(
            modifier = Modifier.matchParentSize(),
            cornerRadiusDp = 25.dp
        )

        Column(
            modifier = Modifier.fillMaxWidth().padding(bottom = 100.dp)
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(item.previewImage)
                    .crossfade(false)
                    .build(),
                contentDescription = stringResource(R.string.image_discount),
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(3f / 2f)
                    .clip(
                        RoundedCornerShape(25.dp)
                    ),
                contentScale = ContentScale.Crop
            )

            Text(
                text = item.title,
                modifier = Modifier.padding(horizontal = 32.dp, vertical = 24.dp),
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                style = TextStyle(lineHeight = 28.sp)
            )

            Text(
                text = item.previewText,
                modifier = Modifier
                    .padding(horizontal = 32.dp)
                    .padding(top = 10.dp),
                color = Color.White,
                fontSize = 16.sp,
                maxLines = 5,
                overflow = TextOverflow.Ellipsis,
                style = TextStyle(lineHeight = 18.sp)
            )
        }
        Button(
            onClick = { onClick(item.id) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
                .padding(top = 16.dp, bottom = 16.dp)
                .align(Alignment.BottomCenter),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Black
            )
        ) {
            Text(
                text = stringResource(R.string.discount_text_button),
                fontSize = 16.sp,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun DiscountPatternBackground(
    modifier: Modifier = Modifier,
    cornerRadiusDp: androidx.compose.ui.unit.Dp = 25.dp
) {
    Canvas(modifier = modifier) {
        val lineColor = Color.Black.copy(alpha = 0.1f)
        val strokeWidth = 1.dp.toPx()

        val width = size.width
        val height = size.height
        val step = 12.dp.toPx()

        val radius = cornerRadiusDp.toPx()

        val clipPath = Path().apply {
            addRoundRect(
                androidx.compose.ui.geometry.RoundRect(
                    left = 0f,
                    top = 0f,
                    right = width,
                    bottom = height,
                    radiusX = radius,
                    radiusY = radius
                )
            )
        }

        clipPath(clipPath) {
            var startY = step / 2f
            while (startY < height) {
                drawLine(
                    color = lineColor,
                    start = Offset(0f, startY),
                    end = Offset(startY.coerceAtMost(width), height),
                    strokeWidth = strokeWidth
                )
                startY += step
            }

            var startX = step / 2f
            while (startX < width) {
                drawLine(
                    color = lineColor,
                    start = Offset(startX, 0f),
                    end = Offset(width, startX.coerceAtMost(height)),
                    strokeWidth = strokeWidth
                )
                startX += step
            }
        }
    }
}
