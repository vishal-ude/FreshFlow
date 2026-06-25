package com.example.freshflow.features.orders.presentation

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object OrderRepository {

    private val _lastOrder =
        MutableStateFlow(OrderSuccessUiState())

    val lastOrder =
        _lastOrder.asStateFlow()

    fun saveOrder(
        order: OrderSuccessUiState
    ) {
        _lastOrder.value = order
    }


}