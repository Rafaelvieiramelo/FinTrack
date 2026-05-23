package com.rafael.fintrack.domain.repository

import com.rafael.fintrack.domain.model.Goal
import com.rafael.fintrack.domain.model.Transaction

interface TransactionRepository {
    suspend fun getAll(): List<Transaction>
    suspend fun getByMonth(month: Int, year: Int): List<Transaction>
    suspend fun add(transaction: Transaction)
    suspend fun delete(id: String)
    suspend fun getGoals(): List<Goal>
    suspend fun addGoal(goal: Goal)
}