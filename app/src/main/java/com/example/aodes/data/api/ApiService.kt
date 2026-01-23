package com.example.aodes.data.api

import com.example.aodes.data.model.DataCatalogMenu
import com.example.aodes.data.model.DataEventRecyclerHome
import com.example.aodes.data.model.DataNewsRecyclerHome
import com.example.aodes.data.model.DataPopularRecyclerHome
import retrofit2.http.GET

interface ApiService {
    @GET("catalog/categories")
    suspend fun getCategories(): List<DataCatalogMenu>

    @GET("news/promotion/3")
    suspend fun getNews(): List<DataNewsRecyclerHome>

    @GET("/catalog/promotion/5")
    suspend fun getPopular(): List<DataPopularRecyclerHome>

    @GET("/news/latest/5")
    suspend fun getEvents(): List<DataEventRecyclerHome>
}