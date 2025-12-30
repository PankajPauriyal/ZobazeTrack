package com.example.zobazetrack.ui.theme.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

// Bottom navigation item model
data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

//  Bottom nav items list
val bottomNavScreens = listOf(
    BottomNavItem(
        route = Screen.List.route,
        title = "Expenses",
        icon = Icons.Default.List
    ),
    BottomNavItem(
        route = Screen.Entry.route,
        title = "Add",
        icon = Icons.Default.Add
    ),
    BottomNavItem(
        route = Screen.Report.route,
        title = "Report",
        icon = Icons.Default.BarChart
    )
)
