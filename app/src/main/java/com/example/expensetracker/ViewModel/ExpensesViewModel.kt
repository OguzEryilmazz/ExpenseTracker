package com.example.expensetracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.data.entity.Expenses
import com.example.expensetracker.room.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ExpensesViewModel(application: Application) : AndroidViewModel(application) {
    private val expensesDao = AppDatabase.invoke(application).expensesDao()

    val allExpenses: LiveData<List<Expenses>> = expensesDao.getAllExpenses()

    fun insertExpense(expense: Expenses) {
        viewModelScope.launch(Dispatchers.IO) {
            expensesDao.insertExpense(expense)
        }
    }
    fun deleteExpense(expense: Expenses) {
        viewModelScope.launch(Dispatchers.IO) {
            expensesDao.deleteExpense(expense)
        }
    }
}
