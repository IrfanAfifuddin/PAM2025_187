package com.example.hewanpam.data.repository

import com.example.hewanpam.data.api.ApiClient
import com.example.hewanpam.data.api.AuthApi

class AuthRepository {
    private val api = ApiClient.retrofit.create(AuthApi::class.java)
    suspend fun login(username: String, password: String) =
        api.login(username, password)
    suspend fun register(username: String, password: String) =
        api.register(username, password)
}
