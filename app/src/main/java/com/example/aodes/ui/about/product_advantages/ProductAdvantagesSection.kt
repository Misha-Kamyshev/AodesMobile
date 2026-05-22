package com.example.aodes.ui.about.product_advantages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.ui.theme.DarkBlue

private data class DataProductAdvantages(
    val backgroundImage: Painter,
    val icon: Painter,
    val title: String,
    val description: String,
    val onClick: () -> Unit
)


@Composable
fun ProductAdvantagesSection(
    paddingHorizontal: Dp = 16.dp,
    onClickDealer: () -> Unit,
    onClickWarranty: () -> Unit,
    onClickBecomeDealer: () -> Unit
) {
    val data: List<DataProductAdvantages> = listOf(
        DataProductAdvantages(
            painterResource(R.drawable.bg_about_product_advantages_buy),
            painterResource(R.drawable.ic_shopping_cart),
            stringResource(R.string.about_product_advantages_title_buy),
            stringResource(R.string.about_product_advantages_description_buy),
            onClickDealer
        ),
        DataProductAdvantages(
            painterResource(R.drawable.bg_about_product_advantages_service),
            painterResource(R.drawable.ic_setting),
            stringResource(R.string.about_product_advantages_title_service),
            stringResource(R.string.about_product_advantages_description_service),
            onClickWarranty
        ),
        DataProductAdvantages(
            painterResource(R.drawable.bg_about_product_advantages_dealer),
            painterResource(R.drawable.ic_users),
            stringResource(R.string.about_product_advantages_title_dealer),
            stringResource(R.string.about_product_advantages_description_dealer),
            onClickBecomeDealer
        )
    )

    Column(modifier = Modifier.padding(vertical = 35.dp)) {
        data.forEach { item ->
            CardAdvantagesSection(paddingHorizontal, item)
        }
    }
}

@Composable
private fun CardAdvantagesSection(
    paddingHorizontal: Dp,
    item: DataProductAdvantages
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = paddingHorizontal)
            .padding(bottom = 20.dp)
            .height(400.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable { item.onClick() }
    ) {
        Box(
            modifier = Modifier
        ) {
            Image(
                painter = item.backgroundImage,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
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
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.primary)
                        .align(Alignment.End)
                ) {
                    Icon(
                        painter = item.icon,
                        contentDescription = null,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .size(30.dp),
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
                Text(
                    text = item.title,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 30.sp,
                    modifier = Modifier.padding(top = 15.dp),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = item.description,
                    modifier = Modifier.padding(top = 20.dp, bottom = 10.dp),
                    color = Color.Gray,
                    fontSize = 16.sp,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.onSurfaceVariant)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_href),
                        contentDescription = null,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .size(30.dp),
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }
}
