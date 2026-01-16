package com.example.hewanpam.data.api

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val BASE_URL = "http://10.0.2.2/hewan_api/"

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(OkHttpClient.Builder().build())
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val dokterApi: DokterApi = retrofit.create(DokterApi::class.java)
    val hewanApi: HewanApi = retrofit.create(HewanApi::class.java)
    val perawatanApi: PerawatanApi = retrofit.create(PerawatanApi::class.java)
}
