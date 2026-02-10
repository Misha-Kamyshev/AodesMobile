package com.example.aodes.data.model.news

import com.google.gson.annotations.SerializedName

data class DataNews(
    val id: Int,
    val title: String,

    @SerializedName("preview_text")
    val previewText: String,

    @SerializedName("preview_image")
    val previewImage: String = "",

    @SerializedName("published_at")
    val publishedAt: String
)
