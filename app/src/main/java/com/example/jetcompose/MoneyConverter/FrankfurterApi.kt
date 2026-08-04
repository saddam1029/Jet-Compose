package com.example.jetcompose.MoneyConverter

import retrofit2.http.GET
import retrofit2.http.Query

interface FrankfurterApi {
    @GET("latest")
    suspend fun getLatestRates(
        @Query("amount") amount: Double,
        @Query("from") from: String,
        @Query("to") to: String
    ): CurrencyResponse

    @GET("currencies")
    suspend fun getCurrencies(): Map<String, String>
}
