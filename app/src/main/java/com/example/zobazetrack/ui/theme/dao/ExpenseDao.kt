package com.example.zobazetrack.data

import androidx.room.*
import com.example.zobazetrack.model.Expense
import com.example.zobazetrack.model.CategoryTotal
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: Expense)

    @Delete
    suspend fun delete(expense: Expense)

    @Update
    suspend fun update(expense: Expense)

    @Query("SELECT * FROM expenses ORDER BY id DESC")
    fun getAllExpenses(): Flow<List<Expense>>

    // ✅ Use range for today's date
    @Query("SELECT SUM(amount) FROM expenses WHERE date >= :todayStart AND date < :tomorrowStart")
    fun getTotalSpentToday(todayStart: Long, tomorrowStart: Long): Flow<Double?>

    @Query("SELECT category, SUM(amount) as total FROM expenses GROUP BY category")
    fun getCategoryTotals(): Flow<List<CategoryTotal>>
}
