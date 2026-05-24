package com.example.aodes.ui.product

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.data.model.product.DataProductDetail
import com.example.aodes.ui.about.product_advantages.ProductAdvantagesSection
import com.example.aodes.ui.common.components.CardPeaks
import com.example.aodes.ui.common.components.ContactsSection
import com.example.aodes.utils.buildAnnotatedText
import com.example.aodes.utils.openUri
import kotlin.collections.emptyList

@Composable
fun ProductScreen(
    dataProduct: DataProductDetail,
    dataOtherProduct: List<DataCatalog>,
    onClickDealer: () -> Unit,
    onClickWarranty: () -> Unit,
    onClickBecomeDealer: () -> Unit,
    onClickPrivacy: () -> Unit,
    onClickProduct: (Int) -> Unit
) {
    val scrollState = rememberScrollState()
    val context = LocalContext.current

    val titleSignUp = stringResource(R.string.title_block_card_sign_up)
    val coloredTitleSignUp = stringResource(R.string.colored_title_block_card_sign_up)
    val startColoredTitleSignUp = titleSignUp.indexOf(coloredTitleSignUp)

    val titleSearchDealers = stringResource(R.string.title_block_search_dealers)
    val coloredTitleSearchDealers = stringResource(R.string.colored_title_block_search_dealers)

    Column(modifier = Modifier.verticalScroll(scrollState)) {
        ProductHeroSection(dataProduct = dataProduct)

        ProductSection(MaterialTheme.colorScheme.surfaceVariant) {
            ShortBlockCharacteristic(
                dataProduct.engineCapacity,
                dataProduct.engineCapacityText,
                dataProduct.numberSeats,
                dataProduct.numberSeatsText,
                dataProduct.warranty,
                dataProduct.warrantyText,
            )

            if (dataProduct.description != null)
                BlockDescription(dataProduct.description)

            if (!dataProduct.linkDocumentation.isNullOrEmpty()) {
                BlockDownloadDocumentation(dataProduct.linkDocumentation)
            }

            if (dataProduct.videoPreviewImage != null && dataProduct.videoLink != null)
                VideoPlayerBlock(dataProduct.videoPreviewImage, dataProduct.videoLink)

            if (dataProduct.characteristics != null) {
                CharacteristicsBlock(
                    dataProduct.characteristics["blocks"] as? List<*> ?: emptyList<String>()
                )
            }

            if (dataProduct.pathPhotoDimensions != null)
                BlockDimensions(
                    dataProduct.pathPhotoDimensions,
                    dataProduct.length,
                    dataProduct.height,
                    dataProduct.clearance,
                    dataProduct.wheelBase,
                    dataProduct.width
                )
        }

        ProductSection(MaterialTheme.colorScheme.background) {
            BlockPhotos(dataProduct.photos)
        }

        ProductSection(MaterialTheme.colorScheme.surfaceVariant) {
            BlockMainKey()
            CardPeaks(
                modifier = Modifier.padding(top = 30.dp, bottom = 30.dp),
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
        }

        ProductSection(MaterialTheme.colorScheme.background) {
            BlockOtherProduct(
                dataOtherProduct = dataOtherProduct,
                onClickProduct = onClickProduct
            )
        }

        ProductSection(MaterialTheme.colorScheme.surfaceVariant) {
            CardPeaks(
                modifier = Modifier.padding(top = 30.dp, bottom = 20.dp),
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
                paddingHorizontal = 0.dp,
                onClickDealer = onClickDealer,
                onClickWarranty = onClickWarranty,
                onClickBecomeDealer = onClickBecomeDealer
            )
        }

        ProductSection(MaterialTheme.colorScheme.background) {
            ContactsSection(
                onClickPrivacy = onClickPrivacy
            )
        }
    }
}
