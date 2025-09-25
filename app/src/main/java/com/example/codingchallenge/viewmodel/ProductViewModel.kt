package com.example.codingchallenge.viewmodel


import androidx.lifecycle.ViewModel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import com.example.codingchallenge.model.ApiResponse
import com.example.codingchallenge.model.FilterType
import com.example.codingchallenge.model.RetrofitInstance
import kotlinx.coroutines.delay

import kotlinx.coroutines.launch

class ProductViewModel: ViewModel() {
    private var requestCount = 0

    private val _apiResponse = mutableStateOf<ApiResponse?>(null)
    val apiResponse: State<ApiResponse?> = _apiResponse
    private val _filter = mutableStateOf(FilterType.ALL)
    val filter: State<FilterType> = _filter

    private val _hasError = mutableStateOf(false)
    val hasError: State<Boolean> = _hasError
    fun setFilter(newFilter: FilterType) {
        _filter.value = newFilter
    }


    init {
        fetchProducts()
    }

    internal fun fetchProducts() {
        viewModelScope.launch {
            _hasError.value = false
            try {
                requestCount++
                delay(3000L) // Simuliere Netzwerk

                if (requestCount % 3 == 0) {
                    throw Exception("Simulierter Fehler bei Anfrage $requestCount")
                    _hasError.value = true
                }
                _apiResponse.value = RetrofitInstance.api.getProducts()

            } catch (e: Exception){
                println("Error: $e")
                _hasError.value = true

            }
        }
    }


}



