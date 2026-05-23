package com.example.aodes.data.model.catalog

import com.example.aodes.utils.DateUtils
import com.google.gson.annotations.SerializedName

data class DataCatalog(
    @SerializedName("product_id")
    val productId: Int,
    @SerializedName("product_name")
    val productName: String,
    @SerializedName("product_price")
    val productPrice: Int?,
    @SerializedName("old_product_price")
    val oldProductPrice: Int?,
    @SerializedName("product_discount_date")
    val productDiscountDate: String?,
    @SerializedName("product_stock")
    val productStock: Boolean,
    @SerializedName("product_special_price")
    val productSpecialPrice: Boolean,
    @SerializedName("product_link_preview_image")
    val productLinkPreviewImage: String?,
    @SerializedName("category_name")
    val categoryName: String,
    @SerializedName("link_preview_images")
    val linkPreviewImages: List<String>,
    val colors: List<String>,
) {
    val discountDateRu: String?
        get() {
            return if (productDiscountDate != null) DateUtils.format(productDiscountDate) else null
        }
}
