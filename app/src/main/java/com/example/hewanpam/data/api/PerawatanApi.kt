package com.example.hewanpam.data.api

import com.example.hewanpam.data.model.ApiResponse
import com.example.hewanpam.data.model.Perawatan
import retrofit2.http.*

interface PerawatanApi {
    @GET("perawatan/get.php")
    suspend fun getPerawatan(@Query("id_hewan") idHewan: Int
    ): ApiResponse<List<Perawatan>>

    @GET("perawatan/getdetail.php")
    suspend fun getDetailPerawatan(
        @Query("id_hewan") idPerawatan: Int
    ): ApiResponse<Perawatan>

    @POST("perawatan/add.php")
    @FormUrlEncoded
    suspend fun addPerawatan(
        @Field("id_hewan") idHewan: Int,
        @Field("dokter_id") idDokter: Int,
        @Field("tanggal") tanggal: String,
        @Field("keterangan") keterangan: String,
        @Field("jenis_perawatan") jenisPerawatan: String
    ): ApiResponse<Unit>

    @POST("perawatan/update.php")
    @FormUrlEncoded
    suspend fun updatePerawatan(
        @Field("perawatan_id") perawatanId: Int,
        @Field("id_hewan") idHewan: Int,
        @Field("dokter_id") dokterId: Int,
        @Field("tanggal_perawatan") tanggal: String,
        @Field("keterangan") keterangan: String,
        @Field("jenis_perawatan") jenisPerawatan: String
    ): ApiResponse<Unit>

    @POST("perawatan/delete.php")
    @FormUrlEncoded
    suspend fun deletePerawatan(
        @Field("perawatan_id") perawatanId: Int
    ): ApiResponse<Unit>

    @GET("perawatan/get.php")
    suspend fun getAllPerawatan(): ApiResponse<List<Perawatan>>
}
