package com.example.aodes.utils

import com.example.aodes.data.model.catalog.DataCatalog
import java.time.LocalDate

fun processingDate(data: List<DataCatalog>): List<DataCatalog> {
    val today = LocalDate.now()

    return data.map { product ->
        val expired = product.productDiscountDate
            ?.let { LocalDate.parse(it).isBefore(today) }
            ?: true

        if (expired) {
            product.copy(
                oldProductPrice = null,
                productDiscountDate = null,
                productStock = false,
                productSpecialPrice = false
            )
        } else {
            product
        }
    }
}
