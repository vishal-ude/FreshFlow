package com.example.freshflow.features.checkout.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import com.example.freshflow.features.cart.presentation.CartRepository
import com.example.freshflow.features.location.data.LocationPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CheckoutViewModel @Inject constructor(
    private val locationPreferences: LocationPreferences,
    private val orderRepository: com.example.freshflow.features.orders.data.OrderRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CheckoutUiState())
    val uiState: StateFlow<CheckoutUiState> = _uiState.asStateFlow()

    init {

        viewModelScope.launch {

            locationPreferences.addressFlow.collect { address ->

                _uiState.update {
                    it.copy(
                        address = address
                    )
                }

            }
        }

        viewModelScope.launch {

            CartRepository.cartItems.collect {

                    items ->

                _uiState.update {
                    it.copy(
                        cartItems = items,

                    )
                }
            }
        }

        viewModelScope.launch {

            CartRepository.discount.collect { discount ->

                _uiState.update {
                    it.copy(
                        discount = discount
                    )
                }
            }
        }
    }

    fun updateNote(note: String) {
        _uiState.value = _uiState.value.copy(
            deliveryNote = note
        )
    }

    fun selectPayment(method: String) {
        _uiState.value = _uiState.value.copy(
            selectedPayment = method
        )
    }

    fun selectUpiApp(app: String) {
        _uiState.value =
            _uiState.value.copy(
                selectedUpiApp = app
            )
    }

    fun updateCardNumber(value: String) {
        _uiState.value =
            _uiState.value.copy(
                cardNumber = value
            )
    }

    fun updateExpiry(value: String) {
        _uiState.value =
            _uiState.value.copy(
                expiryDate = value
            )
    }

    fun updateCvv(value: String) {
        _uiState.value =
            _uiState.value.copy(
                cvv = value
            )
    }

    fun placeOrder(
        orderId: String,
        totalAmount: Double
    ) {

        viewModelScope.launch {

            val order = com.example.freshflow.features.orders.data.OrderEntity(

                order_id = orderId,

                address = _uiState.value.address,

                total_amount = totalAmount,

                item_count =
                    _uiState.value.cartItems.sumOf {
                        it.quantity
                    },

                status = "Placed"
            )

            orderRepository.placeOrder(order)

        }
    }


}