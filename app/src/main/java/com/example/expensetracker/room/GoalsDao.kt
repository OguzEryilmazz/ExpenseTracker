package com.example.expensetracker.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.expensetracker.data.entity.Goals

@Dao
interface GoalsDao {

    @Insert
    fun insertGoals(goals: Goals)

    @Query("SELECT * FROM goals ORDER BY goals_id DESC")
    fun getAllExpenses(): List<Goals>

    @Delete
    fun deleteExpense(goals: Goals)

    @Update
    fun updateExpense(goals: Goals)
}
