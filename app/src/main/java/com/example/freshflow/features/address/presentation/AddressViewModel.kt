package com.example.freshflow.features.address.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.freshflow.features.address.data.Address

class AddressViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            AddressUiState(
                addresses = listOf(
                    Address(
                        id = 1,
                        title = "Home",
                        address =
                            "4521 Fresh Valley Heights, Apt 4B",
                        isDefault = true
                    ),
                    Address(
                        id = 2,
                        title = "Work",
                        address =
                            "The Innovation Hub, Suite 900"
                    ),
                    Address(
                        id = 3,
                        title = "Parents House",
                        address =
                            "89 Heritage Woods Court"
                    )
                )
            )
        )

    val uiState: StateFlow<AddressUiState>
            = _uiState.asStateFlow()
}