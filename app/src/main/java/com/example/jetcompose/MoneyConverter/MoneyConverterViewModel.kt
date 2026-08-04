package com.example.jetcompose.MoneyConverter

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

import retrofit2.HttpException
import java.io.IOException
import java.util.Locale

class MoneyConverterViewModel : ViewModel() {
    private val repository = MoneyConverterRepository(RetrofitClient.instance)

    private val _amount = mutableStateOf("0")
    val amount: State<String> = _amount

    private val _convertedAmount = mutableStateOf("0.00")
    val convertedAmount: State<String> = _convertedAmount

    private val _fromCurrency = mutableStateOf(CurrencyInfo("USD", "United States Dollar"))
    val fromCurrency: State<CurrencyInfo> = _fromCurrency

    private val _toCurrency = mutableStateOf(CurrencyInfo("EUR", "Euro"))
    val toCurrency: State<CurrencyInfo> = _toCurrency

    private val _rate = mutableStateOf("")
    val rate: State<String> = _rate

    private val _currencies = mutableStateOf<List<CurrencyInfo>>(emptyList())
    val currencies: State<List<CurrencyInfo>> = _currencies

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _searchQuery = mutableStateOf("")
    val searchQuery: State<String> = _searchQuery

    init {
        fetchCurrencies()
        fetchRate()
    }

    fun onAmountChange(newAmount: String) {
        _amount.value = newAmount
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun setFromCurrency(currency: CurrencyInfo) {
        _fromCurrency.value = currency
        fetchRate()
    }

    fun setToCurrency(currency: CurrencyInfo) {
        _toCurrency.value = currency
        fetchRate()
    }

    fun refresh() {
        _amount.value = "0"
        _convertedAmount.value = "0.00"
        fetchRate()
    }

    private fun fetchCurrencies() {
        viewModelScope.launch {
            repository.getCurrencies().onSuccess {
                _currencies.value = it
            }
        }
    }

    private fun fetchRate() {
        viewModelScope.launch {
            repository.getLatestRates(1.0, _fromCurrency.value.code, _toCurrency.value.code)
                .onSuccess { rateResponse ->
                    val oneRate = rateResponse.rates[_toCurrency.value.code]
                    _rate.value = "1 ${_fromCurrency.value.code} = $oneRate ${_toCurrency.value.code}"
                }
                .onFailure {
                    Log.e("MoneyConverter", "Rate fetch failed", it)
                }
        }
    }

    fun convert() {
        val amt = _amount.value.toDoubleOrNull() ?: 0.0
        if (amt <= 0.0) return

        _isLoading.value = true
        viewModelScope.launch {
            repository.getLatestRates(amt, _fromCurrency.value.code, _toCurrency.value.code)
                .onSuccess { response ->
                    val result = response.rates[_toCurrency.value.code]
                    _convertedAmount.value = result?.toString() ?: "Error"

                    // Fetch rate for 1 unit
                    repository.getLatestRates(1.0, _fromCurrency.value.code, _toCurrency.value.code)
                        .onSuccess { rateResponse ->
                            val oneRate = rateResponse.rates[_toCurrency.value.code]
                            _rate.value = "1 ${_fromCurrency.value.code} = $oneRate ${_toCurrency.value.code}"
                        }
                }
                .onFailure {
                    Log.e("MoneyConverter", "Conversion failed", it)
                    _convertedAmount.value = "Error"
                }
            _isLoading.value = false
        }
    }

    val filteredCurrencies: List<CurrencyInfo>
        get() = if (_searchQuery.value.isEmpty()) {
            _currencies.value
        } else {
            _currencies.value.filter {
                it.code.contains(_searchQuery.value, ignoreCase = true) ||
                        it.name.contains(_searchQuery.value, ignoreCase = true)
            }
        }
}
