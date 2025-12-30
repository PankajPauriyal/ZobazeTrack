package com.example.zobazetrack.ui.theme.screens

import android.content.Context
import android.graphics.Color
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import com.example.zobazetrack.viewmodel.ExpenseViewModel
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.Legend
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseReportScreen(navController: NavHostController, viewModel: ExpenseViewModel) {
    val categoryTotals by viewModel.categoryTotals.collectAsState()

    val categoryColors = mapOf(
        "Food" to Color.RED,
        "Transport" to Color.BLUE,
        "Shopping" to Color.GREEN,
        "Other" to Color.YELLOW
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expense Report") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (categoryTotals.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "No data available",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    "Category-wise Expenses",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(16.dp))

                // ✅ Pie chart card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    AndroidView(
                        factory = { context: Context ->
                            PieChart(context).apply {
                                setUsePercentValues(false)
                                isDrawHoleEnabled = true
                                setEntryLabelColor(Color.BLACK)
                                setEntryLabelTextSize(12f)

                                legend.orientation = Legend.LegendOrientation.HORIZONTAL
                                legend.verticalAlignment = Legend.LegendVerticalAlignment.BOTTOM
                                legend.horizontalAlignment = Legend.LegendHorizontalAlignment.CENTER
                                legend.isWordWrapEnabled = true
                                legend.textSize = 12f
                            }
                        },
                        update = { pieChart ->
                            val entries = categoryTotals.map {
                                PieEntry(it.total.toFloat(), it.category)
                            }

                            val dataSet = PieDataSet(entries, "Expenses").apply {
                                // ✅ assign consistent colors
                                colors = categoryTotals.map {
                                    categoryColors[it.category] ?: Color.MAGENTA
                                }
                                valueTextSize = 12f
                                valueTextColor = Color.WHITE
                            }

                            pieChart.data = PieData(dataSet)
                            pieChart.invalidate()
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ✅ Scrollable category summary list with same colors
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(items = categoryTotals) { item ->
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
                                Text(
                                    item.category,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = androidx.compose.ui.graphics.Color(
                                        categoryColors[item.category] ?: Color.MAGENTA
                                    )
                                )
                                Text(
                                    "₹${item.total}",
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
