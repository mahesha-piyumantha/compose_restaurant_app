package com.example.restaurantcompose.data.repository

import com.example.restaurantcompose.data.remote.api.RestaurantApiService
import com.example.restaurantcompose.data.remote.dto.MenuItemDto
import com.example.restaurantcompose.data.remote.dto.RestaurantDto
import javax.inject.Inject

class RestaurantRepositoryImpl @Inject constructor(
    private val api: RestaurantApiService
) : RestaurantRepository {

    override suspend fun getRestaurants(
        category: String?,
        address: String?,
        name: String?
    ): Result<List<Restaurant>> {
        return try {
            val response = api.getRestaurants(category, address, name)
            Result.success(response.map { it.toRestaurant() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getRestaurantById(id: Int): Result<Restaurant?> {
        return try {
            val response = api.getRestaurantById(id)
            Result.success(response.firstOrNull()?.toRestaurant())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getMenu(restaurantId: Int, sort: PriceSort): Result<List<MenuItem>> {
        return try {
            val sortParam = when (sort) {
                PriceSort.ASC -> "asc"
                PriceSort.DESC -> "desc"
                PriceSort.NONE -> null
            }
            val response = api.getMenu(restaurantId, sortParam)
            Result.success(response.map { it.toMenuItem() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun RestaurantDto.toRestaurant() = Restaurant(
        id = restaurantID,
        name = restaurantName,
        address = address,
        type = type,
        hasParking = parkingLot
    )

    private fun MenuItemDto.toMenuItem() = MenuItem(
        id = itemID,
        name = itemName,
        description = itemDescription,
        price = itemPrice,
        imageUrl = imageUrl
    )

}