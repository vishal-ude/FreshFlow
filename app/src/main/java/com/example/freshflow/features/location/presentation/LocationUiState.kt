package com.example.freshflow.features.location.presentation

data class LocationUiState(
    val currentAddress: String = "",
    val searchQuery: String = "",
    val suggestions: List<LocationSuggestion> = emptyList(),
    val selectedSuggestion: LocationSuggestion? = null,
    val isSearching: Boolean = false
)

data class LocationSuggestion(
    val displayName: String,
    val lat: Double,
    val lng: Double
)