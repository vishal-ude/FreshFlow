package com.example.freshflow.features.address.domain.model

data class AddressModel(
    val title: String,       // उदा. "Home", "Office"
    val address: String,     // उदा. "Kothrud, Pune"
    val type: AddressType
)

enum class AddressType {
    HOME,
    WORK,

    OTHER
}