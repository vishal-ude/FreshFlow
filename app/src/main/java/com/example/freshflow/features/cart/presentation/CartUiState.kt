package com.example.freshflow.features.cart.presentation

import com.example.freshflow.features.product.data.FakeProducts

data class CartUiState(
    val items: List<CartItem> = emptyList()
)