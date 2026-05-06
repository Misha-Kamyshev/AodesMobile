package com.example.aodes.data.api

import com.example.aodes.data.model.policy.PolicyResponse
import retrofit2.http.GET

interface PolicyApi {
    @GET("static_files/privacy")
    suspend fun getPrivacy(): PolicyResponse

    @GET("static_files/agreement")
    suspend fun getAgreement(): PolicyResponse
}
