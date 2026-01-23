package com.example.aodes.data.model

import com.google.gson.annotations.SerializedName

data class DataNewsRecyclerHome(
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
