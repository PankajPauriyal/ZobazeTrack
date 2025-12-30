package com.example.zobazetrack.repository

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.zobazetrack.data.ExpenseDao
import com.example.zobazetrack.model.Expense
import com.example.zobazetrack.model.CategoryTotal
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import java.time.ZoneId

class ExpenseRepository(private val dao: ExpenseDao) {

    suspend fun insert(expense: Expense) = dao.insert(expense)
    suspend fun delete(expense: Expense) = dao.delete(expense)
    suspend fun update(expense: Expense) = dao.update(expense)

    fun getAllExpenses(): Flow<List<Expense>> = dao.getAllExpenses()

    @RequiresApi(Build.VERSION_CODES.O)
    fun getTotalSpentToday(): Flow<Double?> {
        val todayStart = LocalDate.now()
            .atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        val tomorrowStart = LocalDate.now().plusDays(1)
            .atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        return dao.getTotalSpentToday(todayStart, tomorrowStart)
    }

    fun getCategoryTotals(): Flow<List<CategoryTotal>> = dao.getCategoryTotals()
}
