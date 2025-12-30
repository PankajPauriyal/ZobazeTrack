package com.example.zobazetrack.ui.theme.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.zobazetrack.viewmodel.ExpenseViewModel
import com.example.zobazetrack.ui.theme.screens.ExpenseEntryScreen
import com.example.zobazetrack.ui.theme.screens.ExpenseListScreen
import com.example.zobazetrack.ui.theme.screens.ExpenseReportScreen
import com.example.zobazetrack.ui.theme.screens.EditExpenseScreen
import com.example.zobazetrack.ui.theme.screens.HomeScreen

// All App Routes
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Entry : Screen("entry")
    object List : Screen("list")
    object Report : Screen("report")
    object Edit : Screen("edit/{expenseId}") {
        fun createRoute(expenseId: Int) = "edit/$expenseId"
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: ExpenseViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController, viewModel)
        }
        composable(Screen.Entry.route) {
            ExpenseEntryScreen(navController, viewModel)
        }
        composable(Screen.List.route) {
            ExpenseListScreen(navController, viewModel)
        }
        composable(Screen.Report.route) {
            ExpenseReportScreen(navController, viewModel)
        }
        composable(
            route = Screen.Edit.route,
            arguments = listOf(navArgument("expenseId") { defaultValue = "0" })
        ) { backStackEntry ->
            val expenseId =
                backStackEntry.arguments?.getString("expenseId")?.toIntOrNull() ?: 0
            EditExpenseScreen(navController, viewModel, expenseId)
        }
    }
}
