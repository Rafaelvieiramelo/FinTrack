package com.rafael.fintrack.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rafael.fintrack.isWeb
import com.rafael.fintrack.presentation.FinTrackViewModel
import com.rafael.fintrack.ui.components.SummaryCard
import com.rafael.fintrack.ui.components.TransactionItem
import com.rafael.fintrack.ui.components.TransactionTable

@Composable
fun DashboardScreen(
    viewModel: FinTrackViewModel,
    onAddClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Text(text = "+", style = MaterialTheme.typography.titleLarge)
            }
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
                item {
                    Text(
                        text = "FinTrack",
                        fontSize = 24.sp,
                        modifier = Modifier.padding(16.dp)
                    )
                }
                item {
                    uiState.summary?.let { summary ->
                        SummaryCard(
                            totalIncome = summary.totalIncome,
                            totalExpense = summary.totalExpense,
                            balance = summary.balance
                        )
                    }
                }
                item {
                    Text(
                        text = "Transações",
                        fontSize = 16.sp,
                        modifier = Modifier.padding(16.dp)
                    )
                }
                if (uiState.transactions.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text(text = "Nenhuma transação este mês", color = androidx.compose.ui.graphics.Color.Gray)
                        }
                    }
                } else {
                    item {
                        if (isWeb()) {
                            TransactionTable(
                                transactions = uiState.transactions,
                                onDelete = { viewModel.deleteTransaction(it) }
                            )
                        } else {
                            Column {
                                uiState.transactions.forEach { transaction ->
                                    TransactionItem(
                                        transaction = transaction,
                                        onDelete = { viewModel.deleteTransaction(it) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}