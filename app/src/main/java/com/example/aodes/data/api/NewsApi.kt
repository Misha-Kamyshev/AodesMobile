package com.example.aodes.data.api

import com.example.aodes.data.model.news.DataNews
import retrofit2.http.GET

interface NewsApi {
    @GET("news/")
    suspend fun getNews(): List<DataNews>

    @GET("news/promotion/")
    suspend fun getDiscount(): List<DataNews>

    @GET("news/latest/5")
    suspend fun getNewsLatest(): List<DataNews>
}
