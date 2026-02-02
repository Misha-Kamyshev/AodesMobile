package com.example.aodes.data.model

import com.example.aodes.utils.DateUtils
import com.google.gson.annotations.SerializedName

data class DataDetailCatalog(
    val id: Int,
    val name: String,
    val image: String,
    val price: Int?,

    @SerializedName("old_price")
    val oldPrice: Int?,

    @SerializedName("discount_date")
    val discountDate: String?,
    val stock: Boolean,

    @SerializedName("special_price")
    val specialPrice: Boolean,

    @SerializedName("category_name")
    val categoryName: String
) : java.io.Serializable {
    val discountDateRu: String?
        get() {
            return if (discountDate != null) DateUtils.format(discountDate) else null
        }
}
