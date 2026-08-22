package com.example.restaurantcompose.ui.order.confirmation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restaurantcompose.data.repository.CartRepository
import com.example.restaurantcompose.data.repository.OrderRepository
import com.example.restaurantcompose.data.repository.PlacedOrder
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OrderConfirmationViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository
) : ViewModel() {

    val order: StateFlow<PlacedOrder?> = cartRepository.lastPlacedOrder

    private val _isProcessing = MutableStateFlow(false)
    val isProcessing: StateFlow<Boolean> = _isProcessing

    fun cancelWholeOrder() {
        val masterId = order.value?.masterId ?: return
        viewModelScope.launch {
            _isProcessing.value = true
            orderRepository.cancelMasterOrder(masterId).onSuccess {
                cartRepository.setLastPlacedOrder(null)
                _isProcessing.value = false
            }.onFailure {
                _isProcessing.value = false
            }
        }
    }

    fun cancelItem(orderId: Int) {
        viewModelScope.launch {
            orderRepository.cancelOrderItem(orderId).onSuccess {
                val current = order.value ?: return@onSuccess
                val remaining = current.items.filterNot { it.orderId == orderId }
                cartRepository.setLastPlacedOrder(
                    if (remaining.isEmpty()) null
                    else current.copy(items = remaining, grandTotal = remaining.sumOf { it.totalPrice })
                )
            }
        }
    }
}