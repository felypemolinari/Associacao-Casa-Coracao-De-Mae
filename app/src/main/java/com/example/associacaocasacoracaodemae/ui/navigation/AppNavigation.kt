package com.example.associacaocasacoracaodemae.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.associacaocasacoracaodemae.ui.screens.cart.CartScreen
import com.example.associacaocasacoracaodemae.ui.screens.home.HomeScreen
import com.example.associacaocasacoracaodemae.ui.screens.login.LoginScreen
import com.example.associacaocasacoracaodemae.ui.screens.product.ProductScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ScreenRoutes.Login.route // A tela inicial é o Login
    ) {
        // Rota para a Tela de Login
        composable(ScreenRoutes.Login.route) {
            LoginScreen(navController = navController)
        }

        // Rota para a Tela Home
        composable(ScreenRoutes.Home.route) {
            HomeScreen(navController = navController)
        }

        // Rota para a Tela de Produto
        composable(ScreenRoutes.Product.route) {
            ProductScreen(navController = navController)
        }

        // Rota para a Tela do Carrinho
        composable(ScreenRoutes.Cart.route) {
            CartScreen(navController = navController)
        }
    }
}