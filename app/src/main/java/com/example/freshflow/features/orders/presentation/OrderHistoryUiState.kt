package com.example.freshflow.features.orders.presentation

import com.example.freshflow.features.orders.data.Order

data class OrderHistoryUiState(
    val activeOrders: List<Order> = emptyList(),
    val pastOrders: List<Order> = emptyList(),
    val isLoading: Boolean = false
)