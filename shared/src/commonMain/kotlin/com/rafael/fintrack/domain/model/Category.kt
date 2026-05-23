package com.rafael.fintrack.domain.model

enum class Category(val label: String, val emoji: String) {
    FOOD("Alimentação", "Food"),
    TRANSPORT("Transporte", "Transport"),
    HEALTH("Saúde", "Health"),
    EDUCATION("Educação", "Education"),
    ENTERTAINMENT("Lazer", "Fun"),
    SALARY("Salário", "Salary"),
    OTHER("Outros", "Other")
}