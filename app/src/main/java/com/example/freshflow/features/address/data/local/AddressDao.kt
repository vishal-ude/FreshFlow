//package com.example.freshflow.features.address.data.local
//import androidx.room.*
//import com.example.freshflow.features.address.domain.model.AddressEntity
//import kotlinx.coroutines.flow.Flow
//import retrofit2.http.Query
//
//@Dao
//interface AddressDao {
//    @Query("SELECT * FROM saved_addresses ORDER BY id DESC")
//    fun getAllAddresses(): Flow<List<AddressEntity>>
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insertAddress(address: AddressEntity)
//    @Delete
//    suspend fun deleteAddress(address: AddressEntity)
//}