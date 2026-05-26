package com.example.aodes.ui.newsDetail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.aodes.R
import com.example.aodes.data.model.news.BlockTypesNews
import com.example.aodes.data.model.news.DataDetailText
import com.example.aodes.ui.theme.LightGrayText
import com.example.aodes.utils.openUri

@Composable
fun NewsBlock(block: DataDetailText) {
    val context = LocalContext.current
    when (block.type) {
        BlockTypesNews.TEXT -> {
            block.items.forEach { text ->
                NewsText(
                    text = text,
                    fontSize = 14.sp,
                    lineHeight = 16.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
        }

        BlockTypesNews.SUBTITLE -> {
            NewsText(
                text = block.text,
                fontSize = 16.sp,
                lineHeight = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 10.dp, bottom = 10.dp)
            )
        }

        BlockTypesNews.PS -> {
            block.items.forEach { text ->
                Text(
                    text = text,
                    fontSize = 16.sp,
                    lineHeight = 18.sp,
                    color = LightGrayText
                )
            }
        }

        BlockTypesNews.IMAGE -> {
            SubcomposeAsyncImage(
                model = ImageRequest.Builder(context)
                    .data(block.url)
                    .crossfade(false)
                    .build(),
                contentDescription = stringResource(R.string.image_product),

                loading = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .background(MaterialTheme.colorScheme.outline)
                    ) {
                        Text(
                            text = "Загрузка...",
                            fontSize = 18.sp,
                            color = Color.Black,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                },

                error = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .background(MaterialTheme.colorScheme.outline)
                    ) {
                        Text(
                            text = "Ошибка загрузки",
                            fontSize = 18.sp,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                },

                modifier = Modifier
                    .padding(vertical = 10.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )
        }

        BlockTypesNews.VIDEO -> {
            Box {
                SubcomposeAsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(block.previewPhoto)
                        .crossfade(false)
                        .build(),
                    contentDescription = stringResource(R.string.image_product),

                    loading = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .background(MaterialTheme.colorScheme.outline)
                        ) {
                            Text(
                                text = "Загрузка...",
                                fontSize = 18.sp,
                                color = Color.Black,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    },

                    error = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .background(MaterialTheme.colorScheme.outline)
                        ) {
                            Text(
                                text = "Ошибка загрузки",
                                fontSize = 18.sp,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    },

                    modifier = Modifier
                        .padding(vertical = 10.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { openUri(context, block.url) },
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(
                            color = Color.Black.copy(alpha = 0.5f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_play),
                        contentDescription = stringResource(R.string.ic_play),
                        tint = Color.Unspecified,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }

        BlockTypesNews.BULLETS -> {
            block.items.forEach { text ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Text(
                        text = "—  ",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.primary
                    )

                    NewsText(
                        modifier = Modifier.padding(top = 3.dp),
                        text = text,
                        fontSize = 14.sp,
                        lineHeight = 16.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }
        }
    }
}

@Composable
private fun NewsText(
    text: String,
    fontSize: TextUnit,
    lineHeight: TextUnit,
    fontWeight: FontWeight,
    modifier: Modifier = Modifier
) {
    Text(
        modifier = modifier.fillMaxWidth(),
        text = text,
        fontSize = fontSize,
        lineHeight = lineHeight,
        fontWeight = fontWeight,
        color = MaterialTheme.colorScheme.onBackground
    )
}
