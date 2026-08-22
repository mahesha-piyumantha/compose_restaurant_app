package com.example.restaurantcompose.ui.restaurant.itemdetail

import com.example.restaurantcompose.data.repository.MenuItem

data class ItemDetailUiState(
    val item: MenuItem? = null,
    val restaurantName: String = "",
    val quantity: Int = 1,
    val isLoading: Boolean = true,
    val error: String? = null,
    val addedToCart: Boolean = false
)