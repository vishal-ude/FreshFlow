package com.example.freshflow.features.cart.presentation

import com.example.freshflow.features.product.data.Product

data class CartItem(
    val product: Product,
    val quantity: Int
)