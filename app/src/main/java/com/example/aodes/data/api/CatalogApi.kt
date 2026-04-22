package com.example.aodes.data.api

import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.data.model.catalog.DataCategoryFragment
import retrofit2.http.GET
import retrofit2.http.Query

interface CatalogApi {
    @GET("catalog/")
    suspend fun getCatalog(
        @Query("category_id") categoryId: Int
    ): List<DataCatalog>

    @GET("catalog/categories")
    suspend fun getCategories(): List<DataCategoryFragment>

    @GET("catalog/promotion/5")
    suspend fun getPopular(): List<DataCatalog>
}
