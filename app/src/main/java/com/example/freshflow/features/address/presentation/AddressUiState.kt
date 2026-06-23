package com.example.freshflow.features.address.presentation

import com.example.freshflow.features.address.domain.model.AddressModel

data class AddressUiState(
    val addresses: List<AddressModel> = emptyList()
)