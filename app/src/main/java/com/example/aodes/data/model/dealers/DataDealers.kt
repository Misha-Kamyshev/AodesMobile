package com.example.aodes.data.model.dealers

import com.google.gson.annotations.SerializedName

data class DataDealers(
    @SerializedName("dealer_id")
    val dealerId: String,
    @SerializedName("dealer_name")
    val dealerName: String,
    @SerializedName("dealer_phone")
    val dealerPhone: String,
    @SerializedName("dealer_email")
    val dealerEmail: String?,
    @SerializedName("dealer_address")
    val dealerAddress: String,
    @SerializedName("dealer_link")
    val dealerLink: String?
)
