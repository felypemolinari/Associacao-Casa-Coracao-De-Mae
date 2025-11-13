package com.example.associacaocasacoracaodemae.ui.screens.product

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.associacaocasacoracao_deMae.ui.components.MainTopAppBar
import com.example.associacaocasacoracaodemae.ui.components.ProductBottomBar
import com.example.associacaocasacoracaodemae.ui.components.SizeSelector
import com.example.associacaocasacoracaodemae.ui.navigation.ScreenRoutes
import com.example.associacaocasacoracaodemae.ui.theme.AssociacaoCasaCoracaoDeMaeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(navController: NavController) {
    Scaffold(
        topBar = {
            // 1. Reutilizamos a TopAppBar
            MainTopAppBar(
                onCartClick = {
                    navController.navigate(ScreenRoutes.Cart.route)
                }
            )
        },
        bottomBar = {
            // 2. Usamos a nova barra inferior
            ProductBottomBar(
                onBuyClick = {
                    // Lógica para adicionar ao carrinho
                    // e depois navegar para o carrinho
                    navController.navigate(ScreenRoutes.Cart.route)
                }
            )
        },
        containerColor = Color.White // Fundo da tela
    ) { paddingValues ->
        // 3. Conteúdo da tela
        // Usamos uma Column rolável para o conteúdo
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Padding do Scaffold (que já desconta a top e bottom bar)
                .verticalScroll(rememberScrollState()) // Permite rolar a tela
                .padding(horizontal = 24.dp, vertical = 16.dp), // Nosso padding
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp) // Espaço entre os itens
        ) {

            // Imagem do Produto (Placeholder)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp) // Altura grande para a imagem
                    .background(Color(0xFFF0F0F0), RoundedCornerShape(16.dp))
            ) {
                // Aqui você usaria uma biblioteca como 'Coil' para carregar a imagem
                // Ex: AsyncImage(model = "url_da_imagem", ...)
            }

            // Título e Descrição
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Produto",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Descrição do Produto",
                    fontSize = 18.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }

            // Seletor de Tamanho
            SizeSelector(
                sizes = listOf("P", "M", "G", "GG"),
                defaultSelected = "M" // 'M' vem selecionado, como no design
            )

            // Adiciona um espaço extra no final para não colar na barra inferior
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun ProductScreenPreview() {
    AssociacaoCasaCoracaoDeMaeTheme {
        ProductScreen(navController = rememberNavController())
    }
}