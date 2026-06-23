//package com.example.freshflow.features.location.presentation
//import android.content.Context
//import android.location.Geocoder
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.freshflow.features.address.data.local.AddressDao
//import com.example.freshflow.features.address.domain.model.AddressEntity
//import com.example.freshflow.features.address.domain.model.AddressType
//import com.example.freshflow.features.location.data.repository.PlacesRepository
//import dagger.hilt.android.lifecycle.HiltViewModel
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.flow.asStateFlow
//import kotlinx.coroutines.flow.update
//import kotlinx.coroutines.launch
//import kotlinx.coroutines.withContext
//import java.util.Locale
//import javax.inject.Inject
//@HiltViewModel
//class MapLocationViewModel @Inject constructor(
//    private val addressDao: AddressDao,
//    private val placesRepository: PlacesRepository
//) : ViewModel() {
//    private val _uiState = MutableStateFlow(MapLocationUiState())
//    val uiState: StateFlow<MapLocationUiState> = _uiState.asStateFlow()
//    // Mock list of serviceable pincodes in Pune (e.g., Kothrud, Hinjewadi, Baner)
//    private val serviceablePincodes = setOf("411038", "411057", "411045", "411021")
//    init {
//        fetchSavedAddresses()
//    }
//    private fun fetchSavedAddresses() {
//        viewModelScope.launch {
//            addressDao.getAllAddresses().collect { addresses ->
//                _uiState.update { it.copy(savedAddresses = addresses) }
//            }
//        }
//    }
//    fun onCameraMoved(context: Context, latitude: Double, longitude: Double) {
//        _uiState.update { it.copy(isLoading = true) }
//        viewModelScope.launch {
//            val resolvedAddressInfo = resolveAddress(context, latitude, longitude)
//            val pincode = resolvedAddressInfo.second
//            val isServiceable = serviceablePincodes.contains(pincode)
//            _uiState.update {
//                it.copy(
//                    currentAddress = resolvedAddressInfo.first,
//                    latitude = latitude,
//                    longitude = longitude,
//                    pincode = pincode,
//                    isServiceable = isServiceable,
//                    isLoading = false
//                )
//            }
//        }
//    }
//    fun searchAddress(query: String) {
//        viewModelScope.launch {
//            val predictions = placesRepository.getPredictions(query)
//            _uiState.update { it.copy(searchPredictions = predictions) }
//        }
//    }
//    fun saveSelectedAddress(title: String, type: AddressType, onSuccess: () -> Unit) {
//        val state = _uiState.value
//        viewModelScope.launch {
//            val entity = AddressEntity(
//                title = title,
//                addressLine = state.currentAddress,
//                latitude = state.latitude,
//                longitude = state.longitude,
//                pincode = state.pincode,
//                type = type
//            )
//            addressDao.insertAddress(entity)
//            onSuccess()
//        }
//    }
//    private suspend fun resolveAddress(
//        context: Context,
//        latitude: Double,
//        longitude: Double
//    ): Pair<String, String> = withContext(Dispatchers.IO) {
//        try {
//            if (!Geocoder.isPresent()) return@withContext Pair("Location services unavailable", "")
//            val geocoder = Geocoder(context, Locale.getDefault())
//            val addresses = geocoder.getFromLocation(latitude, longitude, 1)
//            if (!addresses.isNullOrEmpty()) {
//                val address = addresses[0]
//                val addressLine = address.getAddressLine(0) ?: "Unknown Location"
//                val pincode = address.postalCode ?: ""
//                Pair(addressLine, pincode)
//            } else {
//                Pair("Unknown Location", "")
//            }
//        } catch (e: Exception) {
//            Pair("Error fetching address details", "")
//        }
//}
