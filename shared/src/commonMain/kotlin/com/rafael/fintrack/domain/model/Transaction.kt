package com.rafael.fintrack.domain.model

import kotlinx.datetime.LocalDate

data class Transaction(
    val id: String,
    val title: String,
    val amount: Double,
    val type: TransactionType,
    val category: Category,
    val date: LocalDate,
    val note: String? = null
)

enum class TransactionType {
    INCOME,
    EXPENSE
}