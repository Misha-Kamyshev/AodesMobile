package com.example.aodes.ui.common.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.aodes.R
import com.example.aodes.data.model.catalog.DataCatalog

@Composable
fun CatalogCard(
    item: DataCatalog,
    modifier: Modifier = Modifier,
    isCatalog: Boolean = true,
    onClickProduct: (Int) -> Unit
) {
    var selectedColorIndex by remember { mutableIntStateOf(0) }
    val currentImage = item.productLinkPreviewImage
        ?: item.linkPreviewImages.getOrNull(selectedColorIndex)
        ?: ""

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(if (isCatalog) 334.dp else 500.dp)
            .clickable { onClickProduct(item.productId) },
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 8.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(28.dp))

                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(currentImage)
                        .crossfade(false)
                        .build(),
                    contentDescription = stringResource(R.string.image_product),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                        .padding(bottom = 15.dp)
                        .height(if (isCatalog) 140.dp else 308.dp),
                    contentScale = ContentScale.Fit
                )

                if (item.colors != emptyList<String>()) {
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        maxLines = 2
                    ) {
                        item.colors.forEachIndexed { index, color ->
                            Box(
                                modifier = Modifier
                                    .padding(2.dp)
                                    .then(
                                        if (index == selectedColorIndex) {
                                            Modifier.border(
                                                1.dp,
                                                MaterialTheme.colorScheme.outline,
                                                CircleShape
                                            )
                                        } else {
                                            Modifier
                                        }
                                    )
                                    .padding(2.dp)
                                    .clickable { selectedColorIndex = index }
                            ) {
                                Box(
                                    Modifier
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(Color(color.toColorInt()))
                                        .border(
                                            1.dp,
                                            MaterialTheme.colorScheme.outline,
                                            CircleShape
                                        )
                                )
                            }
                        }
                    }
                }

                Box(
                    modifier = if (item.productPrice != null) {
                        Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    } else {
                        Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(bottom = 35.dp)
                    },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.productName,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp),
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = if (isCatalog) 16.sp else 18.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }

                if (item.productPrice != null) {
                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "${item.productPrice} ₽",
                        color = Color.Red,
                        fontSize = if (isCatalog) 16.sp else 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    if (item.oldProductPrice != null) {
                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = "${item.oldProductPrice} ₽",
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Spacer(modifier = Modifier.height(35.dp))
                }
            }

            Card(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 8.dp),
                shape = RoundedCornerShape(17.dp),
                border = BorderStroke(1.dp, Color.Red),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text(
                    text = item.categoryName,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = if (isCatalog) 12.sp else 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            item.discountDateRu?.let { date ->
                Card(
                    modifier = Modifier.align(Alignment.BottomStart),
                    shape = RoundedCornerShape(
                        topStart = 0.dp,
                        topEnd = 17.dp,
                        bottomStart = 0.dp,
                        bottomEnd = 17.dp
                    ),
                    colors = CardDefaults.cardColors(containerColor = Color.Yellow)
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
