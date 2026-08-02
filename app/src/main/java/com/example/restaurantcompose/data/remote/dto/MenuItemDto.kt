package com.example.restaurantcompose.data.remote.dto


data class MenuItemDto(
    val itemID: Int,
    val itemName: String,
    val itemDescription: String,
    val itemPrice: Double,
    val restaurantName: String,
    val restaurantID: Int,
    val imageUrl: String
)