package com.example.freshflow.features.categories.presentation

data class CategoryProduct(
    val name: String,
    val tag: String,
    val price: String,
    val oldPrice: String? = null,
    val isFavorite: Boolean = false
)