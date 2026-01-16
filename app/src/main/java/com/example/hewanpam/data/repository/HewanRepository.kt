package com.example.hewanpam.data.repository

import com.example.hewanpam.data.api.ApiClient
import com.example.hewanpam.data.api.HewanApi

class HewanRepository {
    private val api = ApiClient.retrofit.create(HewanApi::class.java)
    suspend fun getHewan() =
        api.getHewan()
    suspend fun searchHewan(keyword: String) =
        api.getHewan(keyword)
    suspend fun getDetailHewan(id: Int) =
        api.getDetailHewan(id)
    suspend fun addHewan(
        nama_hewan: String,
        jenis_hewan: String?,
        jenis_kelamin: String,
        umur: Int,
        pemilik: String,
        status_hewan: String,
        tanggal_masuk: String
    ) = api.addHewan(
        nama_hewan,
        jenis_hewan,
        jenis_kelamin,
        umur,
        pemilik,
        status_hewan,
        tanggal_masuk
    )

    suspend fun updateHewan(
        idHewan: Int,
        nama_hewan: String,
        jenis_hewan: String?,
        jenis_kelamin: String,
        umur: Int,
        pemilik: String,
        status_hewan: String,
        tanggal_masuk: String
    ) = api.updateHewan(
        idHewan,
        nama_hewan,
        jenis_hewan,
        jenis_kelamin,
        umur,
        pemilik,
        status_hewan,
        tanggal_masuk
    )

    suspend fun deleteHewan(id: Int) =
        api.deleteHewan(id)
}
