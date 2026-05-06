package com.example.aodes.ui.product

import android.widget.ImageView
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.bumptech.glide.Glide
import com.example.aodes.R
import com.example.aodes.ui.theme.Red
import com.example.aodes.ui.theme.Transparent
import com.example.aodes.ui.theme.AodesTheme
import com.example.aodes.ui.theme.AodesThemeExtras

@Composable
fun ProductScreen() {
    val scrollState = rememberScrollState()

    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .verticalScroll(scrollState)
    ) {
        Box(
            Modifier
                .background(AodesThemeExtras.extraColors.heroBackground)
                .fillMaxWidth()
                .height(500.dp)
        ) {}
        Card(
            modifier = Modifier
                .padding(top = 50.dp, start = 10.dp, end = 10.dp)
                .fillMaxWidth()
                .height(1000.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(Modifier.fillMaxSize()) {
                AndroidView(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    factory = { context ->
                        ImageView(context).apply {
                            scaleType = ImageView.ScaleType.CENTER_CROP
                        }
                    },
                    update = { imageView ->
                        Glide.with(imageView.context)
                            .load("")
                            .into(imageView)
                    }
                )
                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    // TODO тут должно быть n-количество фоток (кликабельных)
                }
                Card(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth(),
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
                        // TODO исправить чтобы подгружалось из параметров функции
                        Text(
                            text = stringResource(R.string.product_type),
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
                                text = stringResource(R.string.product_price_label),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = stringResource(R.string.product_price_value),
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 16.sp
                            )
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
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewProductScreen() {
    AodesTheme {
        ProductScreen()
    }
}
