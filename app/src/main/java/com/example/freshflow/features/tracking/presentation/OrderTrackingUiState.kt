package com.example.freshflow.features.tracking.presentation

import com.google.android.gms.maps.model.LatLng

data class OrderTrackingUiState(
    val eta: String = "15 mins",
    val deliveryPartner: String = "Rahul Patil",
    val rating: Float = 4.8f,
    val orderId: String = "FF2024001",
    val itemCount: Int = 3,
    val total: String = "₹245",
    val riderLocation: LatLng = LatLng(18.5204, 73.8567),
    val customerLocation: LatLng = LatLng(18.5314, 73.8446),
    val routePoints: List<LatLng> = emptyList(),
    val currentStep: Int = 2
)