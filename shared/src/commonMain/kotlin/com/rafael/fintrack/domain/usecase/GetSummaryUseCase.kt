package com.rafael.fintrack.domain.usecase

import com.rafael.fintrack.domain.model.Category
import com.rafael.fintrack.domain.model.TransactionType
import com.rafael.fintrack.domain.repository.TransactionRepository

data class MonthlySummary(
    val totalIncome: Double,
    val totalExpense: Double,
    val balance: Double,
    val expenseByCategory: Map<Category, Double>
)

class GetSummaryUseCase(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(month: Int, year: Int): MonthlySummary {
        val transactions = repository.getByMonth(month, year)

        val income = transactions
            .filter { it.type == TransactionType.INCOME }
            .sumOf { it.amount }

        val expense = transactions
            .filter { it.type == TransactionType.EXPENSE }
            .sumOf { it.amount }

        val byCategory = transactions
            .filter { it.type == TransactionType.EXPENSE }
            .groupBy { it.category }
            .mapValues { (_, list) -> list.sumOf { it.amount } }

        return MonthlySummary(
            totalIncome = income,
            totalExpense = expense,
            balance = income - expense,
            expenseByCategory = byCategory
        )
    }
}