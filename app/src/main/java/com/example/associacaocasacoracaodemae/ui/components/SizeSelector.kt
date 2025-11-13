package com.example.associacaocasacoracaodemae.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.associacaocasacoracaodemae.ui.theme.AssociacaoCasaCoracaoDeMaeTheme

@Composable
fun SizeSelector(
    sizes: List<String>,
    defaultSelected: String,
    modifier: Modifier = Modifier
) {
    // 'remember' armazena o estado do tamanho selecionado
    var selectedSize by remember { mutableStateOf(defaultSelected) }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly // Espaça os botões
    ) {
        sizes.forEach { size ->
            SizeButton(
                text = size,
                isSelected = (size == selectedSize),
                onClick = { selectedSize = size }
            )
        }
    }
}

@Composable
private fun SizeButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val darkBlue = Color(0xFF1A3A6B)
    val redBorder = Color(0xFFC70039) // Cor do seu logo/login

    Button(
        onClick = onClick,
        modifier = Modifier.size(60.dp), // Botões com tamanho fixo
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            // Cor de fundo: azul se selecionado, branco se não
            containerColor = if (isSelected) darkBlue else Color.White,
            // Cor do texto: branco se selecionado, preto se não
            contentColor = if (isSelected) Color.White else Color.Black
        ),
        // Borda: vermelha se não selecionado
        border = if (!isSelected) BorderStroke(2.dp, redBorder) else null,
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
    ) {
        Text(text = text, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun SizeSelectorPreview() {
    AssociacaoCasaCoracaoDeMaeTheme {
        SizeSelector(
            sizes = listOf("P", "M", "G", "GG"),
            defaultSelected = "M"
        )
    }
}