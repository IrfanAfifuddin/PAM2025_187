package com.example.hewanpam.data.repository

import com.example.hewanpam.data.api.ApiClient
import com.example.hewanpam.data.api.LaporanApi

class LaporanRepository {
    private val api = ApiClient.retrofit.create(LaporanApi::class.java)

    suspend fun getLaporan() = api.getLaporan()
}
