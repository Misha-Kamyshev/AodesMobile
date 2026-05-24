package com.example.aodes.data.model.product

import com.google.gson.annotations.SerializedName

data class DataProductDetail(
    val price: Int,
    val stock: Boolean,
    val warranty: String,
    val description: Map<String, Any>?,
    val characteristics: Map<String, Any>?,
    val photos: List<String>,
    val length: String,
    val height: String,
    val clearance: String,
    val width: String,
    val colors: List<String>,

    @SerializedName("old_price")
    val oldPrice: Int,
    @SerializedName("discount_date")
    val discountDate: String,
    @SerializedName("special_price")
    val specialPrice: Boolean,
    @SerializedName("full_name")
    val fullName: String,
    @SerializedName("engine_capacity")
    val engineCapacity: String,
    @SerializedName("engine_capacity_text")
    val engineCapacityText: String,
    @SerializedName("number_seats")
    val numberSeats: String,
    @SerializedName("number_seats_text")
    val numberSeatsText: String,
    @SerializedName("warranty_text")
    val warrantyText: String,
    @SerializedName("path_photo_dimensions")
    val pathPhotoDimensions: String?,
    @SerializedName("wheel_base")
    val wheelBase: String,
    @SerializedName("video_link")
    val videoLink: String?,
    @SerializedName("link_documentation")
    val linkDocumentation: List<Map<String, Any>>?,
    @SerializedName("link_preview_images")
    val linkPreviewImages: List<String>,
    @SerializedName("video_preview_image")
    val videoPreviewImage: String?,
    @SerializedName("link_preview_image")
    val linkPreviewImage: String?,
    @SerializedName("preview_other_photo")
    val previewOtherPhoto: List<String>?
)
