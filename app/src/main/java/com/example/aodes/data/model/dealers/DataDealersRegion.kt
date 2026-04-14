package com.example.aodes.data.model.dealers

import com.google.gson.annotations.SerializedName

data class DataDealersRegion(
    @SerializedName("region_id")
    val regionId: String,
    @SerializedName("region_name")
    val regionName: String,
    val dealers: List<DataDealers>
)
