package com.rafael.fintrack.data

import com.rafael.fintrack.domain.model.*
import com.rafael.fintrack.domain.repository.TransactionRepository

class InMemoryTransactionRepository : TransactionRepository {

    private val transactions = mutableListOf<Transaction>()
    private val goals = mutableListOf<Goal>()

    override suspend fun getAll(): List<Transaction> = transactions.toList()

    override suspend fun getByMonth(month: Int, year: Int): List<Transaction> =
        transactions.filter {
            it.date.monthNumber == month && it.date.year == year
        }

    override suspend fun add(transaction: Transaction) {
        transactions.add(transaction)
    }

    override suspend fun delete(id: String) {
        transactions.removeAll { it.id == id }
    }

    override suspend fun getGoals(): List<Goal> = goals.toList()

    override suspend fun addGoal(goal: Goal) {
        goals.add(goal)
    }
}