package com.example.aodes.data.model

import com.google.gson.annotations.SerializedName

data class DataEventRecyclerHome (
    val id: Int,
    val title: String,

    @SerializedName("preview_text")
    val previewText: String,

    @SerializedName("preview_image")
    val previewImage: String = ""
)