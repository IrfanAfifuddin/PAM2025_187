package com.example.hewanpam.data.repository

import com.example.hewanpam.data.api.ApiClient
import com.example.hewanpam.data.api.PerawatanApi
import com.example.hewanpam.data.model.ApiResponse
import com.example.hewanpam.data.model.Perawatan

class PerawatanRepository {
    private val api = ApiClient.retrofit.create(PerawatanApi::class.java)
    suspend fun addPerawatan(
        idHewan: Int,
        idDokter: Int,
        tanggal: String,
        keterangan: String,
        jenisPerawatan: String
    ) = api.addPerawatan(
        idHewan,
        idDokter,
        tanggal,
        keterangan,
        jenisPerawatan
    )
    suspend fun getPerawatanByHewan(idHewan: Int) =
        api.getPerawatan(idHewan)

    suspend fun getDetailPerawatan(id: Int) =
        api.getDetailPerawatan(id)
    suspend fun updatePerawatan(
        idPerawatan: Int,
        idHewan: Int,
        idDokter: Int,
        tanggal: String,
        keterangan: String,
        jenisPerawatan: String
    ): ApiResponse<Unit> {

        return api.updatePerawatan(
            perawatanId = idPerawatan,
            idHewan = idHewan,
            dokterId = idDokter,
            tanggal = tanggal,
            keterangan = keterangan,
            jenisPerawatan = jenisPerawatan
        )
    }

    suspend fun deletePerawatan(perawatanId: Int): ApiResponse<Unit> {
        return api.deletePerawatan(perawatanId)
    }
    suspend fun getAllPerawatan(): ApiResponse<List<Perawatan>> {
        return api.getAllPerawatan()
    }

}

