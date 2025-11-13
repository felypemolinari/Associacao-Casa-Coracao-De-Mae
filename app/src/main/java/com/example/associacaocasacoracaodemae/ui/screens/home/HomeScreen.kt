package com.example.associacaocasacoracaodemae.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.associacaocasacoracao_deMae.ui.components.MainTopAppBar
import com.example.associacaocasacoracaodemae.ui.components.ProductCard
import com.example.associacaocasacoracaodemae.ui.navigation.ScreenRoutes
import com.example.associacaocasacoracaodemae.ui.theme.AssociacaoCasaCoracaoDeMaeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            MainTopAppBar(
                onCartClick = {
                    navController.navigate(ScreenRoutes.Cart.route) // Navega para o carrinho
                }
            )
        },
        containerColor = Color(0xFFF0F0F0) // Cor de fundo cinza clara para o Scaffold
    ) { paddingValues ->
        // O LazyColumn permite rolagem e é mais eficiente para listas longas
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Aplica o padding do Scaffold
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp) // Espaço entre os itens
        ) {
            // Bloco de Promoção/Divulgação
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp), // Altura maior
                    shape = RoundedCornerShape(12.dp),
                    colors = androidx.compose.material3.CardDefaults.cardColors(
                        containerColor = Color.LightGray // Cor de fundo do card
                    ),
                    elevation = androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Promoção ou Divulgação do Bazar",
                            textAlign = TextAlign.Center,
                            fontSize = 18.sp,
                            color = Color.DarkGray
                        )
                    }
                }
            }

            // Grid de Produtos (usaremos LazyVerticalGrid para o layout de duas colunas)
            item {
                // Aqui simulamos alguns produtos. Em um app real, viriam de uma ViewModel/API.
                val products = listOf(
                    "Produto 1" to "R$ 29,90",
                    "Produto 2" to "R$ 45,50",
                    "Produto 3" to "R$ 15,00",
                    "Produto 4" to "R$ 70,00",
                    "Produto 5" to "R$ 10,00",
                    "Produto 6" to "R$ 33,20",
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2), // Duas colunas
                    modifier = Modifier.fillMaxWidth().heightIn(min = 200.dp, max = 800.dp), // Altura mínima/máxima para o grid
                    horizontalArrangement = Arrangement.spacedBy(16.dp), // Espaço entre os cards
                    verticalArrangement = Arrangement.spacedBy(16.dp), // Espaço entre as linhas
                    contentPadding = PaddingValues(bottom = 16.dp) // Padding inferior para o grid
                ) {
                    items(products.size) { index ->
                        val (name, price) = products[index]

                        // 👇 Linha MODIFICADA
                        ProductCard(
                            productName = name,
                            productPrice = price,
                            onClick = {
                                // Agora sim, estamos navegando!
                                navController.navigate(ScreenRoutes.Product.route)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
fun HomeScreenPreview() {
    AssociacaoCasaCoracaoDeMaeTheme {
        HomeScreen(navController = rememberNavController())
    }
}