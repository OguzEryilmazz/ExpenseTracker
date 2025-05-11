package com.example.expensetracker.room

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.expensetracker.data.entity.Expenses

@Dao
interface ExpensesDao {

    @Insert
     fun insertExpense(expense: Expenses)

    @Query("SELECT * FROM expenses ORDER BY expenses_id DESC")
    fun getAllExpenses(): LiveData<List<Expenses>>

    @Delete
    fun deleteExpense(expense: Expenses)

    @Update
     fun updateExpense(expense: Expenses)
}

