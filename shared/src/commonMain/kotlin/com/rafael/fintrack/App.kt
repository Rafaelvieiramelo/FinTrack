package com.rafael.fintrack

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.rafael.fintrack.data.InMemoryTransactionRepository
import com.rafael.fintrack.presentation.FinTrackViewModel
import com.rafael.fintrack.ui.screen.AddTransactionScreen
import com.rafael.fintrack.ui.screen.DashboardScreen

enum class Screen {
    DASHBOARD,
    ADD_TRANSACTION
}

@Composable
fun App(
    month: Int = 5,
    year: Int = 2026,
    day: Int = 22
) {
    val repository = remember { InMemoryTransactionRepository() }
    val viewModel = remember { FinTrackViewModel(repository, month, year, day) }
    var currentScreen by remember { mutableStateOf(Screen.DASHBOARD) }

    MaterialTheme {
        when (currentScreen) {
            Screen.DASHBOARD -> DashboardScreen(
                viewModel = viewModel,
                onAddClick = { currentScreen = Screen.ADD_TRANSACTION }
            )
            Screen.ADD_TRANSACTION -> AddTransactionScreen(
                viewModel = viewModel,
                onBack = { currentScreen = Screen.DASHBOARD }
            )
        }
    }
}