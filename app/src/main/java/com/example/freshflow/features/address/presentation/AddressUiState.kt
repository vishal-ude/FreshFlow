package com.example.freshflow.features.address.presentation

import com.example.freshflow.features.address.data.Address

data class AddressUiState(
    val addresses: List<Address> = emptyList()
)