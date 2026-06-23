//package com.example.freshflow.features.location.presentation
//
//import com.example.freshflow.features.address.domain.model.AddressEntity
//import com.example.freshflow.features.location.data.remote.PredictionResponse
//
//
//data class MapLocationUiState(
//    val currentAddress: String = "Drag map to select location",
//    val latitude: Double = 0.0,
//    val longitude: Double = 0.0,
//    val pincode: String = "",
//    val isServiceable: Boolean = false,
//    val isLoading: Boolean = false,
//    val searchPredictions: List<PredictionResponse> = emptyList(),
//    val savedAddresses: List<AddressEntity> = emptyList()
//)