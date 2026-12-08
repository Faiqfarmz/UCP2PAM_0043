package com.example.ternakku.data.model


data class AuthUser(
    val id: String? = null,
    val username: String? = null,
    val email: String? = null
)

data class RegisterResponse(
    val message: String,
    val data: AuthUser
)

data class LoginResponse(
    val message: String,
    val token: String,
    val user: AuthUser
)
