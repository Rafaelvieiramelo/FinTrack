package com.rafael.fintrack.domain.usecase

import com.rafael.fintrack.domain.model.Transaction
import com.rafael.fintrack.domain.repository.TransactionRepository

class AddTransactionUseCase(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction) {
        require(transaction.title.isNotBlank()) { "Título obrigatório" }
        require(transaction.amount > 0) { "Valor deve ser positivo" }
        repository.add(transaction)
    }
}