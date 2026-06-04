package com.example.freshflow.features.address.data

data class Address(
    val id: Int,
    val title: String,
    val address: String,
    val isDefault: Boolean = false
)