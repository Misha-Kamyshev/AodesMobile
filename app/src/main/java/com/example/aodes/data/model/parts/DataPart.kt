package com.example.aodes.data.model.parts

import com.google.gson.annotations.SerializedName

data class DataPart(
    @SerializedName("name_part")
    val namePart: String,
    @SerializedName("article_part")
    val articlePart: String
)
