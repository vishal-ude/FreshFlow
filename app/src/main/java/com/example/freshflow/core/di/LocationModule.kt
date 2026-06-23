package com.example.freshflow.core.di

import android.content.Context
import com.example.freshflow.features.location.data.LocationPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocationModule {

    @Provides
    @Singleton
    fun provideLocationPreferences(
        @ApplicationContext context: Context
    ): LocationPreferences {
        return LocationPreferences(context)
    }
}