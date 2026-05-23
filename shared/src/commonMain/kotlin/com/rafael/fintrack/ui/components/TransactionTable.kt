package com.rafael.fintrack.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rafael.fintrack.domain.model.Transaction
import com.rafael.fintrack.domain.model.TransactionType

@Composable
fun TransactionTable(
    transactions: List<Transaction>,
    onDelete: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Data",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.width(80.dp)
                )
                Text(
                    text = "Categoria",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.width(100.dp)
                )
                Text(
                    text = "Título",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "Valor",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.width(110.dp)
                )
                Spacer(modifier = Modifier.width(40.dp))
            }

            HorizontalDivider()

            // Rows
            transactions.forEachIndexed { index, transaction ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (index % 2 == 0) Color.Transparent
                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                        )
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Data
                    Text(
                        text = transaction.date.toString(),
                        fontSize = 12.sp,
                        color = Color.Gray,
                        modifier = Modifier.width(80.dp),
                        maxLines = 1
                    )

                    // Categoria
                    Text(
                        text = transaction.category.label,
                        fontSize = 12.sp,
                        color = Color.Gray,
                        modifier = Modifier.width(100.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    // Título
                    Text(
                        text = transaction.title,
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    // Valor
                    val prefix = if (transaction.type == TransactionType.INCOME) "+" else "-"
                    Text(
                        text = "$prefix ${transaction.amount.toBRL()}",
                        color = if (transaction.type == TransactionType.INCOME)
                            Color(0xFF2E7D32) else Color(0xFFC62828),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        modifier = Modifier.width(110.dp)
                    )

                    // Deletar
                    TextButton(
                        onClick = { onDelete(transaction.id) },
                        modifier = Modifier.width(40.dp),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text("X", fontSize = 12.sp, color = Color.Gray)
                    }
                }

                if (index < transactions.size - 1) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                }
            }
        }
    }
}