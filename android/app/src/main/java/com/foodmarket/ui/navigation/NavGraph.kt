package com.foodmarket.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.foodmarket.ui.screens.auth.LoginScreen
import com.foodmarket.ui.screens.auth.RegisterScreen
import com.foodmarket.ui.screens.home.HomeScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                onLoginSuccess = { 
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Register.route) {
            RegisterScreen(
                onNavigateToLogin = { navController.popBackStack() },
                onRegisterSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        
        composable(
            route = Screen.RestaurantDetails.route,
            arguments = listOf(androidx.navigation.navArgument("restaurantId") { type = androidx.navigation.NavType.LongType })
        ) {
            com.foodmarket.ui.screens.restaurant.RestaurantDetailsScreen(navController = navController)
        }
        
        composable(Screen.Cart.route) {
            com.foodmarket.ui.screens.cart.CartScreen(navController = navController)
        }
    }
}
