package com.example.freshflow.features.orders.data

data class Order(
    val id: String,
    val title: String,
    val date: String,
    val amount: Double,
    val itemCount: Int,
    val status: OrderStatus,
    val imageUrls: List<String>
)

enum class OrderStatus {
    ACTIVE,
    DELIVERED,
    CANCELLED
}