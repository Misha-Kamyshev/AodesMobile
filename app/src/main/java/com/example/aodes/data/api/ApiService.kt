package com.example.aodes.data.api

import com.example.aodes.data.model.DataCatalogFragment
import com.example.aodes.data.model.DataCatalogRecyclerHome
import com.example.aodes.data.model.DataEventRecyclerHome
import com.example.aodes.data.model.DataDiscountRecyclerHome
import com.example.aodes.data.model.DataPopularRecyclerHome
import com.example.aodes.data.model.DataVideosRecyclerHome
import retrofit2.http.GET

interface ApiService {
    @GET("catalog/categories")
    suspend fun getCategories(): List<DataCatalogRecyclerHome>

    @GET("news/promotion/3")
    suspend fun getNews(): List<DataDiscountRecyclerHome>

    @GET("/catalog/promotion/5")
    suspend fun getPopular(): List<DataPopularRecyclerHome>

    @GET("/news/latest/5")
    suspend fun getEvents(): List<DataEventRecyclerHome>

    @GET("/videos/")
    suspend fun getVideos(): List<DataVideosRecyclerHome>

    @GET("catalog/")
    suspend fun getCatalog(): List<DataCatalogFragment>
}