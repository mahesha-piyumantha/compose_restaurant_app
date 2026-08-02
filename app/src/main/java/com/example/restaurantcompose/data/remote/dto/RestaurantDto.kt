package com.example.restaurantcompose.data.remote.dto

data class RestaurantDto(
    val restaurantID: Int,
    val restaurantName: String,
    val address: String,
    val type: String,
    val parkingLot: Boolean
)