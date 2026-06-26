package com.example.freshflow.features.home.presentation

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freshflow.features.location.data.LocationPreferences
import com.example.freshflow.features.product.data.ProductRepository
import com.example.freshflow.features.wishlist.presentation.components.WishlistRepository
import com.google.android.gms.location.LocationServices
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.freshflow.BuildConfig

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: ProductRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        Log.d("SUPABASE", "Connected")
        loadProducts()
        fetchCurrentLocation()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val products = repository.getProducts()
                _uiState.value = _uiState.value.copy(
                    products = products,
                    isLoading = false
                )
            } catch (e: Exception) {
                Log.e("SUPABASE", "Error: ${e.message}")
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    @SuppressLint("MissingPermission")
    fun fetchCurrentLocation() {
        viewModelScope.launch {
            try {
                val fusedClient = LocationServices
                    .getFusedLocationProviderClient(context)

                // lastLocation ki jagah getCurrentLocation use karo
                val cancellationToken = com.google.android.gms.tasks.CancellationTokenSource()

                fusedClient.getCurrentLocation(
                    com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY,
                    cancellationToken.token
                ).addOnSuccessListener { location ->
                    if (location != null) {
                        Log.d("LOCATION", "Lat: ${location.latitude}, Lng: ${location.longitude}")
                        viewModelScope.launch {
                            val address = getAddressFromGoogle(
                                location.latitude,
                                location.longitude
                            )
                            _uiState.value = _uiState.value.copy(
                                userAddress = address
                            )
                            LocationPreferences(context).saveAddress(address)
                        }
                    } else {
                        Log.e("LOCATION", "Location is null even after getCurrentLocation")
                        _uiState.value = _uiState.value.copy(
                            userAddress = "Enable location & retry"
                        )
                    }
                }.addOnFailureListener { e ->
                    Log.e("LOCATION", "Failed: ${e.message}")
                }
            } catch (e: Exception) {
                Log.e("LOCATION", "Error: ${e.message}")
            }
        }
    }

    private suspend fun getAddressFromGoogle(lat: Double, lng: Double): String {
        return try {
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                val geocoder = android.location.Geocoder(context, java.util.Locale.getDefault())
                val addresses = geocoder.getFromLocation(lat, lng, 1)

                if (!addresses.isNullOrEmpty()) {
                    val addr = addresses[0]
                    Log.d("GEOCODE_RAW", addr.toString())

                    val parts = listOfNotNull(
                        addr.featureName?.takeIf { it.isNotBlank() && !it.all { c -> c.isDigit() } },
                        addr.subThoroughfare?.takeIf { it.isNotBlank() },
                        addr.thoroughfare?.takeIf { it.isNotBlank() },
                        addr.subLocality?.takeIf { it.isNotBlank() },
                        addr.locality?.takeIf { it.isNotBlank() },
                        addr.postalCode?.takeIf { it.isNotBlank() }
                    )

                    val address = parts.joinToString(", ")
                    Log.d("GEOCODE_ADDRESS", address)
                    address.ifBlank { "Address not found" }
                } else {
                    "Address not found"
                }
            }
        } catch (e: Exception) {
            Log.e("GEOCODE", "Exception: ${e.message}")
            "Address not found"
        }
    }

    fun toggleFavorite(productId: Int) {
        val updatedProducts = _uiState.value.products.map { product ->
            if (product.id == productId) {
                val updated = product.copy(isFavorite = !product.isFavorite)
                WishlistRepository.toggle(updated)
                updated
            } else {
                product
            }
        }
        _uiState.value = _uiState.value.copy(products = updatedProducts)
    }
}