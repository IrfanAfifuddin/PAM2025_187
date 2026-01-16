package com.example.hewanpam.data.model

data class Laporan(
    val id_hewan: Int,
    val nama_hewan: String,
    val tanggal_perawatan: String?,
    val jenis_perawatan: String?,
    val keterangan: String?,
    val nama_dokter: String?
)
