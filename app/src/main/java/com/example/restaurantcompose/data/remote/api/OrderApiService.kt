package com.example.restaurantcompose.data.remote.api

import com.example.restaurantcompose.data.remote.dto.DeleteMasterOrderResponseDto
import com.example.restaurantcompose.data.remote.dto.DeleteSingleOrderResponseDto
import com.example.restaurantcompose.data.remote.dto.OrderRequestDto
import com.example.restaurantcompose.data.remote.dto.OrderResponseDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface OrderApiService {

    @POST("api/Order/{restaurantId}/makeorder")
    suspend fun makeOrder(
        @Path("restaurantId") restaurantId: Int,
        @Query("apikey") apiKey: String,
        @Body request: OrderRequestDto
    ): OrderResponseDto

    @DELETE("api/Order/master/{masterId}")
    suspend fun deleteMasterOrder(
        @Path("masterId") masterId: Int,
        @Query("apikey") apiKey: String
    ): DeleteMasterOrderResponseDto

    @DELETE("api/Order/{orderId}")
    suspend fun deleteSingleOrder(
        @Path("orderId") orderId: Int,
        @Query("apikey") apiKey: String
    ): DeleteSingleOrderResponseDto
}