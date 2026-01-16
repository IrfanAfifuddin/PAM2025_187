package com.example.hewanpam.data.model

import com.google.gson.annotations.SerializedName

data class Perawatan(
    @SerializedName("perawatan_id")
    val perawatan_id: Int,

    @SerializedName("jenis_perawatan")
    val jenis_perawatan: String,

    @SerializedName("tanggal_perawatan")
    val tanggal_perawatan: String,

    @SerializedName("keterangan")
    val keterangan: String,

    @SerializedName("id_hewan")
    val id_hewan: Int,

    @SerializedName("dokter_id")
    val dokter_id: Int,

    //join
    val nama_hewan: String? = null,
    val nama_dokter: String? = null
)
