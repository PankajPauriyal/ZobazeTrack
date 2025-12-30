package com.example.zobazetrack.ui.theme.navogation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.zobazetrack.viewmodel.ExpenseViewModel

@Composable
fun ExpenseListScreen(navController: NavHostController, viewModel: ExpenseViewModel) {
    Text(text = "Expense List Screen")
}
