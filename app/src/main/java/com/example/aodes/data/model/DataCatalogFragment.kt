package com.example.aodes.data.model

data class DataCatalogFragment(
    val id: Int,
    val name: String,
    val icon: String,
    val products: List<DataDetailCatalog>
)
