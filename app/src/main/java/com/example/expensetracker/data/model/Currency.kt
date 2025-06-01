package com.example.expensetracker.data.model

import com.google.gson.annotations.SerializedName

data class CurrencyResponse(
    val base: String,
    val rates: Rates
)


data class Rates(
    @SerializedName("USD")
    val usd: Double,
    @SerializedName("EUR")
    val eur: Double
)


