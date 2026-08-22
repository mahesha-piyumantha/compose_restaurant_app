package com.example.restaurantcompose.ui.restaurant.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restaurantcompose.data.repository.AuthRepository
import com.example.restaurantcompose.data.repository.Restaurant
import com.example.restaurantcompose.data.repository.RestaurantRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.filter


data class LogoutState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val loggedOut: Boolean = false
)

@HiltViewModel
class RestaurantListViewModel @Inject constructor(
    private val restaurantRepository: RestaurantRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RestaurantListUiState())
    val uiState: StateFlow<RestaurantListUiState> = _uiState

    private val _logoutState = MutableStateFlow(LogoutState())
    val logoutState: StateFlow<LogoutState> = _logoutState

    private var allRestaurants: List<Restaurant> = emptyList()

    init {
        loadRestaurants()
    }

    fun loadRestaurants() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            val result = restaurantRepository.getRestaurants()
            result.onSuccess { list ->
                allRestaurants = list
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    restaurants = list,
                    categories = list.map { it.type }.distinct().sorted()
                )
            }.onFailure {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = it.message ?: "Failed to load restaurants"
                )
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        applyFilters()
    }

    fun onCategorySelected(category: String?) {
        val current = _uiState.value.selectedCategory
        _uiState.value = _uiState.value.copy(selectedCategory = if (current == category) null else category)
        applyFilters()
    }

    private fun applyFilters() {
        val state = _uiState.value
        val filtered = allRestaurants.filter { restaurant ->
            val matchesCategory = state.selectedCategory == null || restaurant.type == state.selectedCategory
            val matchesQuery = state.searchQuery.isBlank() ||
                    restaurant.name.contains(state.searchQuery, ignoreCase = true) ||
                    restaurant.address.contains(state.searchQuery, ignoreCase = true)
            matchesCategory && matchesQuery
        }
        _uiState.value = state.copy(restaurants = filtered)
    }

    fun logout() {
        viewModelScope.launch {
            _logoutState.value = _logoutState.value.copy(isLoading = true, error = null)
            val result = authRepository.deleteAccountAndLogout()
            result.onSuccess {
                _logoutState.value = _logoutState.value.copy(isLoading = false, loggedOut = true)
            }.onFailure {
                _logoutState.value = _logoutState.value.copy(
                    isLoading = false,
                    error = it.message ?: "Failed to delete account"
                )
            }
        }
    }
}