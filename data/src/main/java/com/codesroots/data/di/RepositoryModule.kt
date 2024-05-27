package com.codesroots.data.di

import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.data.repo.auth.AuthDataSourceImpl
import com.codesroots.data.repo.auth.AuthRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {


    @Singleton
    @Provides
    fun provideAuthRepository(
        remoteDataSource: AuthDataSourceImpl,
        sharedPrefUtil: SharedPrefEncryptionUtil
    ) =
        AuthRepositoryImpl(remoteDataSource, sharedPrefUtil)
}