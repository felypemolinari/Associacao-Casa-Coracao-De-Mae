package com.example.associacaocasacoracaodemae.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.associacaocasacoracaodemae.ui.theme.AssociacaoCasaCoracaoDeMaeTheme

@Composable
fun ProductBottomBar(
    onBuyClick: () -> Unit
) {
    // Estado para armazenar a quantidade
    var quantity by remember { mutableStateOf("1") }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFF1A3A6B), // Cor azul escura
        // Bordas arredondadas apenas no topo
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        shadowElevation = 8.dp // Sombra para destacar
    ) {
        Column(
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Linha da Quantidade
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Qtd",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.width(12.dp))

                // Campo de texto simples para a quantidade
                BasicTextField(
                    value = quantity,
                    onValueChange = { newValue ->
                        // Permite apenas números
                        if (newValue.all { it.isDigit() }) {
                            quantity = newValue
                        }
                    },
                    modifier = Modifier
                        .width(60.dp)
                        .background(Color.White, RoundedCornerShape(8.dp))
                        .padding(vertical = 8.dp, horizontal = 12.dp),
                    textStyle = TextStyle(
                        textAlign = TextAlign.Center,
                        fontSize = 16.sp,
                        color = Color.Black
                    ),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }

            // Botão Comprar
            Button(
                onClick = onBuyClick,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White, // Fundo branco
                    contentColor = Color(0xFF1A3A6B) // Texto azul escuro
                )
            ) {
                Text("Comprar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductBottomBarPreview() {
    AssociacaoCasaCoracaoDeMaeTheme {
        ProductBottomBar(onBuyClick = {})
    }
}