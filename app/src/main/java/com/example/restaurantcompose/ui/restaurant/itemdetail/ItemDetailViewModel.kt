package com.example.restaurantcompose.ui.restaurant.itemdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restaurantcompose.data.repository.CartRepository
import com.example.restaurantcompose.data.repository.RestaurantRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemDetailViewModel @Inject constructor(
    private val restaurantRepository: RestaurantRepository,
    private val cartRepository: CartRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val restaurantId: Int = checkNotNull(savedStateHandle["restaurantId"])
    private val itemId: Int = checkNotNull(savedStateHandle["itemId"])

    private val _uiState = MutableStateFlow(ItemDetailUiState())
    val uiState: StateFlow<ItemDetailUiState> = _uiState

    init {
        load()
    }

    private fun load() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            val restaurantResult = restaurantRepository.getRestaurantById(restaurantId)
            restaurantRepository.getMenu(restaurantId)
                .onSuccess { menu ->
                    val item = menu.find { it.id == itemId }
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        item = item,
                        restaurantName = restaurantResult.getOrNull()?.name ?: "",
                        error = if (item == null) "Item not found" else null
                    )
                }
                .onFailure {
                    _uiState.value = _uiState.value.copy(isLoading = false, error = it.message ?: "Failed to load item")
                }
        }
    }

    fun incrementQuantity() {
        _uiState.value = _uiState.value.copy(quantity = _uiState.value.quantity + 1)
    }

    fun decrementQuantity() {
        val q = _uiState.value.quantity
        if (q > 1) _uiState.value = _uiState.value.copy(quantity = q - 1)
    }

    fun addToCart() {
        val item = _uiState.value.item ?: return
        cartRepository.addItem(
            restaurantId = restaurantId,
            restaurantName = _uiState.value.restaurantName,
            itemName = item.name,
            itemPrice = item.price,
            imageUrl = item.imageUrl,
            quantity = _uiState.value.quantity
        )
        _uiState.value = _uiState.value.copy(addedToCart = true)
    }
}