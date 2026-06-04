package com.example.freshflow.features.wishlist.presentation

import com.example.freshflow.features.product.data.Product

data class WishlistUiState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false
)