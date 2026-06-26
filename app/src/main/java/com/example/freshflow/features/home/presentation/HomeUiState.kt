package com.example.freshflow.features.home.presentation

import com.example.freshflow.features.product.data.Product

data class HomeUiState(
    val deliveryTime: String = "10 mins",
    val userAddress: String = "Fetching location...",
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = true
)