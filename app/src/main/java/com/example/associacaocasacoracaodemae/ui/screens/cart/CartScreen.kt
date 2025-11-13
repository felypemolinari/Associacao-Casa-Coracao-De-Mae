package com.example.associacaocasacoracaodemae.ui.screens.cart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.associacaocasacoracaodemae.ui.components.CartBottomBar
import com.example.associacaocasacoracaodemae.ui.components.CartItem
import com.example.associacaocasacoracao_deMae.ui.components.MainTopAppBar
import com.example.associacaocasacoracaodemae.ui.theme.AssociacaoCasaCoracaoDeMaeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(navController: NavController) {
    Scaffold(
        topBar = {
            // 1. Reutilizamos a TopAppBar
            MainTopAppBar(
                onCartClick = {
                    // Já estamos no carrinho, então não faz nada
                }
            )
        },
        bottomBar = {
            // 2. Usamos a nova barra inferior
            CartBottomBar(
                totalPrice = "R$ 123,45", // Exemplo de preço total
                onConfirmClick = {
                    // Lógica para finalizar a compra
                }
            )
        },
        containerColor = Color.White
    ) { paddingValues ->

        // 3. Conteúdo principal com a lista
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Padding do Scaffold
                .padding(horizontal = 16.dp) // Nosso padding
        ) {

            // Título "Carrinho"
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Carrinho",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Lista de Itens (simulando 4 itens)
            items(4) { index ->
                CartItem(
                    productName = "Produto ${index + 1}",
                    productPrice = "R$ ${ (index + 1) * 10},00"
                )
                Divider(color = Color.LightGray, thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun CartScreenPreview() {
    AssociacaoCasaCoracaoDeMaeTheme {
        CartScreen(navController = rememberNavController())
    }
}