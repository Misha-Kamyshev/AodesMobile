package com.example.aodes.data.api

import com.example.aodes.data.model.home.DataVideos
import retrofit2.http.GET

interface VideoApi {
    @GET("videos/")
    suspend fun getVideos(): List<DataVideos>
}
