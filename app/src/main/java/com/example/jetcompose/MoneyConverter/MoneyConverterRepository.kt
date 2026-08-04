package com.example.jetcompose.MoneyConverter

class MoneyConverterRepository(private val api: FrankfurterApi) {

    suspend fun getLatestRates(amount: Double, from: String, to: String): Result<CurrencyResponse> {
        return try {
            val response = api.getLatestRates(amount, from, to)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getCurrencies(): Result<List<CurrencyInfo>> {
        return try {
            val response = api.getCurrencies()
            val currencyList = response.map { CurrencyInfo(it.key, it.value) }
            Result.success(currencyList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
