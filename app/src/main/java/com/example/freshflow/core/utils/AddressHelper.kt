package com.example.freshflow.core.utils

import android.content.Context
import android.location.Geocoder
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.Locale
import javax.inject.Inject

class AddressHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun getExactAddress(lat: Double, lng: Double): String {
        return try {
            val geocoder = Geocoder(context, Locale.getDefault())
            val addresses = geocoder.getFromLocation(lat, lng, 1)

            if (!addresses.isNullOrEmpty()) {
                val addr = addresses[0]

                val parts = listOfNotNull(
                    addr.subThoroughfare?.takeIf { it.isNotBlank() },  // House No
                    addr.thoroughfare?.takeIf { it.isNotBlank() },      // Road
                    addr.subLocality?.takeIf { it.isNotBlank() },       // Colony
                    addr.locality?.takeIf { it.isNotBlank() },          // City
                    addr.postalCode?.takeIf { it.isNotBlank() }         // Pincode
                )

                parts.joinToString(", ")
            } else {
                "Address not found"
            }
        } catch (e: Exception) {
            "Address not found"
        }
    }
}