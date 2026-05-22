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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.product.DataProductDetail
import com.example.aodes.ui.about.product_advantages.ProductAdvantagesSection
import com.example.aodes.ui.common.components.CardPeaks
import com.example.aodes.ui.common.components.ContactsSection
import com.example.aodes.ui.theme.AodesThemeExtras
import com.example.aodes.utils.buildAnnotatedText
import com.example.aodes.utils.openUri
import kotlin.collections.emptyList

@Composable
fun ProductScreen(
    dataProduct: DataProductDetail,
    onClickDealer: () -> Unit,
    onClickWarranty: () -> Unit,
    onClickBecomeDealer: () -> Unit,
    onClickPrivacy: () -> Unit
) {
    val scrollState = rememberScrollState()
    val rememberIndexColor = remember { mutableIntStateOf(0) }
    val context = LocalContext.current

    val titleSignUp = stringResource(R.string.title_block_card_sign_up)
    val coloredTitleSignUp = stringResource(R.string.colored_title_block_card_sign_up)
    val startColoredTitleSignUp = titleSignUp.indexOf(coloredTitleSignUp)

    val titleSearchDealers = stringResource(R.string.title_block_search_dealers)
    val coloredTitleSearchDealers = stringResource(R.string.colored_title_block_search_dealers)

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
        )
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
                    dataProduct.engineCapacity,
                    dataProduct.engineCapacityText,
                    dataProduct.numberSeats,
                    dataProduct.numberSeatsText,
                    dataProduct.warranty,
                    dataProduct.warrantyText,
                )
                BlockDescription(dataProduct.description)
                BlockDownloadDocumentation(dataProduct.linkDocumentation)
                VideoPlayerBlock(dataProduct.videoPreviewImage, dataProduct.videoLink)
                CharacteristicsBlock(
                    dataProduct.characteristics["blocks"] as? List<*> ?: emptyList<String>()
                )
                BlockDimensions(
                    dataProduct.pathPhotoDimensions,
                    dataProduct.length,
                    dataProduct.height,
                    dataProduct.clearance,
                    dataProduct.wheelBase,
                    dataProduct.width
                )
                BlockPhotos(dataProduct.photos)
                BlockMainKey()
                CardPeaks(
                    modifier = Modifier.padding(top = 30.dp),
                    title = buildAnnotatedText(
                        fullText = titleSignUp,
                        spans = listOf(
                            DataSpanConfig(
                                start = startColoredTitleSignUp,
                                end = startColoredTitleSignUp + coloredTitleSignUp.length,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                    ),
                    buttonText = stringResource(R.string.button_block_card_sign_up),
                    onClick = onClickDealer
                )

                CardPeaks(
                    modifier = Modifier.padding(top = 30.dp),
                    title = buildAnnotatedText(
                        fullText = titleSearchDealers,
                        spans = listOf(
                            DataSpanConfig(
                                start = 0,
                                end = coloredTitleSearchDealers.length,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                    ),
                    buttonText = stringResource(R.string.button_block_other_model),
                    onClick = onClickDealer,
                    secondButtonText = stringResource(R.string.second_button_block_other_model),
                    onSecondClick = { openUri(context, "https://t.me/odesfamily") }
                )

                ProductAdvantagesSection(
                    onClickDealer = onClickDealer,
                    onClickWarranty = onClickWarranty,
                    onClickBecomeDealer = onClickBecomeDealer
                )

                ContactsSection(
                    onClickPrivacy = onClickPrivacy
                )
            }
        }
    }
}
