    package com.example.expensetracker.data.model

    import android.content.Context
    import androidx.datastore.preferences.core.doublePreferencesKey
    import androidx.datastore.preferences.core.edit
    import androidx.datastore.preferences.core.emptyPreferences
    import androidx.datastore.preferences.preferencesDataStore
    import kotlinx.coroutines.flow.*
    import java.io.IOException

    val Context.currencyDataStore by preferencesDataStore(name = "currency_prefs")

    class CurrencyDataStore(private val context: Context) {

        companion object {
            private val USD_KEY = doublePreferencesKey("usd_rate")
            private val EUR_KEY = doublePreferencesKey("eur_rate")
        }

        private val dataFlow: Flow<androidx.datastore.preferences.core.Preferences> =
            context.currencyDataStore.data
                .catch { exception ->
                    if (exception is IOException) {
                        emit(emptyPreferences())
                    } else {
                        throw exception
                    }
                }

        val usdRateFlow: Flow<Double> = dataFlow.map { preferences ->
            preferences[USD_KEY] ?: 0.0
        }

        val eurRateFlow: Flow<Double> = dataFlow.map { preferences ->
            preferences[EUR_KEY] ?: 0.0
        }

        suspend fun saveRates(usd: Double, eur: Double) {
            context.currencyDataStore.edit { preferences ->
                preferences[USD_KEY] = usd
                preferences[EUR_KEY] = eur
            }
        }
    }


