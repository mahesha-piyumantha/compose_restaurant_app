package com.example.restaurantcompose.data.repository

import com.example.restaurantcompose.data.remote.api.OrderApiService
import com.example.restaurantcompose.data.remote.dto.OrderLineDto
import com.example.restaurantcompose.data.remote.dto.OrderRequestDto
import javax.inject.Inject

class OrderRepositoryImpl @Inject constructor(
    private val api: OrderApiService,
    private val authRepository: AuthRepository
) : OrderRepository {

    override suspend fun placeOrder(restaurantId: Int, items: List<CartItem>): Result<PlacedOrder> {
        return try {
            val apiKey = authRepository.getSavedUserCode()
                ?: return Result.failure(IllegalStateException("No active session found"))

            val request = OrderRequestDto(items.map { OrderLineDto(it.itemName, it.quantity) })
            val response = api.makeOrder(restaurantId, apiKey, request)

            val placedItems = response.fullorder.map {
                PlacedOrderItem(it.orderID, it.itemName, it.quantity, it.itemPrice, it.totalPrice, it.masterID)
            }
            Result.success(PlacedOrder(placedItems.firstOrNull()?.masterId ?: -1, restaurantId, placedItems, response.grandTotal))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


    override suspend fun cancelMasterOrder(masterId: Int): Result<Unit> {
        return try {
            val apiKey = authRepository.getSavedUserCode() ?: return Result.failure(IllegalStateException("No active session found"))
            api.deleteMasterOrder(masterId, apiKey)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun cancelOrderItem(orderId: Int): Result<Unit> {
        return try {
            val apiKey = authRepository.getSavedUserCode() ?: return Result.failure(IllegalStateException("No active session found"))
            api.deleteSingleOrder(orderId, apiKey)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}