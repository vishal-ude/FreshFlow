package com.example.freshflow.features.tracking.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.freshflow.features.orders.data.OrderRepository

@HiltViewModel
class OrderTrackingViewModel @Inject constructor(
    private val orderRepository: OrderRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OrderTrackingUiState())
    val uiState: StateFlow<OrderTrackingUiState> = _uiState.asStateFlow()

    private val fakeRoute = listOf(
        LatLng(18.5204, 73.8567),
        LatLng(18.5220, 73.8540),
        LatLng(18.5240, 73.8510),
        LatLng(18.5260, 73.8490),
        LatLng(18.5280, 73.8470),
        LatLng(18.5300, 73.8455),
        LatLng(18.5314, 73.8446)
    )

    init {
        loadLatestOrder()
        startRiderAnimation()
    }

    private fun loadLatestOrder() {

        viewModelScope.launch {

            val order = orderRepository.getLatestOrder()

            if (order != null) {

                _uiState.value = _uiState.value.copy(
                    orderId = order.order_id
                )
            }
        }
    }

    private fun startRiderAnimation() {
        viewModelScope.launch {
            fakeRoute.forEachIndexed { index, point ->
                delay(2000)
                val remainingSteps = fakeRoute.size - index
                val etaMinutes = remainingSteps * 2

                _uiState.value = _uiState.value.copy(
                    riderLocation = point,
                    eta = if (etaMinutes <= 1) "Arriving!" else "$etaMinutes mins",
                    routePoints = fakeRoute.take(index + 1)
                )
            }
        }
    }
}