package com.example.hewanpam.data.api

import com.example.hewanpam.data.model.ApiResponse
import com.example.hewanpam.data.model.Dokter
import retrofit2.http.GET

interface DokterApi {
    @GET("dokter/get.php")
    suspend fun getDokter(): ApiResponse<List<Dokter>>
}