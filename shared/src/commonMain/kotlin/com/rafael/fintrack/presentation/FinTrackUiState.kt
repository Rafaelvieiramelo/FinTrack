package com.rafael.fintrack.presentation

import com.rafael.fintrack.domain.model.Transaction
import com.rafael.fintrack.domain.usecase.MonthlySummary

data class FinTrackUiState(
    val transactions: List<Transaction> = emptyList(),
    val summary: MonthlySummary? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)