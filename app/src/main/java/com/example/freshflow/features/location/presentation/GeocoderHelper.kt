package com.example.freshflow.features.location.presentation

import android.content.Context
import android.location.Geocoder
import java.util.Locale

fun getAddressFromLocation(
    context: Context,
    latitude: Double,
    longitude: Double
): String {

    return try {

        val geocoder = Geocoder(
            context,
            Locale.getDefault()
        )

        val addresses =
            geocoder.getFromLocation(
                latitude,
                longitude,
                1
            )

        if (!addresses.isNullOrEmpty()) {

            val city =
                addresses[0].locality ?: ""

            val state =
                addresses[0].adminArea ?: ""

            "$city, $state"

        } else {

            "Unknown Location"
        }

    } catch (e: Exception) {

        "Location Not Found"
    }
}