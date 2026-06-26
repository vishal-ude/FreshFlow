package com.example.freshflow.features.tracking.presentation

import com.google.android.gms.maps.model.LatLng

data class OrderTrackingUiState(
    // ETA & Distance
    val eta: String = "Calculating...",
    val distanceKm: String = "",           // "2.3 km"

    // Delivery Partner
    val deliveryPartner: String = "Loading...",
    val rating: Float = 0f,
    val partnerPhone: String = "",         // actual phone number

    // Order
    val orderId: String = "",
    val itemCount: Int = 0,
    val total: String = "",

    // Map
    val riderLocation: LatLng = LatLng(18.5204, 73.8567),
    val deliveryAddress: String = "Fetching address...",
    val customerLocation: LatLng = LatLng(18.5314, 73.8446),
    val storeLocation: LatLng = LatLng(18.5150, 73.8600),  // grocery store
    val routePoints: List<LatLng> = emptyList(),

    // Status
    val currentStep: Int = 1,              // 1=Placed, 2=Packed, 3=OnWay, 4=Delivered
    val isLoading: Boolean = true
)