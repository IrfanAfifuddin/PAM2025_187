package com.example.hewanpam.data.repository

import com.example.hewanpam.data.api.ApiClient
import com.example.hewanpam.data.model.ApiResponse
import com.example.hewanpam.data.model.Dokter

class DokterRepository {
    suspend fun getDokter(): ApiResponse<List<Dokter>> {
        return ApiClient.dokterApi.getDokter()
    }
}
