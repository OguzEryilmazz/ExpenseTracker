package com.example.expensetracker.room

import androidx.lifecycle.LiveData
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
    fun getAllGoals(): LiveData<List<Goals>>

    @Query("SELECT SUM(goals_price) FROM goals")
    fun getTotalGoalsPrice(): LiveData<Int>

    @Delete
    fun deleteGoals(goals: Goals)

    @Update
    fun updateGoal(goals: Goals)


}
