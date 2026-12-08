
package com.example.ternakku.data.remote

import com.example.ternakku.data.model.ApiMessageResponse
import com.example.ternakku.data.model.ApiResponse
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.LoginResponse
import com.example.ternakku.data.model.RegisterRequest
import com.example.ternakku.data.model.RegisterResponse

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<RegisterResponse>

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @GET("hewan/")
    suspend fun getAllHewan(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Hewan>>>

    @POST("hewan/")
    suspend fun createHewan(
        @Header("Authorization") token: String,
        @Body hewan: HewanRequest
    ): Response<ApiResponse<Hewan>>

    @PUT("hewan/{id}")
    suspend fun updateHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body hewan: HewanRequest
    ): Response<ApiResponse<Hewan>>

    @DELETE("hewan/{id}")
    suspend fun deleteHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiMessageResponse>
}
