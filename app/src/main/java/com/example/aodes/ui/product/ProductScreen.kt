package com.example.aodes.ui.product

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aodes.R
import com.example.aodes.data.model.product.DataProductDetail
import com.example.aodes.ui.theme.AodesThemeExtras
import kotlin.collections.emptyList

@Composable
fun ProductScreen(dataProduct: DataProductDetail) {
    val scrollState = rememberScrollState()
    val rememberIndexColor = remember { mutableIntStateOf(0) }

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
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
            ) {
                MainPhotosProduct(dataProduct.linkPreviewImages, rememberIndexColor.intValue)
                CardMainInfoProduct(
                    dataProduct.fullName,
                    dataProduct.price,
                    dataProduct.colors,
                    rememberIndexColor.intValue
                ) { index ->
                    rememberIndexColor.intValue = index
                }
                ShortBlockCharacteristic(
                    R.drawable.ic_engine,
                    dataProduct.engineCapacity,
                    dataProduct.engineCapacityText
                )
                ShortBlockCharacteristic(
                    R.drawable.ic_people,
                    dataProduct.numberSeats,
                    dataProduct.numberSeatsText
                )
                ShortBlockCharacteristic(
                    R.drawable.ic_warranty,
                    dataProduct.warranty,
                    dataProduct.warrantyText
                )
                BlockDescription(dataProduct.description)
                BlockDownloadDocumentation(dataProduct.linkDocumentation)
                VideoPlayerBlock(dataProduct.videoPreviewImage, dataProduct.videoLink)
                CharacteristicsBlock(dataProduct.characteristics["blocks"] as? List<*> ?: emptyList<String>())
                BlockDimensions(
                    dataProduct.pathPhotoDimensions,
                    dataProduct.length,
                    dataProduct.height,
                    dataProduct.clearance,
                    dataProduct.wheelBase,
                    dataProduct.width
                )
            }
        }
    }
}
