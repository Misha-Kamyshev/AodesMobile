package com.example.aodes.data.api

import com.example.aodes.data.model.parts.DataPartsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface PartsApi {
    @GET("parts/")
    suspend fun getParts(
        @Query("limit") limit: Int = 100,
        @Query("last_id") lastId: String? = null,
        @Query("last_name") lastName: String? = null
    ): DataPartsResponse

    @GET("parts/search/")
    suspend fun getPartsSearch(
        @Query("limit") limit: Int = 100,
        @Query("last_id") lastId: String? = null,
        @Query("last_name") lastName: String? = null,
        @Query("query") query: String
    ): DataPartsResponse
}
