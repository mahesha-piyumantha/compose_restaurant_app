package com.example.restaurantcompose.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Register : Screen("register")
    object Home : Screen("home")

    object RestaurantMenu : Screen("restaurant_menu/{restaurantId}") {
        fun createRoute(restaurantId: Int) = "restaurant_menu/$restaurantId"
    }
}