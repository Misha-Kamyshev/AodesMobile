package com.example.aodes.ui.product

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.aodes.data.model.product.DataProductDetail
import com.example.aodes.ui.theme.AodesThemeExtras

@Composable
fun ProductSection(
    backgroundColor: Color,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .padding(horizontal = 10.dp),
        content = content
    )
}

@Composable
fun ProductHeroSection(
    dataProduct: DataProductDetail,
    onClickDealer: () -> Unit,
    onClickOrder: () -> Unit
) {
    var selectedColorIndex by remember { mutableIntStateOf(0) }
    val baseImage = dataProduct.linkPreviewImage
        ?: dataProduct.linkPreviewImages.getOrNull(selectedColorIndex)
        ?: ""
    var selectedPreviewImage by remember { mutableStateOf<String?>(null) }

    val listPreviewImages = listOf(baseImage)
        .plus(dataProduct.previewOtherPhoto.orEmpty())
        .filter { it.isNotBlank() }
        .distinct()
    val currentImage = selectedPreviewImage ?: baseImage

    Box(
        Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Box(
            Modifier
                .background(AodesThemeExtras.extraColors.heroBackground)
                .fillMaxWidth()
                .height(500.dp)
        )
        Card(
            modifier = Modifier
                .padding(top = 50.dp, start = 10.dp, end = 10.dp)
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(Modifier.fillMaxWidth()) {
                MainPhotosProduct(
                    currentImage,
                    listPreviewImages
                ) { clickPhoto ->
                    selectedPreviewImage = if (clickPhoto == baseImage) null else clickPhoto
                }

                CardMainInfoProduct(
                    dataProduct.fullName,
                    dataProduct.price,
                    dataProduct.colors,
                    selectedColorIndex,
                    onClickColor = { selectedColorIndex = it },
                    onClickDealer = onClickDealer,
                    onClickOrder = onClickOrder
                )
            }
        }
    }
}
