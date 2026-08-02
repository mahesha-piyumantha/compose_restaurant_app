package com.example.restaurantcompose.data.remote.api

import com.example.restaurantcompose.data.remote.dto.MenuItemDto
import com.example.restaurantcompose.data.remote.dto.RestaurantDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RestaurantApiService {

    @GET("api/Restaurant")
    suspend fun getRestaurants(
        @Query("category") category: String? = null,
        @Query("address") address: String? = null,
        @Query("name") name: String? = null
    ): List<RestaurantDto>

    @GET("api/Restaurant/{id}")
    suspend fun getRestaurantById(@Path("id") id: Int): List<RestaurantDto>

    @GET("api/Restaurant/{id}/menu")
    suspend fun getMenu(
        @Path("id") restaurantId: Int,
        @Query("sortbyprice") sortByPrice: String? = null
    ): List<MenuItemDto>
}