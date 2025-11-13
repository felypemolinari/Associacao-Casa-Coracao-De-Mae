package com.example.associacaocasacoracaodemae.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.RemoveCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.associacaocasacoracaodemae.ui.theme.AssociacaoCasaCoracaoDeMaeTheme

@Composable
fun CartItem(
    productName: String = "Produto",
    productPrice: String = "R$ XX,XX"
) {
    // Em um app real, a quantidade viria de uma ViewModel
    var quantity by remember { mutableStateOf(1) }
    val darkBlue = Color(0xFF1A3A6B)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 1. Imagem do Produto (Placeholder)
        Box(
            modifier = Modifier
                .size(90.dp)
                .background(Color(0xFFF0F0F0), RoundedCornerShape(12.dp))
        )

        Spacer(modifier = Modifier.width(16.dp))

        // 2. Nome e Preço
        Column(
            modifier = Modifier.weight(1f), // Ocupa o espaço restante
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = productName,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = productPrice,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        // 3. Seletor de Quantidade
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Botão de Menos
            IconButton(
                onClick = { if (quantity > 1) quantity-- },
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.RemoveCircle,
                    contentDescription = "Remover um",
                    tint = darkBlue
                )
            }

            // Texto da Quantidade
            Text(
                text = "$quantity",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            // Botão de Mais
            IconButton(
                onClick = { quantity++ },
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.AddCircle,
                    contentDescription = "Adicionar um",
                    tint = darkBlue
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CartItemPreview() {
    AssociacaoCasaCoracaoDeMaeTheme {
        CartItem()
    }
}