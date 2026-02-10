package com.example.aodes.data.model.catalog

import com.example.aodes.data.model.catalog.DataDetailCatalog

data class DataCatalogFragment(
    val id: Int,
    val name: String,
    val icon: String,
    val products: List<DataDetailCatalog>
)