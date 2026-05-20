package com.example.aodes.ui.catalog

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.example.aodes.R
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.ui.common.components.CatalogCard
import com.example.aodes.ui.common.components.HeaderBlock

@Composable
fun CatalogScreen(title: String, data: List<DataCatalog>, onClickProduct: (Int) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            HeaderBlock(
                title = AnnotatedString(title),
                painter = painterResource(R.drawable.bg_banner_catalog),
                colorText = MaterialTheme.colorScheme.primary
            )
        }
        itemsIndexed(data) { index, product ->
            val modifier = when (index % 2) {
                0 -> Modifier.padding(start = 5.dp, end = 2.5.dp, top = 5.dp)
                else -> Modifier.padding(start = 2.5.dp, end = 5.dp, top = 5.dp)
            }
            CatalogCard(product, modifier, true, onClickProduct)
        }
    }
}
