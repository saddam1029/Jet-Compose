package com.example.jetcompose.MoneyConverter

import com.google.gson.annotations.SerializedName

data class CurrencyResponse(
    val amount: Double,
    val base: String,
    val date: String,
    val rates: Map<String, Double>
)

data class LatestRatesResponse(
    val amount: Double,
    val base: String,
    val date: String,
    val rates: Map<String, Double>
)

data class CurrencyInfo(
    val code: String,
    val name: String
)
