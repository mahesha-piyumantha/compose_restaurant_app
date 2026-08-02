package com.example.restaurantcompose.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_session")
data class UserEntity(
    @PrimaryKey val id: Int = 1,
    val userEmail: String,
    val userCode: String
)