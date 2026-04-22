package com.example.aodes.data.model.parts

import com.google.gson.annotations.SerializedName

data class DataPartsResponse(
    val items: List<DataPart>,
    @SerializedName("last_part")
    val lastPart: DataLastPart?,
    @SerializedName("is_next_data")
    val isNextData: Boolean
)
