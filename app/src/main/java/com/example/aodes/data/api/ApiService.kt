package com.example.aodes.data.api

import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.data.model.catalog.DataCategoryFragment
import com.example.aodes.data.model.dealers.DataDealersRegion
import com.example.aodes.data.model.news.DataNews
import com.example.aodes.data.model.home.DataDiscountRecyclerHome
import com.example.aodes.data.model.home.DataPopularRecyclerHome
import com.example.aodes.data.model.home.DataVideosRecyclerHome
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("catalog/categories")
    suspend fun getCategories(): List<DataCategoryFragment>

    @GET("news/promotion/3")
    suspend fun getDiscount(): List<DataDiscountRecyclerHome>

    @GET("catalog/promotion/5")
    suspend fun getPopular(): List<DataPopularRecyclerHome>

    @GET("news/")
    suspend fun getNews(): List<DataNews>

    @GET("news/latest/5")
    suspend fun getNewsLatest(): List<DataNews>

    @GET("videos/")
    suspend fun getVideos(): List<DataVideosRecyclerHome>

    @GET("catalog/")
    suspend fun getCatalog(
        @Query("category_id") categoryId: Int
    ): List<DataCatalog>

    @GET("dealers/")
    suspend fun getDealers(): List<DataDealersRegion>
}
