package com.example.freshflow.features.orders.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.freshflow.features.orders.data.Order
import com.example.freshflow.features.orders.data.OrderStatus

class OrderHistoryViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            OrderHistoryUiState(
                activeOrders = listOf(
                    Order(
                        id = "FF-82910",
                        title = "Fresh Vegetables",
                        date = "Today",
                        amount = 345.0,
                        itemCount = 4,
                        status = OrderStatus.ACTIVE,
                        imageUrls = emptyList()
                    )
                ),

                pastOrders = listOf(
                    Order(
                        id = "FF-81231",
                        title = "Weekly Groceries",
                        date = "Oct 14",
                        amount = 821.0,
                        itemCount = 7,
                        status = OrderStatus.DELIVERED,
                        imageUrls = emptyList()
                    ),

                    Order(
                        id = "FF-80112",
                        title = "Breakfast Kit",
                        date = "Oct 08",
                        amount = 124.0,
                        itemCount = 2,
                        status = OrderStatus.CANCELLED,
                        imageUrls = emptyList()
                    )
                )
            )
        )

    val uiState: StateFlow<OrderHistoryUiState>
            = _uiState.asStateFlow()
}