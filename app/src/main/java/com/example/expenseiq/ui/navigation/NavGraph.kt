package com.example.expenseiq.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.expenseiq.ui.screens.AddEditExpenseScreen
import com.example.expenseiq.ui.screens.HomeScreen
import com.example.expenseiq.ui.screens.SummaryScreen
object Routes {
    const val HOME = "home"
    const val ADD_EXPENSE = "add_expense"
    const val EDIT_EXPENSE = "edit_expense/{expenseId}"
    const val SUMMARY = "summary"
    fun editExpense(id: Int) = "edit_expense/$id"
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onAddClick = {
                    navController.navigate(Routes.ADD_EXPENSE)
                },
                onExpenseClick = { expenseId ->
                    navController.navigate(Routes.editExpense(expenseId))
                },
                onSummaryClick = {
                    navController.navigate(Routes.SUMMARY)
                }
            )
        }

        composable(Routes.ADD_EXPENSE) {
            AddEditExpenseScreen(
                expenseId = null,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.EDIT_EXPENSE,
            arguments = listOf(
                navArgument("expenseId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val expenseId = backStackEntry.arguments?.getInt("expenseId")
            AddEditExpenseScreen(
                expenseId = expenseId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.SUMMARY) {
            SummaryScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}