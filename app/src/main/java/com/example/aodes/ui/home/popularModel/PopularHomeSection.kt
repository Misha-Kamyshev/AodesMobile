package com.example.aodes.ui.home.popularModel

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.ui.common.components.ProductCardSection
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun PopularSection(items: List<DataCatalog>, onClickCatalog: () -> Unit, onClickProduct: (Int) -> Unit) {
    val fullText = stringResource(R.string.popular_model)
    val coloredText = stringResource(R.string.popular_home_colored_text)

    Column(modifier = Modifier.padding(vertical = 30.dp)) {
        Text(
            text = buildAnnotatedText(
                fullText = fullText,
                spans = listOf(
                    DataSpanConfig(
                        start = 0,
                        end = coloredText.length,
                        color = MaterialTheme.colorScheme.primary
                    )
                )
            ),
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(bottom = 15.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        ProductCardSection(
            items = items,
            onClickCatalog = onClickCatalog,
            onClickProduct = onClickProduct
        )
    }
}
