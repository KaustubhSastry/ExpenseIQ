package com.example.expenseiq.data.repository

import androidx.room.Delete
import androidx.room.Update
import com.example.expenseiq.data.local.CategoryTotal
import com.example.expenseiq.data.local.ExpenseDao
import com.example.expenseiq.data.local.ExpenseEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExpenseRepository @Inject constructor(
    private val dao: ExpenseDao
) {

    fun getAllExpenses(): Flow<List<ExpenseEntity>> =
        dao.getAllExpenses()

    fun getExpensesByCategory(category: String): Flow<List<ExpenseEntity>> =
        dao.getExpensesByCategory(category)

    fun getExpensesByDateRange(startDate: Long,endDate: Long): Flow<List<ExpenseEntity>> =
        dao.getExpensesByDateRange(startDate,endDate)

    fun getCategoryTotals(): Flow<List<CategoryTotal>> =
        dao.getCategoryTotals()

    fun getMonthlyTotal(startDate: Long,endDate: Long): Flow<Double?> =
        dao.getMonthlyTotal(startDate,endDate)

    suspend fun getExpenseById(id: Int): ExpenseEntity? =
        dao.getExpenseById(id)

    suspend fun insertExpense(expense: ExpenseEntity) =
        dao.insertExpense(expense)

    suspend fun updateExpense(expense: ExpenseEntity) =
        dao.updateExpense(expense)

    suspend fun deleteExpense(expense: ExpenseEntity) =
        dao.deleteExpense(expense)

}