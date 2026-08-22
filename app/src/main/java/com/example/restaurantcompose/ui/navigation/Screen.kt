package com.example.restaurantcompose.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Register : Screen("register")
    object Home : Screen("home")

    object RestaurantMenu : Screen("restaurant_menu/{restaurantId}") {
        fun createRoute(restaurantId: Int) = "restaurant_menu/$restaurantId"
    }

    object ItemDetail : Screen("item_detail/{restaurantId}/{itemId}") {
        fun createRoute(restaurantId: Int, itemId: Int) = "item_detail/$restaurantId/$itemId"
    }
    object Cart : Screen("cart")
    object OrderConfirmation : Screen("order_confirmation")
}