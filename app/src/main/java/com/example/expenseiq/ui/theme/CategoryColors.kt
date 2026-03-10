package com.example.expenseiq.ui.theme

import androidx.compose.ui.graphics.Color

fun categoryColor(category: String): Color {
    return when (category) {
        "Food"          -> Color(0xFFE57373) // Red
        "Transport"     -> Color(0xFF64B5F6) // Blue
        "Shopping"      -> Color(0xFFBA68C8) // Purple
        "Health"        -> Color(0xFF81C784) // Green
        "Entertainment" -> Color(0xFFFFB74D) // Orange
        "Bills"         -> Color(0xFF4DB6AC) // Teal
        "Other"         -> Color(0xFF90A4AE) // Grey
        else            -> Color(0xFF90A4AE) // Default Grey
    }
}