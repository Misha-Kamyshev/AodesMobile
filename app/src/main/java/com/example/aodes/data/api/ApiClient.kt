package com.example.aodes.data.api

import com.example.aodes.BuildConfig
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient

object ApiClient {
    private val client = OkHttpClient.Builder()
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiCatalog: CatalogApi = retrofit.create(CatalogApi::class.java)
    val apiDealer: DealerApi = retrofit.create(DealerApi::class.java)
    val apiNews: NewsApi = retrofit.create(NewsApi::class.java)
    val apiParts: PartsApi = retrofit.create(PartsApi::class.java)
    val apiVideo: VideoApi = retrofit.create(VideoApi::class.java)
    val apiPolicy: PolicyApi = retrofit.create(PolicyApi::class.java)
    val apiProduct: ProductApi = retrofit.create(ProductApi::class.java)
}
