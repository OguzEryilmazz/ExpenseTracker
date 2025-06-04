package com.example.expensetracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.data.entity.Goals
import com.example.expensetracker.room.AppDatabase
import com.example.expensetracker.room.GoalsDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GoalsViewModel(application: Application) : AndroidViewModel(application) {
    private val goalsDao: GoalsDao = AppDatabase.invoke(application).goalsDao()

    // LiveData kullanarak verileri gözlemleyebiliriz
    val allGoals: LiveData<List<Goals>> = goalsDao.getAllGoals()

    val totalGoalsPrice: LiveData<Int> = goalsDao.getTotalGoalsPrice()

    fun insertGoal(goals: Goals) {
        viewModelScope.launch(Dispatchers.IO) {
            goalsDao.insertGoals(goals)  // Veriyi kaydediyoruz
        }
    }

    fun deleteGoal(goals: Goals) {
        viewModelScope.launch(Dispatchers.IO) {
            goalsDao.deleteGoals(goals)  // Veriyi siliyoruz
        }
    }

    fun updateGoal(goal: Goals) {
        viewModelScope.launch(Dispatchers.IO) {
            goalsDao.updateGoal(goal)
        }
    }

}

