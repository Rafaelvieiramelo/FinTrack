package com.rafael.fintrack.domain.usecase

import com.rafael.fintrack.domain.model.Transaction
import com.rafael.fintrack.domain.repository.TransactionRepository

class GetTransactionsUseCase(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(month: Int, year: Int): List<Transaction> {
        return repository.getByMonth(month, year)
            .sortedByDescending { it.date }
    }
}