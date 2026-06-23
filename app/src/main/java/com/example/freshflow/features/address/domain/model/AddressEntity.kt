//package com.example.freshflow.features.address.domain.model
//import androidx.room.Entity
//import androidx.room.PrimaryKey
//@Entity(tableName = "saved_addresses")
//data class AddressEntity(
//    @PrimaryKey(autoGenerate = true) val id: Int = 0,
//    val title: String,          // e.g., "Home", "Office", "Friend's House"
//    val addressLine: String,     // Full formatted address
//    val latitude: Double,
//    val longitude: Double,
//    val pincode: String,
//    val type: AddressType
//)
//enum class AddressType {
//    HOME,
//    WORK,
//    OTHER
//}