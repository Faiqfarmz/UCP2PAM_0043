package com.example.ternakku.data.model

data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null
)

data class ApiMessageResponse(
    val success: Boolean,
    val message: String
)
