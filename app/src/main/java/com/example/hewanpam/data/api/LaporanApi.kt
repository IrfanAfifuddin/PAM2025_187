package com.example.hewanpam.data.api


import com.example.hewanpam.data.model.ApiResponse
import com.example.hewanpam.data.model.Laporan
import retrofit2.http.GET

interface LaporanApi {
    @GET("laporan/get.php")
    suspend fun getLaporan(): ApiResponse<List<Laporan>>
}
