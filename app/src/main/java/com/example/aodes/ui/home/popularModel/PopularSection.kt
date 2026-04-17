package com.example.aodes.ui.home.popularModel

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.ui.common.components.composable.CatalogCard

@Composable
fun PopularSection(items: List<DataCatalog>) {
    items.forEach { item ->
        CatalogCard(item)
    }
}
