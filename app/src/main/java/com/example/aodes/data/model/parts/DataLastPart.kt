package com.example.aodes.data.model.parts

import com.google.gson.annotations.SerializedName

data class DataLastPart(
    @SerializedName("id_part")
    val idPart: String,
    @SerializedName("name_part")
    val namePart: String
)
