package com.example.aodes.data.api

import com.example.aodes.data.model.dealers.DataDealersRegion
import retrofit2.http.GET

interface DealerApi {
    @GET("dealers/")
    suspend fun getDealers(): List<DataDealersRegion>
}
