package com.example.restaurantcompose.data.repository

data class PlacedOrderItem(
    val orderId: Int,
    val itemName: String,
    val quantity: Int,
    val itemPrice: Double,
    val totalPrice: Double,
    val masterId: Int
)

data class PlacedOrder(
    val masterId: Int,
    val restaurantId: Int,
    val items: List<PlacedOrderItem>,
    val grandTotal: Double
)

interface OrderRepository {
    suspend fun placeOrder(restaurantId: Int, items: List<CartItem>): Result<PlacedOrder>
    suspend fun cancelMasterOrder(masterId: Int): Result<Unit>
    suspend fun cancelOrderItem(orderId: Int): Result<Unit>
}