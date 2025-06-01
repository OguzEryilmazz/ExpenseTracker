package com.example.expensetracker.data.model

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api/rates")
    suspend fun getCurrencyRates(
        @Query("api_key") apiKey: String,
        @Query("from") from: String
    ): Response<CurrencyResponse>
}
