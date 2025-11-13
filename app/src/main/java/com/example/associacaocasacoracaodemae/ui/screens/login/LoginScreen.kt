// ui/screens/login/LoginScreen.kt
package com.example.associacaocasacoracaodemae.ui.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.associacaocasacoracaodemae.R // 👈 Importe seu R
import com.example.associacaocasacoracaodemae.ui.navigation.ScreenRoutes
import com.example.associacaocasacoracaodemae.ui.theme.AssociacaoCasaCoracaoDeMaeTheme

@Composable
fun LoginScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Logo
//        Image(
//            painter = painterResource(id = R.drawable.logo), // 👈 Coloque seu logo em res/drawable
//            contentDescription = "Logo",
//            modifier = Modifier.size(150.dp)
//        )

        Spacer(modifier = Modifier.height(16.dp))

        // Texto "Bem Vindo!" (você pode customizar a fonte)
        Text(
            text = "Bem Vindo!",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFC70039) // Cor vermelha similar à da imagem
        )

        Spacer(modifier = Modifier.height(64.dp)) // Espaço maior

        // Botão Login
        Button(
            onClick = {
                // Navega para a Home
                navController.navigate(ScreenRoutes.Home.route) {
                    // Limpa a pilha de navegação para o usuário não voltar ao Login apertando "Voltar"
                    popUpTo(ScreenRoutes.Login.route) { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1A3A6B) // Cor azul escura
            )
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botão Cadastro
        Button(
            onClick = {
                // (Opcional) Navegar para uma tela de cadastro
                // navController.navigate("register_screen")
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1A3A6B) // Cor azul escura
            )
        ) {
            Text("Cadastro")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botão Entrar Sem Conta
        Button(
            onClick = {
                // Navega para a Home
                navController.navigate(ScreenRoutes.Home.route) {
                    popUpTo(ScreenRoutes.Login.route) { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Gray // Cor diferente
            )
        ) {
            Text("Entrar Sem Conta")
        }
    }
}

// Preview para ver no Android Studio
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    AssociacaoCasaCoracaoDeMaeTheme {
        // O preview não conhece o NavController real, então criamos um "falso"
        LoginScreen(navController = rememberNavController())
    }
}