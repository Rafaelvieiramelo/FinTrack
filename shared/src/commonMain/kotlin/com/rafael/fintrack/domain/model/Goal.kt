package com.rafael.fintrack.domain.model

data class Goal(
    val id: String,
    val category: Category,
    val limitAmount: Double,
    val month: Int,
    val year: Int
)