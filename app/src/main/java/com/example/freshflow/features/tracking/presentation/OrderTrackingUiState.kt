package com.example.freshflow.features.tracking.presentation

data class OrderTrackingUiState(
    val eta: String = "8 mins",
    val deliveryPartner: String = "Mark Henderson",
    val rating: String = "4.9",
    val orderId: String = "FF-9281",
    val orderStatus: String = "Out for Delivery",
    val itemCount: Int = 6,
    val total: String = "₹499"
)