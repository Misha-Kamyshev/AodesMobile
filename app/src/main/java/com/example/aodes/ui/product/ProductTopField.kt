package com.example.aodes.ui.product

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.aodes.R
import com.example.aodes.ui.theme.Red
import com.example.aodes.ui.theme.Transparent
import androidx.core.graphics.toColorInt

@Composable
fun MainPhotosProduct(
    currentPhoto: String,
    previewImages: List<String>,
    onClickOtherImage: (String) -> Unit
) {
    val stateScroll = rememberScrollState()
    val carouselImages = previewImages.filter { it.isNotBlank() }.distinct()

    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(currentPhoto)
            .crossfade(false)
            .build(),
        contentDescription = stringResource(R.string.image_product),
        contentScale = ContentScale.Fit,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .height(250.dp),
    )
    if (carouselImages.isNotEmpty()) {
        Row(
            Modifier
                .horizontalScroll(stateScroll)
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp)
                .height(80.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
        ) {
            CarouselPhotos(
                carouselImages,
                onClickOtherImage,
                currentPhoto
            )
        }
    }
}

@Composable
private fun CarouselPhotos(
    previewImages: List<String>,
    onClickOtherImage: (String) -> Unit,
    currentPhoto: String
) {
    previewImages.forEach { photo ->
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(photo)
                .crossfade(false)
                .build(),
            contentDescription = stringResource(R.string.image_product),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(80.dp)
                .aspectRatio(4f / 3f)
                .clip(RoundedCornerShape(10.dp))
                .border(
                    if (currentPhoto == photo) BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                    else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    RoundedCornerShape(10.dp)
                )
                .clickable { onClickOtherImage(photo) }
        )
    }
}

@Composable
fun CardMainInfoProduct(
    fullName: String,
    price: Int,
    colors: List<String>,
    selectedIndex: Int,
    onClickColor: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .padding(top = 10.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            Modifier.padding(
                bottom = 30.dp,
                top = 30.dp,
                start = 15.dp,
                end = 15.dp
            )
        ) {
            Text(
                text = fullName,
                fontSize = 25.sp,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    modifier = Modifier.align(Alignment.CenterVertically),
                    text = stringResource(R.string.product_price_label),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    modifier = Modifier.align(Alignment.CenterVertically),
                    text = "$price ₽",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 16.sp
                )
            }
            if (colors != emptyList<String>()) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(top = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        modifier = Modifier.align(Alignment.CenterVertically),
                        text = stringResource(R.string.product_color_label),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.align(Alignment.CenterVertically),
                    ) {

                        colors.forEachIndexed { index, color ->
                            Box(
                                modifier = Modifier
                                    .padding(6.dp)
                                    .then(
                                        if (index == selectedIndex) {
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
                                    .clickable { onClickColor(index) }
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
            }
            Button(
                onClick = {},
                modifier = Modifier
                    .padding(top = 20.dp)
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Red
                )
            ) { Text(stringResource(R.string.product_button_find_dealer)) }
            Row(
                Modifier
                    .padding(top = 10.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Button(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Transparent,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) { Text(text = stringResource(R.string.product_button_compare)) }
                Button(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Transparent,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Icon(
                        modifier = Modifier
                            .padding(end = 5.dp)
                            .size(18.dp),
                        painter = painterResource(R.drawable.ic_heart),
                        contentDescription = null
                    )
                    Text(stringResource(R.string.product_button_favorite))
                }
            }
        }
    }
}
