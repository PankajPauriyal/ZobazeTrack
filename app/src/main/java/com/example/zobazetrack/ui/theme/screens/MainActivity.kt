package com.example.zobazetrack.ui.theme.screens

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.zobazetrack.data.ExpenseDatabase
import com.example.zobazetrack.repository.ExpenseRepository
import com.example.zobazetrack.ui.theme.ZobazeTrackTheme
import com.example.zobazetrack.viewmodel.ExpenseViewModel
import com.example.zobazetrack.viewmodel.ExpenseViewModelFactory

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // ✅ Database + Repository init
        val database = ExpenseDatabase.getDatabase(this)
        val repository = ExpenseRepository(database.expenseDao())

        // ✅ ViewModel init
        val expenseViewModel: ExpenseViewModel = ViewModelProvider(
            this,
            ExpenseViewModelFactory(repository)
        )[ExpenseViewModel::class.java]

        setContent {
            ZobazeTrackTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(viewModel = expenseViewModel)
                }
            }
        }
    }
}
