package com.example.expensetracker.viewmodel


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedCurrencyViewModel : ViewModel() {

    private val _currentCurrencyState = MutableLiveData<Int>(0)
    val currentCurrencyState: LiveData<Int> get() = _currentCurrencyState

    private val _lastTlAmount = MutableLiveData<Int>(0)
    val lastTlAmount: LiveData<Int> = _lastTlAmount

    fun setCurrencyState(state: Int) {
        _currentCurrencyState.value = state
    }

    fun getCurrencyState(): Int {
        return _currentCurrencyState.value ?: 0
    }

    fun setLastAmount(amount: Int) {
        if (_lastTlAmount.value != amount) {
            _lastTlAmount.value = amount
        }
    }

    fun getLastTlAmount(): Int {
        return _lastTlAmount.value ?: 0
    }

}
