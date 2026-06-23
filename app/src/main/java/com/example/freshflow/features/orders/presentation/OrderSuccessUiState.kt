package com.example.freshflow.features.orders.presentation

import com.example.freshflow.features.cart.presentation.CartItem

data class OrderSuccessUiState(
    val orderId: String = "",
    val address: String = "",
    val totalAmount: Int = 0,
    val items: List<CartItem> = emptyList()
)