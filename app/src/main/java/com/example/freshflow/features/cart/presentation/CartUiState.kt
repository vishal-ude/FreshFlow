package com.example.freshflow.features.cart.presentation

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val couponCode: String = "",
    val discount: Int = 0,
    val couponMessage: String = ""
)