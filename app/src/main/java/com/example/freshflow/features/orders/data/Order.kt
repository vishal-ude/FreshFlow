package com.example.freshflow.features.orders.data

data class Order(
    val id: String,
    val title: String,
    val date: String,
    val amount: Double,
    val itemCount: Int,
    val status: OrderStatus,
    val imageUrls: List<String>,

    // Delivery Partner
    val delivery_partner: String = "",
    val delivery_partner_rating: Float = 0f,
    val delivery_partner_phone: String = "",   // ← add kar

    // Locations (backend se aayega)
    val store_lat: Double = 0.0,
    val store_lng: Double = 0.0,
    val rider_lat: Double = 0.0,
    val rider_lng: Double = 0.0,
    val customer_lat: Double = 0.0,
    val customer_lng: Double = 0.0,

    // Live status
    val order_step: Int = 1               // 1 to 4
)

enum class OrderStatus {
    ACTIVE,
    DELIVERED,
    CANCELLED
}