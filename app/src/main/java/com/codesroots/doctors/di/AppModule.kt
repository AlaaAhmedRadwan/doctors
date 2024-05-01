package com.codesroots.doctors.di

import android.content.Context
import com.codesroots.doctors.util.PermissionsUtility


import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providesPermissionsUtility(@ApplicationContext context: Context): PermissionsUtility {
        return PermissionsUtility(context)
    }



}