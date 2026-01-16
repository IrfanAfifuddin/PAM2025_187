package com.example.hewanpam.data.model
import com.google.gson.annotations.SerializedName

data class Hewan(
    @SerializedName("id_hewan")
    val id_hewan: Int,

    @SerializedName("nama_hewan")
    val nama_hewan: String,

    @SerializedName("jenis_hewan")
    val jenis_hewan: String,

    @SerializedName("jenis_kelamin")
    val jenis_kelamin: String,

    @SerializedName("umur")
    val umur: Int,

    @SerializedName("pemilik")
    val pemilik: String,

    @SerializedName("status_hewan")
    val status_hewan: String,

    @SerializedName("tanggal_masuk")
    val tanggal_masuk: String
)

