package com.example.hewanpam.data.api

import com.example.hewanpam.data.model.ApiResponse
import com.example.hewanpam.data.model.Hewan
import retrofit2.http.*

interface HewanApi {
    @GET("hewan/get.php")
    suspend fun getHewan(
        @Query("search") search: String? = null
    ): ApiResponse<List<Hewan>>

    @GET("hewan/getdetail.php")
    suspend fun getDetailHewan(
        @Query("id_hewan") idHewan: Int
    ): ApiResponse<Hewan>

    @FormUrlEncoded
    @POST("hewan/add.php")
    suspend fun addHewan(
        @Field("nama_hewan") nama: String,
        @Field("jenis_hewan") jenis: String?,
        @Field("jenis_kelamin") jenisKelamin: String,
        @Field("umur") umur: Int,
        @Field("pemilik") pemilik: String,
        @Field("status_hewan") status: String,
        @Field("tanggal_masuk") tanggalMasuk: String
    ): ApiResponse<Any>

    @FormUrlEncoded
    @POST("hewan/update.php")
    suspend fun updateHewan(
        @Field("id_hewan") idHewan: Int,
        @Field("nama_hewan") nama: String,
        @Field("jenis_hewan") jenis: String?,
        @Field("jenis_kelamin") jenisKelamin: String,
        @Field("umur") umur: Int,
        @Field("pemilik") pemilik: String,
        @Field("status_hewan") status: String,
        @Field("tanggal_masuk") tanggalMasuk: String
    ): ApiResponse<Any>

    @FormUrlEncoded
    @POST("hewan/delete.php")
    suspend fun deleteHewan(
        @Field("id_hewan") id: Int
    ): ApiResponse<Any>
}
