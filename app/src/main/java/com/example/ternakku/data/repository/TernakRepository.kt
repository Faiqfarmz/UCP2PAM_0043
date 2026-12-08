
package com.example.ternakku.data.repository

import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.remote.ApiService

class TernakRepository(
    private val apiService: ApiService
) {

    suspend fun register(
        username: String,
        email: String,
        password: String
    ) = apiService.register(
        com.example.ternakku.data.model.RegisterRequest(
            username = username,
            email = email,
            password = password
        )
    )

    suspend fun login(
        email: String,
        password: String
    ) = apiService.login(
        com.example.ternakku.data.model.LoginRequest(
            email = email,
            password = password
        )
    )

    suspend fun getAllHewan(token: String) =
        apiService.getAllHewan("Bearer $token")

    suspend fun createHewan(
        token: String,
        hewan: HewanRequest
    ) = apiService.createHewan(
        "Bearer $token",
        hewan
    )

    suspend fun updateHewan(
        token: String,
        id: Int,
        hewan: HewanRequest
    ) = apiService.updateHewan(
        "Bearer $token",
        id,
        hewan
    )

    suspend fun deleteHewan(
        token: String,
        id: Int
    ) = apiService.deleteHewan(
        "Bearer $token",
        id
    )
}
