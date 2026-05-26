package com.example.aodes.data.api

import com.example.aodes.data.model.news.DataDetailNews
import com.example.aodes.data.model.news.DataNews
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET("news/")
    suspend fun getNews(): List<DataNews>

    @GET("news/promotion/")
    suspend fun getDiscount(): List<DataNews>

    @GET("news/latest/5")
    suspend fun getNewsLatest(): List<DataNews>

    @GET("news/block/")
    suspend fun getDetailNews(
        @Query("news_id") newsId: Int
    ): DataDetailNews
}
