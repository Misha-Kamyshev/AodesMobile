package com.example.aodes.ui.product

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.ui.common.components.DotsIndicator
import com.example.aodes.ui.common.components.ProductCardSection
import com.example.aodes.ui.theme.DarkBlue
import com.example.aodes.utils.buildAnnotatedText
import kotlinx.coroutines.launch

@Composable
fun BlockPhotos(photos: List<String>) {
    val pagerState = rememberPagerState(pageCount = { photos.size })
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(vertical = 30.dp)) {
        Text(
            text = stringResource(R.string.title_block_photos),
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        HorizontalPager(
            state = pagerState,
            pageSize = PageSize.Fill,
            contentPadding = PaddingValues(horizontal = 16.dp),
            pageSpacing = 7.dp,
            modifier = Modifier.fillMaxWidth(),
        ) { page ->
            Photo(photos[page])

        }
        DotsIndicator(
            count = photos.size,
            selectedIndex = pagerState.currentPage,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 10.dp, bottom = 12.dp),
            onDotClick = { index ->
                scope.launch {
                    pagerState.animateScrollToPage(index)
                }
            }
        )
    }
}

@Composable
private fun Photo(linkPhoto: String) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(linkPhoto)
            .crossfade(false)
            .build(),
        contentDescription = stringResource(R.string.title_block_photos),
        modifier = Modifier.clip(RoundedCornerShape(20.dp))
    )
}

@Composable
fun BlockMainKey() {
    Text(
        modifier = Modifier.padding(bottom = 20.dp, top = 30.dp),
        text = stringResource(R.string.title_main_key),
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
    )
    CardMainKey(
        R.drawable.bg_detail_product_comfort,
        R.string.name_block_comfort,
        R.string.title_block_comfort,
        R.string.description_block_comfort
    )
    CardMainKey(
        R.drawable.bg_detail_product_confidence,
        R.string.name_block_confidence,
        R.string.title_block_confidence,
        R.string.description_block_confidence
    )
    CardMainKey(
        R.drawable.bg_detail_product_reliability,
        R.string.name_block_reliability,
        R.string.title_block_reliability,
        R.string.description_block_reliability
    )
}

@Composable
private fun CardMainKey(image: Int, nameBlock: Int, title: Int, description: Int) {
    Box(
        modifier = Modifier
            .padding(bottom = 10.dp)
            .fillMaxWidth()
            .heightIn(min = 400.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = stringResource(R.string.image_background),
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0f to Color(0x330E131D),
                            0.8f to DarkBlue,
                            1f to DarkBlue
                        )
                    )
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 20.dp, start = 20.dp)
                .clip(RoundedCornerShape(50))
                .background(MaterialTheme.colorScheme.primary)
        ) {
            Text(
                modifier = Modifier.padding(horizontal = 15.dp, vertical = 10.dp),
                text = stringResource(nameBlock),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(title),
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                lineHeight = 25.sp,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                text = stringResource(description),
                fontSize = 14.sp,
                lineHeight = 16.sp,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
fun BlockOtherProduct(dataOtherProduct: List<DataCatalog>, onClickProduct: (Int) -> Unit) {
    val titleBlock = stringResource(R.string.title_block_other_model)
    val coloredTitleBlock = stringResource(R.string.colored_title_block_other_model)

    Text(
        modifier = Modifier.padding(top = 30.dp, bottom = 20.dp),
        text = buildAnnotatedText(
            fullText = titleBlock,
            spans = listOf(
                DataSpanConfig(
                    start = 0,
                    end = coloredTitleBlock.length,
                    color = MaterialTheme.colorScheme.primary
                )
            )
        ),
        fontSize = 24.sp,
        lineHeight = 27.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
    )

    ProductCardSection(
        items = dataOtherProduct,
        flagButton = false,
        onClickProduct = onClickProduct
    )

    Spacer(modifier = Modifier.padding(bottom = 20.dp))
}
