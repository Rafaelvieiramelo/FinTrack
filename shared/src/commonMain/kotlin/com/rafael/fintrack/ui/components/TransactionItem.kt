package com.rafael.fintrack.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rafael.fintrack.domain.model.Transaction
import com.rafael.fintrack.domain.model.TransactionType

@Composable
fun TransactionItem(
    transaction: Transaction,
    onDelete: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = transaction.category.label, fontSize = 12.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(text = transaction.title, fontWeight = FontWeight.Medium)
                    Text(text = transaction.date.toString(), fontSize = 12.sp, color = Color.Gray)
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                val prefix = if (transaction.type == TransactionType.INCOME) "+" else "-"
                Text(
                    text = "$prefix ${transaction.amount.toBRL()}",
                    color = if (transaction.type == TransactionType.INCOME) Color(0xFF2E7D32) else Color(0xFFC62828)
                )
                IconButton(onClick = { onDelete(transaction.id) }) {
                    Icon(Icons.Default.Delete, contentDescription = "Deletar", tint = Color.Gray)
                }
            }
        }
    }
}