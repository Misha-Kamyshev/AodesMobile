package com.example.aodes.data.api

import com.example.aodes.data.model.product.DataProductDetail
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductApi {
    @GET("product/")
    suspend fun getDetailProduct(
        @Query("product_id") productId: Int
    ): DataProductDetail
}
