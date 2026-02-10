package com.example.aodes.data.model.home

import com.google.gson.annotations.SerializedName

data class DataDiscountRecyclerHome(
    val id: Int,
    val title: String,
    val buttonText: String?,

    @SerializedName("preview_text")
    val previewText: String,

    @SerializedName("preview_image")
    val previewImage: String
) {
    val safeButtonText: String
        get() = buttonText ?: "Подробнее"
}
