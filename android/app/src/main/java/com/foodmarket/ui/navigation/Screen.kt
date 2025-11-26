package com.foodmarket.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object RestaurantDetails : Screen("restaurant/{restaurantId}") {
        fun createRoute(restaurantId: Long) = "restaurant/$restaurantId"
    }
    object Cart : Screen("cart")
    object Profile : Screen("profile")
}
