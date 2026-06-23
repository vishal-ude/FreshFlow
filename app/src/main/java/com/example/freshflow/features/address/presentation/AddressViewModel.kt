package com.example.freshflow.features.address.presentation

import androidx.lifecycle.ViewModel
import com.example.freshflow.features.address.domain.model.AddressType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.freshflow.features.address.domain.model.AddressModel


class AddressViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            AddressUiState(

                    addresses = listOf(
                        AddressModel(
                            title = "Home",
                            address = "4521 Fresh Valley Heights",
                            type = AddressType.HOME
                        ),
                        AddressModel(
                            title = "Work",
                            address = "The Innovation Hub",
                            type = AddressType.WORK
                        )
                    )

                )

    )

    val uiState: StateFlow<AddressUiState>
            = _uiState.asStateFlow()
}