package com.example.expensetracker.viewmodel.Factory



import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.expensetracker.data.model.CurrencyDataStore
import com.example.expensetracker.viewmodel.SplashViewModel

class SplashViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val dataStore = CurrencyDataStore(context)
        return SplashViewModel(dataStore) as T
    }
}
