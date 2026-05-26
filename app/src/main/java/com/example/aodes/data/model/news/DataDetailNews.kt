package com.example.aodes.data.model.news

import com.example.aodes.utils.DateUtils
import com.google.gson.annotations.SerializedName

data class DataDetailNews(
    val title: String,
    @SerializedName("preview_image")
    val previewImage: String,
    @SerializedName("published_at")
    val publishedAt: String,
    @SerializedName("data_detail_text")
    val dataDetailText: List<DataDetailText>
) {
    val publishedAtRu: String
        get() {
            return DateUtils.format(publishedAt)
        }
}

data class DataDetailText(
    val type: String,
    val items: List<String>,
    val text: String,
    val url: String,
    @SerializedName("preview_photo")
    val previewPhoto: String,
    val link: String
)

object BlockTypesNews {
    const val SUBTITLE = "subtitle"
    const val TEXT = "text"
    const val BULLETS = "bullets"
    const val IMAGE = "image"
    const val VIDEO = "video"
    const val PS = "Ps"
}
