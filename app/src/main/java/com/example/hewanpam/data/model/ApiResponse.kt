package com.example.hewanpam.data.model

data class ApiResponse<T>(
    val status: Boolean,
    val message: String,
    val data: T?
)
