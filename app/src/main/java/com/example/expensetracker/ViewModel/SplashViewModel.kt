package com.example.expensetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.data.model.RetrofitClient
import com.example.expensetracker.data.model.CurrencyDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SplashViewModel(private val currencyDataStore: CurrencyDataStore) : ViewModel() {



    fun loadDataAndSave(onComplete: (Boolean, String?) -> Unit) {
        viewModelScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    RetrofitClient.apiService.getCurrencyRates(
                        apiKey = "rgabMn3R5NeB5q9hhH7acU7ULPMrgp9R5HvhwLBWpKbUYSbWtuZKDxGAMuiC0i72",
                        from = "TRY"
                    )
                }

                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        val usdRate = body.rates.usd
                        val eurRate = body.rates.eur
                        withContext(Dispatchers.IO) {
                            currencyDataStore.saveRates(usdRate, eurRate)
                        }
                        onComplete(true, null)
                    } else {
                        onComplete(false, "Body null")
                    }
                } else {
                    onComplete(false, "Response başarısız")
                }
            } catch (e: Exception) {
                e.printStackTrace()
                onComplete(false, "Veri alınamadı")
            }
        }
    }
}
