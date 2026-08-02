package com.example.restaurantcompose.data.remote.api

import com.example.restaurantcompose.data.remote.dto.AuthResponse
import com.example.restaurantcompose.data.remote.dto.DeleteUserResponse
import com.example.restaurantcompose.data.remote.dto.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.POST
import retrofit2.http.Path


interface AuthApiService {

    @POST("api/User/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @DELETE("api/User/{userCode}")
    suspend fun deleteUser(@Path("userCode") userCode: String): DeleteUserResponse
}