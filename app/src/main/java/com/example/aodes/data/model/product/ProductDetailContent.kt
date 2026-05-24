package com.example.aodes.data.model.product

import com.example.aodes.data.model.catalog.DataCatalog

data class ProductDetailContent(
    val product: DataProductDetail,
    val otherProducts: List<DataCatalog>
)
