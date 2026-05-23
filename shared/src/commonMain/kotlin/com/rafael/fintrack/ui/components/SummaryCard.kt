package com.rafael.fintrack.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

fun Double.toBRL(): String {
    val cents = (this * 100).roundToInt()
    val reais = cents / 100
    val centavos = cents % 100
    return "R$ $reais,${centavos.toString().padStart(2, '0')}"
}

@Composable
fun SummaryCard(
    totalIncome: Double,
    totalExpense: Double,
    balance: Double,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Resumo do Mês", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(text = "Receitas", fontSize = 12.sp)
                    Text(text = totalIncome.toBRL(), color = Color(0xFF2E7D32), fontWeight = FontWeight.Bold)
                }
                Column {
                    Text(text = "Despesas", fontSize = 12.sp)
                    Text(text = totalExpense.toBRL(), color = Color(0xFFC62828), fontWeight = FontWeight.Bold)
                }
                Column {
                    Text(text = "Saldo", fontSize = 12.sp)
                    Text(
                        text = balance.toBRL(),
                        color = if (balance >= 0) Color(0xFF2E7D32) else Color(0xFFC62828),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}