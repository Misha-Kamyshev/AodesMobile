package com.example.aodes.data.api

import com.example.aodes.data.model.DataCatalogMenu
import retrofit2.http.GET

interface ApiService {
    @GET("catalog/categories")
    suspend fun getCategories(): List<DataCatalogMenu>
}