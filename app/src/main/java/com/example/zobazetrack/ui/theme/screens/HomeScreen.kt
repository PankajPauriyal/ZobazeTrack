package com.example.zobazetrack.ui.theme.screens

import android.content.Context
import android.graphics.Color
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import com.example.zobazetrack.ui.theme.navigation.Screen
import com.example.zobazetrack.viewmodel.ExpenseViewModel
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController, viewModel: ExpenseViewModel) {
    val totalSpentToday by viewModel.totalSpentToday.collectAsState(initial = 0.0)
    val categoryTotals by viewModel.categoryTotals.collectAsState()
    val expenses by viewModel.expenses.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Dashboard") }) },

        // ✅ BottomBar for buttons
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { navController.navigate(Screen.Entry.route) },
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 8.dp, horizontal = 8.dp) // 👈 compact button
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add", modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Add Expense", style = MaterialTheme.typography.labelMedium) // 👈 chhota text
                }

                Button(
                    onClick = { navController.navigate(Screen.Report.route) },
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 8.dp, horizontal = 8.dp)
                ) {
                    Icon(Icons.Default.PieChart, contentDescription = "Report", modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("View Report", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            // ✅ Today's Spend Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Text(
                    text = "Today’s Spend: ₹$totalSpentToday",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ✅ Mini Pie Chart
            if (categoryTotals.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    AndroidView(
                        factory = { context: Context ->
                            PieChart(context).apply {
                                setUsePercentValues(false)
                                isDrawHoleEnabled = true
                                setEntryLabelColor(Color.BLACK)
                                setEntryLabelTextSize(10f)
                                legend.isEnabled = false
                            }
                        },
                        update = { pieChart ->
                            val entries = categoryTotals.map {
                                PieEntry(it.total.toFloat(), it.category)
                            }
                            val dataSet = PieDataSet(entries, "").apply {
                                colors = listOf(
                                    Color.RED,
                                    Color.BLUE,
                                    Color.GREEN,
                                    Color.MAGENTA,
                                    Color.CYAN,
                                    Color.YELLOW
                                )
                                valueTextSize = 10f
                                valueTextColor = Color.WHITE
                            }
                            pieChart.data = PieData(dataSet)
                            pieChart.invalidate()
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // ✅ Last 5 Expenses
            Text(
                "Recent Expenses",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ✅ Scrollable list
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(expenses.take(5)) { expense ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(expense.title)
                            Text("₹${expense.amount}")
                        }
                    }
                }
            }
        }
    }
}
