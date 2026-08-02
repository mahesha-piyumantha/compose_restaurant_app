package com.example.restaurantcompose.data.repository

import com.example.restaurantcompose.data.local.dao.UserDao
import com.example.restaurantcompose.data.local.entity.UserEntity
import com.example.restaurantcompose.data.remote.api.AuthApiService
import com.example.restaurantcompose.data.remote.dto.RegisterRequest
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApiService,
    private val userDao: UserDao
) : AuthRepository {

    override suspend fun register(email: String, password: String): Result<String> {
        return try {
            val response = api.register(RegisterRequest(email, password))
            userDao.saveUser(UserEntity(userEmail = response.userEmail, userCode = response.usercode))
            Result.success(response.usercode)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getSavedUserCode(): String? {
        return userDao.getUser()?.userCode
    }

    override suspend fun deleteAccountAndLogout(): Result<Unit> {
        return try {
            val userCode = userDao.getUser()?.userCode
                ?: return Result.failure(IllegalStateException("No active user session found"))

            api.deleteUser(userCode)
            userDao.clearUser()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}