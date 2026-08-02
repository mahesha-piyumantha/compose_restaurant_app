package com.example.restaurantcompose.ui.auth.restaurant.list

import com.example.restaurantcompose.data.repository.Restaurant

data class RestaurantListUiState(
    val restaurants: List<Restaurant> = emptyList(),
    val categories: List<String> = emptyList(),
    val selectedCategory: String? = null,
    val searchQuery: String = "",
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val error: String? = null
)