package com.example.expenseiq.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// 💡 @Entity tells Room this is a database table named "expenses"
@Entity(tableName = "expenses")
data class ExpenseEntity(

    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,

    val title: String,
    val amount: Double,
    val category: String,
    val date: Long,
    val note: String = ""
)