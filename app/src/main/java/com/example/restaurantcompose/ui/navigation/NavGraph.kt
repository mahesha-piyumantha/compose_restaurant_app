package com.example.restaurantcompose.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.restaurantcompose.ui.auth.register.RegisterScreen
import com.example.restaurantcompose.ui.order.cart.CartScreen
import com.example.restaurantcompose.ui.order.confirmation.OrderConfirmationScreen
import com.example.restaurantcompose.ui.restaurant.detail.RestaurantMenuScreen
import com.example.restaurantcompose.ui.restaurant.itemdetail.ItemDetailScreen
import com.example.restaurantcompose.ui.restaurant.list.RestaurantListScreen
import com.example.restaurantcompose.ui.splash.SplashScreen

@Composable
fun NavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Screen.Splash.route) {

        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.navigate(Screen.Register.route) }
            )
        }

        composable(Screen.Home.route) {
            RestaurantListScreen(
                onLoggedOut = {
                    navController.navigate(Screen.Register.route) {
                        popUpTo(Screen.Home.route) {
                            inclusive = true
                        }
                    }
                },
                onRestaurantClick = { id ->
                    navController.navigate(
                        Screen.RestaurantMenu.createRoute(
                            id
                        )
                    )
                },
                onCartClick = { navController.navigate(Screen.Cart.route) }
            )
        }

        composable(
            route = Screen.RestaurantMenu.route,
            arguments = listOf(navArgument("restaurantId") { type = NavType.IntType })
        ) {
            RestaurantMenuScreen(
                onBack = { navController.popBackStack() },
                onItemClick = { restaurantId, itemId ->
                    navController.navigate(
                        Screen.ItemDetail.createRoute(
                            restaurantId,
                            itemId
                        )
                    )
                },
                onCartClick = { navController.navigate(Screen.Cart.route) }
            )
        }

        composable(
            route = Screen.ItemDetail.route,
            arguments = listOf(
                navArgument("restaurantId") { type = NavType.IntType },
                navArgument("itemId") { type = NavType.IntType }
            )
        ) {
            ItemDetailScreen(
                onBack = { navController.popBackStack() },
                onViewCart = { navController.navigate(Screen.Cart.route) }
            )
        }

        composable(Screen.Cart.route) {
            CartScreen(
                onBack = { navController.popBackStack() },
                onOrderPlaced = {
                    navController.navigate(Screen.OrderConfirmation.route) {
                        popUpTo(Screen.Cart.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Screen.OrderConfirmation.route) {
            OrderConfirmationScreen(
                onDone = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}