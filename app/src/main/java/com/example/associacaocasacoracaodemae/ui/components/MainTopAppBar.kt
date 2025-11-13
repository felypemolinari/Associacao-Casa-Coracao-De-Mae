package com.example.associacaocasacoracao_deMae.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.associacaocasacoracaodemae.R
import com.example.associacaocasacoracaodemae.ui.theme.AssociacaoCasaCoracaoDeMaeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopAppBar(
    onCartClick: () -> Unit // Lambda para lidar com o clique no carrinho
) {
    TopAppBar(
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween // Alinha o logo e o carrinho nas pontas
            ) {
                // Logo da Associação
//                Image(
//                    painter = painterResource(id = R.drawable.logo), // Seu logo em res/drawable
//                    contentDescription = "Logo",
//                    modifier = Modifier.size(40.dp) // Ajuste o tamanho conforme necessário
//                )

                // Ícone do Carrinho de Compras
                Icon(
                    imageVector = Icons.Filled.ShoppingCart,
                    contentDescription = "Carrinho de Compras",
                    modifier = Modifier
                        .size(30.dp)
                        .clickable { onCartClick() }, // Chama a lambda quando clicado
                    tint = Color.Black // Cor do ícone
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White // Fundo branco como no seu design
        ),
        modifier = Modifier.padding(horizontal = 8.dp) // Adiciona um padding horizontal à barra
    )
}

@Preview(showBackground = true)
@Composable
fun MainTopAppBarPreview() {
    AssociacaoCasaCoracaoDeMaeTheme {
        MainTopAppBar(onCartClick = {})
    }
}



annotation class MainTopAppBar
