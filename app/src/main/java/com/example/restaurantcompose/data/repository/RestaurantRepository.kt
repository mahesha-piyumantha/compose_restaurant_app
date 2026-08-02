package com.example.restaurantcompose.data.repository

data class Restaurant(
    val id: Int,
    val name: String,
    val address: String,
    val type: String,
    val hasParking: Boolean
)

enum class PriceSort { NONE, ASC, DESC }

data class MenuItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String
)


interface RestaurantRepository {
    suspend fun getRestaurants(
        category: String? = null,
        address: String? = null,
        name: String? = null
    ): Result<List<Restaurant>>

    suspend fun getRestaurantById(id: Int): Result<Restaurant?>

    suspend fun getMenu(restaurantId: Int, sort: PriceSort = PriceSort.NONE): Result<List<MenuItem>>
}

