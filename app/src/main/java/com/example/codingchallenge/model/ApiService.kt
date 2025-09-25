package com.example.codingchallenge.model

import retrofit2.http.GET

interface ApiService {
    @GET("products-test.json")
    suspend fun getProducts(): ApiResponse
}