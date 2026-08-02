package com.example.restaurantcompose.ui.auth.restaurant.detail

import com.example.restaurantcompose.data.repository.MenuItem
import com.example.restaurantcompose.data.repository.PriceSort

data class RestaurantMenuUiState(
    val restaurantId: Int = -1,
    val restaurantName: String = "",
    val restaurantAddress: String = "",
    val restaurantType: String = "",
    val hasParking: Boolean = false,
    val menu: List<MenuItem> = emptyList(),
    val sort: PriceSort = PriceSort.NONE,
    val isLoading: Boolean = true,
    val error: String? = null
)