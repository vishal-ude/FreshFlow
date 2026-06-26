package com.example.freshflow.features.tracking.presentation

import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freshflow.core.utils.AddressHelper
import com.example.freshflow.features.orders.data.OrderRepository
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.roundToInt

@HiltViewModel
class OrderTrackingViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
    private val addressHelper: AddressHelper
) : ViewModel() {

    private val _uiState = MutableStateFlow(OrderTrackingUiState())
    val uiState: StateFlow<OrderTrackingUiState> = _uiState.asStateFlow()

    init {
        loadLatestOrder()
    }

    private fun loadLatestOrder() {
        viewModelScope.launch {
            val order = orderRepository.getLatestOrder()


            if (order != null) {
                val riderLoc = LatLng(order.rider_lat, order.rider_lng)
                val customerLoc = LatLng(order.customer_lat, order.customer_lng)
                val storeLoc = LatLng(order.store_lat, order.store_lng)
                val exactAddress = addressHelper.getExactAddress(
                    order.customer_lat,
                    order.customer_lng
                )

                _uiState.value = _uiState.value.copy(
                    orderId = order.id,
                    itemCount = order.itemCount,
                    total = "₹${order.amount.toInt()}",
                    deliveryPartner = order.delivery_partner,
                    rating = order.delivery_partner_rating,
                    partnerPhone = order.delivery_partner_phone,
                    riderLocation = riderLoc,
                    customerLocation = customerLoc,
                    storeLocation = storeLoc,
                    currentStep = order.order_step,
                    deliveryAddress = exactAddress,
                    isLoading = false
                )

                // Distance + ETA calculate karo
                updateDistanceAndEta(riderLoc, customerLoc)

                // Live location polling shuru karo
                startLiveTracking(order.id)
            }
        }
    }

    // Haversine formula se actual distance
    private fun calculateDistanceKm(from: LatLng, to: LatLng): Float {
        val results = FloatArray(1)
        Location.distanceBetween(
            from.latitude, from.longitude,
            to.latitude, to.longitude,
            results
        )
        return results[0] / 1000f  // meters → km
    }

    private fun updateDistanceAndEta(riderLoc: LatLng, customerLoc: LatLng) {
        val distKm = calculateDistanceKm(riderLoc, customerLoc)
        // Average delivery speed ~20 km/h
        val etaMinutes = ((distKm / 20f) * 60f).roundToInt()

        _uiState.value = _uiState.value.copy(
            distanceKm = String.format("%.1f km", distKm),
            eta = if (etaMinutes <= 1) "Arriving!" else "$etaMinutes mins"
        )
    }

    // Har 10 sec mein rider location backend se fetch karo
    private fun startLiveTracking(orderId: String) {
        viewModelScope.launch {
            while (true) {
                delay(10_000)
                val liveData = orderRepository.getRiderLiveLocation(orderId)
                if (liveData != null) {
                    val newRiderLoc = LatLng(liveData.rider_lat, liveData.rider_lng)
                    val currentState = _uiState.value

                    // Route points update
                    val updatedRoute = currentState.routePoints + newRiderLoc

                    _uiState.value = currentState.copy(
                        riderLocation = newRiderLoc,
                        routePoints = updatedRoute,
                        currentStep = liveData.order_step
                    )

                    updateDistanceAndEta(newRiderLoc, currentState.customerLocation)
                }
            }
        }
    }
}