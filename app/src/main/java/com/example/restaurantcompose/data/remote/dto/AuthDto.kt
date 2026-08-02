package com.example.restaurantcompose.data.remote.dto

data class RegisterRequest(
    val userEmail: String,
    val password: String
)

data class AuthResponse(
    val userEmail: String,
    val password: String,
    val usercode: String
)

data class DeleteUserResponse(
    val message: String
)