package com.example.aodes.data.model.news

import com.google.gson.annotations.SerializedName

data class DataDetailNews(
    val title: String,
    @SerializedName("preview_image")
    val previewImage: String,
    @SerializedName("published_at")
    val publishedAt: String,
    @SerializedName("data_detail_text")
    val dataDetailText: Map<String, Any>
)
