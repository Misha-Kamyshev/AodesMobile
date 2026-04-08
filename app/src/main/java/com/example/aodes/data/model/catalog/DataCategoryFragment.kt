package com.example.aodes.data.model.catalog

data class DataCategoryFragment(
    val id: Int,
    val name: String,
    val icon: String,
    val products: List<DataCatalog>
)
