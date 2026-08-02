package com.example.restaurantcompose.data.repository

interface AuthRepository {
    suspend fun register(email: String, password: String): Result<String>
    suspend fun getSavedUserCode(): String?

    suspend fun deleteAccountAndLogout(): Result<Unit>

}