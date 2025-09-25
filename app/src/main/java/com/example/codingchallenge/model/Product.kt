package com.example.codingchallenge.model

data class Header(
    val headerTitle: String,
    val headerDescription: String
)

data class Product(
    val id: Int,
    val name: String,
    val type: String,
    val color: String,
    val colorCode: String,
    val available: Boolean,
    val releaseDate: String,
    val description: String,
    val longDescription: String,
    val rating: Double,
    val price: Price,
    val imageUrl: String
)

data class ProductData(
    val id: String,
    val name: String,
    val description: String,
    val price: String,
    val rating: Double,
    val longDescription: String
)


data class Price(
    val value: Double,
    val currency: String
)

data class ApiResponse(
    val header: Header,
    val filters: List<String>,
    val products: List<Product>
)