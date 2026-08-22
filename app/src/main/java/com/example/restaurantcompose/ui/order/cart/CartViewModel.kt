package com.example.restaurantcompose.ui.order.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restaurantcompose.data.repository.CartRepository
import com.example.restaurantcompose.data.repository.CartState
import com.example.restaurantcompose.data.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository
) : ViewModel() {

    val cartState: StateFlow<CartState> = cartRepository.cartState

    private val _isPlacingOrder = MutableStateFlow(false)
    val isPlacingOrder: StateFlow<Boolean> = _isPlacingOrder

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _orderPlaced = MutableStateFlow(false)
    val orderPlaced: StateFlow<Boolean> = _orderPlaced

    fun increment(itemName: String) = cartRepository.increment(itemName)
    fun decrement(itemName: String) = cartRepository.decrement(itemName)
    fun removeItem(itemName: String) = cartRepository.removeItem(itemName)

    fun placeOrder() {
        val state = cartState.value
        val restaurantId = state.restaurantId ?: return
        if (state.items.isEmpty()) return

        viewModelScope.launch {
            _isPlacingOrder.value = true
            _error.value = null
            orderRepository.placeOrder(restaurantId, state.items)
                .onSuccess {
                    cartRepository.setLastPlacedOrder(it)
                    cartRepository.clear()
                    _isPlacingOrder.value = false
                    _orderPlaced.value = true
                }
                .onFailure {
                    _isPlacingOrder.value = false
                    _error.value = it.message ?: "Failed to place order"
                }
        }
    }
}