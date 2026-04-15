package com.example.aodes.ui.catalog

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.ui.theme.BlackLight
import com.example.aodes.ui.theme.DisableIndicatorLight
import com.example.aodes.ui.theme.Red
import com.example.aodes.ui.theme.WhiteLight
import com.example.aodes.ui.theme.Yellow
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import coil.request.ImageRequest

@Composable
fun CatalogScreen(title: String, data: List<DataCatalog>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            HeaderBlock(title)
        }
        itemsIndexed(data) { index, product ->
            val modifier = when (index % 2) {
                0 -> Modifier.padding(start = 5.dp, end = 2.5.dp, top = 5.dp)
                else -> Modifier.padding(start = 2.5.dp, end = 5.dp, top = 5.dp)
            }
            ItemBlock(product, modifier)
        }
    }
}

@Composable
private fun HeaderBlock(title: String) {
    Box {
        Image(
            painter = painterResource(R.drawable.bg_banner_catalog),
            contentDescription = stringResource(R.string.image_background),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
        )
        Text(
            modifier = Modifier
                .padding(10.dp, 50.dp)
                .align(Alignment.BottomStart),
            text = title,
            color = Red,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp
        )
    }
}

@Composable
private fun ItemBlock(item: DataCatalog, modifier: Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(342.dp),
        border = BorderStroke(1.dp, DisableIndicatorLight),
        colors = CardDefaults.cardColors(containerColor = WhiteLight),
        shape = RoundedCornerShape(12.dp)
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            val (
                typeProduct,
                imageProduct,
                titleProduct,
                priceProduct,
                oldPriceProduct,
                endPromotionProduct
            ) = createRefs()

            Card(
                modifier = Modifier.constrainAs(typeProduct) {
                    start.linkTo(parent.start, margin = 8.dp)
                    top.linkTo(parent.top)
                },
                shape = RoundedCornerShape(17.dp),
                border = BorderStroke(1.dp, Red),
                colors = CardDefaults.cardColors(
                    containerColor = WhiteLight,
                    contentColor = BlackLight
                )
            ) {
                Text(
                    text = item.categoryName,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    color = BlackLight,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(ApiConstants.BASE_URL + item.productImage)
                    .crossfade(false)
                    .build(),
                contentDescription = stringResource(R.string.image_product),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .constrainAs(imageProduct) {
                        top.linkTo(parent.top, margin = 28.dp)
                        start.linkTo(parent.start, margin = 8.dp)
                        end.linkTo(parent.end, margin = 8.dp)
                        width = Dimension.fillToConstraints
                    },
                contentScale = ContentScale.Fit
            )

            Text(
                text = item.productName,
                modifier = Modifier
                    .constrainAs(titleProduct) {
                        top.linkTo(imageProduct.bottom, margin = 20.dp)
                        start.linkTo(parent.start, margin = 8.dp)
                        end.linkTo(parent.end, margin = 8.dp)
                        bottom.linkTo(
                            if (item.productPrice != null) priceProduct.top else parent.bottom,
                            margin = if (item.productPrice != null) 6.dp else 35.dp
                        )
                    }
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                color = BlackLight,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            if (item.productPrice != null) {
                Text(
                    text = "${item.productPrice} ₽",
                    modifier = Modifier.constrainAs(priceProduct) {
                        start.linkTo(parent.start, margin = 8.dp)
                        end.linkTo(parent.end, margin = 8.dp)
                        bottom.linkTo(
                            if (item.oldProductPrice != null) oldPriceProduct.top else parent.bottom,
                            margin = if (item.oldProductPrice != null) 2.dp else 35.dp
                        )
                    },
                    color = Red,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            if (item.oldProductPrice != null) {
                Text(
                    text = "${item.oldProductPrice} ₽",
                    modifier = Modifier.constrainAs(oldPriceProduct) {
                        start.linkTo(parent.start, margin = 8.dp)
                        end.linkTo(parent.end, margin = 8.dp)
                        bottom.linkTo(parent.bottom, margin = 35.dp)
                    },
                    color = BlackLight
                )
            }

            item.discountDateRu?.let { date ->
                Card(
                    modifier = Modifier.constrainAs(endPromotionProduct) {
                        start.linkTo(parent.start)
                        bottom.linkTo(parent.bottom)
                    },
                    shape = RoundedCornerShape(
                        topStart = 0.dp,
                        topEnd = 17.dp,
                        bottomStart = 0.dp,
                        bottomEnd = 17.dp
                    ),
                    colors = CardDefaults.cardColors(containerColor = Yellow)
                ) {
                    Text(
                        text = date,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 3.dp),
                        color = Color.Black,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
