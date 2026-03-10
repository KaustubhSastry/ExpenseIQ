package com.example.expenseiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expenseiq.data.local.CategoryTotal
import com.example.expenseiq.data.local.ExpenseEntity
import com.example.expenseiq.data.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

data class ExpenseUiState(
    val expenses: List<ExpenseEntity> = emptyList(),
    val categoryTotals: List<CategoryTotal> = emptyList(),
    val monthlyTotal: Double = 0.0,
    val selectedCategory: String = "All",
    val isLoading: Boolean = false
)

@HiltViewModel
class ExpenseViewModel @Inject constructor(
    private val repository: ExpenseRepository
) : ViewModel() {

    val categories = listOf(
        "All", "Food", "Transport", "Shopping",
        "Health", "Entertainment", "Bills", "Other"
    )
    private val _uiState = MutableStateFlow(ExpenseUiState())
    val uiState: StateFlow<ExpenseUiState> = _uiState.asStateFlow()
    private val _selectedCategory = MutableStateFlow("All")

    init {
        loadExpenses()
        loadCategoryTotals()
        loadMonthlyTotal()
    }
    private fun loadExpenses() {
        viewModelScope.launch {
            _selectedCategory.flatMapLatest { category ->
                if (category == "All") {
                    repository.getAllExpenses()
                } else {
                    repository.getExpensesByCategory(category)
                }
            }.collect { expenses ->
                _uiState.update { it.copy(expenses = expenses) }
            }
        }
    }
    private fun loadCategoryTotals() {
        viewModelScope.launch {
            repository.getCategoryTotals().collect { totals ->
                _uiState.update { it.copy(categoryTotals = totals) }
            }
        }
    }
    private fun loadMonthlyTotal() {
        val (start, end) = getCurrentMonthRange()
        viewModelScope.launch {
            repository.getMonthlyTotal(start, end).collect { total ->
                _uiState.update { it.copy(monthlyTotal = total ?: 0.0) }
            }
        }
    }

    fun filterByCategory(category: String) {
        _selectedCategory.value = category
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun addExpense(title: String, amount: Double, category: String, note: String) {
        viewModelScope.launch {
            val expense = ExpenseEntity(
                title = title,
                amount = amount,
                category = category,
                date = System.currentTimeMillis(),
                note = note
            )
            repository.insertExpense(expense)
        }
    }

    fun updateExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            repository.updateExpense(expense)
        }
    }

    fun deleteExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            repository.deleteExpense(expense)
        }
    }
    private fun getCurrentMonthRange(): Pair<Long, Long> {
        val calendar = Calendar.getInstance()

        calendar.set(Calendar.DAY_OF_MONTH, 1)
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        val start = calendar.timeInMillis

        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH))
        calendar.set(Calendar.HOUR_OF_DAY, 23)
        calendar.set(Calendar.MINUTE, 59)
        calendar.set(Calendar.SECOND, 59)
        val end = calendar.timeInMillis

        return Pair(start, end)
    }
}