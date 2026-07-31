package com.example.restaurantcompose.data.remote.api

import com.example.restaurantcompose.data.remote.dto.AuthResponse
import com.example.restaurantcompose.data.remote.dto.LoginRequest
import com.example.restaurantcompose.data.remote.dto.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.POST


interface AuthApiService {

    @POST("api/User/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("api/User/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse
}