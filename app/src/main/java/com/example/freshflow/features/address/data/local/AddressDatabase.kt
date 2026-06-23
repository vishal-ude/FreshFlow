//package com.example.freshflow.features.address.data.local
//import android.content.Context
//import androidx.room.Database
//import androidx.room.Room
//import androidx.room.RoomDatabase
//import com.example.freshflow.features.address.domain.model.AddressEntity
//@Database(entities = [AddressEntity::class], version = 1, exportSchema = false)
//abstract class AppDatabase : RoomDatabase() {
//    abstract fun addressDao(): AddressDao
//    companion object {
//        @Volatile
//        private var INSTANCE: AppDatabase? = null
//        fun getDatabase(context: Context): AppDatabase {
//            return INSTANCE ?: synchronized(this) {
//                val instance = Room.databaseBuilder(
//                    context.applicationContext,
//                    AppDatabase::class.java,
//                    "freshflow_database"
//                ).build()
//                INSTANCE = instance
//                instance
//            }
//        }
//    }
//}
