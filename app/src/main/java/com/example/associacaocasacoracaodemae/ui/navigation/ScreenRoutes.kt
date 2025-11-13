package com.example.associacaocasacoracaodemae.ui.navigation

sealed class ScreenRoutes(val route: String) {
    object Login : ScreenRoutes("login_screen")
    object Home : ScreenRoutes("home_screen")
    object Product : ScreenRoutes("product_screen") // Você pode passar um ID, ex: "product_screen/{productId}"
    object Cart : ScreenRoutes("cart_screen")
}