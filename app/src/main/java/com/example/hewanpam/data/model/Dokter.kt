package com.example.hewanpam.data.model

import com.google.gson.annotations.SerializedName

data class Dokter(
    @SerializedName("dokter_id")
    val dokter_id: Int,

    @SerializedName("nama_dokter")
    val nama_dokter: String,

    @SerializedName("spesialis")
    val spesialis: String
)
