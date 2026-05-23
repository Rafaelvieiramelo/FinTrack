package com.rafael.fintrack.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafael.fintrack.domain.model.Category
import com.rafael.fintrack.domain.model.Transaction
import com.rafael.fintrack.domain.model.TransactionType
import com.rafael.fintrack.domain.repository.TransactionRepository
import com.rafael.fintrack.domain.usecase.AddTransactionUseCase
import com.rafael.fintrack.domain.usecase.GetSummaryUseCase
import com.rafael.fintrack.domain.usecase.GetTransactionsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate

class FinTrackViewModel(
    private val repository: TransactionRepository,
    private val currentMonth: Int,
    private val currentYear: Int,
    private val currentDay: Int
) : ViewModel() {

    private val getTransactions = GetTransactionsUseCase(repository)
    private val addTransaction = AddTransactionUseCase(repository)
    private val getSummary = GetSummaryUseCase(repository)

    private val _uiState = MutableStateFlow(FinTrackUiState())
    val uiState: StateFlow<FinTrackUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val transactions = getTransactions(currentMonth, currentYear)
                val summary = getSummary(currentMonth, currentYear)
                _uiState.value = FinTrackUiState(
                    transactions = transactions,
                    summary = summary,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false, error = e.message)
            }
        }
    }

    fun addTransaction(
        title: String,
        amount: Double,
        type: TransactionType,
        category: Category,
        note: String? = null
    ) {
        viewModelScope.launch {
            try {
                val transaction = Transaction(
                    id = generateId(),
                    title = title,
                    amount = amount,
                    type = type,
                    category = category,
                    date = LocalDate(currentYear, currentMonth, currentDay),
                    note = note
                )
                addTransaction(transaction)
                loadData()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun deleteTransaction(id: String) {
        viewModelScope.launch {
            repository.delete(id)
            loadData()
        }
    }

    private fun generateId(): String = (0..Long.MAX_VALUE).random().toString()
}