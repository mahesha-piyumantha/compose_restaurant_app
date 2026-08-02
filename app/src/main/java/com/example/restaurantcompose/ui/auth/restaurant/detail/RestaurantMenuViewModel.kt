package com.example.restaurantcompose.ui.auth.restaurant.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restaurantcompose.data.repository.PriceSort
import com.example.restaurantcompose.data.repository.RestaurantRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RestaurantMenuViewModel @Inject constructor(
    private val repository: RestaurantRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val restaurantId: Int = checkNotNull(savedStateHandle["restaurantId"])

    private val _uiState = MutableStateFlow(RestaurantMenuUiState(restaurantId = restaurantId))
    val uiState: StateFlow<RestaurantMenuUiState> = _uiState

    init {
        loadRestaurantDetails()
        loadMenu()
    }

    private fun loadRestaurantDetails() {
        viewModelScope.launch {
            repository.getRestaurantById(restaurantId).onSuccess { restaurant ->
                if (restaurant != null) {
                    _uiState.value = _uiState.value.copy(
                        restaurantName = restaurant.name,
                        restaurantAddress = restaurant.address,
                        restaurantType = restaurant.type,
                        hasParking = restaurant.hasParking
                    )
                }
            }
        }
    }

    private fun loadMenu() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            repository.getMenu(restaurantId, _uiState.value.sort)
                .onSuccess { items ->
                    _uiState.value = _uiState.value.copy(isLoading = false, menu = items)
                }
                .onFailure {
                    _uiState.value = _uiState.value.copy(isLoading = false, error = it.message ?: "Failed to load menu")
                }
        }
    }

    fun onSortChange(sort: PriceSort) {
        _uiState.value = _uiState.value.copy(sort = sort)
        loadMenu()
    }
}