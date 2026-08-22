package com.example.restaurantcompose.data.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

data class CartItem(val itemName: String, val itemPrice: Double, val imageUrl: String, val quantity: Int)

data class CartState(
    val restaurantId: Int? = null,
    val restaurantName: String = "",
    val items: List<CartItem> = emptyList()
) {
    val totalItemCount: Int get() = items.sumOf { it.quantity }
    val grandTotal: Double get() = items.sumOf { it.itemPrice * it.quantity }
}

@Singleton
class CartRepository @Inject constructor() {

    private val _cartState = MutableStateFlow(CartState())
    val cartState: StateFlow<CartState> = _cartState

    private val _lastPlacedOrder = MutableStateFlow<PlacedOrder?>(null)
    val lastPlacedOrder: StateFlow<PlacedOrder?> = _lastPlacedOrder

    fun addItem(restaurantId: Int, restaurantName: String, itemName: String, itemPrice: Double, imageUrl: String, quantity: Int) {
        val current = _cartState.value
        val items = if (current.restaurantId != null && current.restaurantId != restaurantId) emptyList() else current.items
        val existing = items.find { it.itemName == itemName }
        val updated = if (existing != null) {
            items.map { if (it.itemName == itemName) it.copy(quantity = it.quantity + quantity) else it }
        } else {
            items + CartItem(itemName, itemPrice, imageUrl, quantity)
        }
        _cartState.value = CartState(restaurantId, restaurantName, updated)
    }

    fun increment(itemName: String) {
        _cartState.value = _cartState.value.copy(
            items = _cartState.value.items.map { if (it.itemName == itemName) it.copy(quantity = it.quantity + 1) else it }
        )
    }

    fun decrement(itemName: String) {
        _cartState.value = _cartState.value.copy(
            items = _cartState.value.items.mapNotNull {
                if (it.itemName != itemName) it else if (it.quantity <= 1) null else it.copy(quantity = it.quantity - 1)
            }
        )
    }

    fun removeItem(itemName: String) {
        _cartState.value = _cartState.value.copy(items = _cartState.value.items.filterNot { it.itemName == itemName })
    }

    fun clear() {
        _cartState.value = CartState()
    }

    fun setLastPlacedOrder(order: PlacedOrder?) {
        _lastPlacedOrder.value = order
    }
}