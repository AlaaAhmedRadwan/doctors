package com.codesroots.domain.di

import com.codesroots.data.repo.AuthRepositoryImpl
import com.codesroots.domain.usecase.LoginUseCase
import com.codesroots.domain.usecase.SignupUseCase

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Singleton
    @Provides
    fun provideLoginUseCase(repository: AuthRepositoryImpl) =
        LoginUseCase(repository)

    @Singleton
    @Provides
    fun provideSignUpUseCase(repository: AuthRepositoryImpl) =
        SignupUseCase(repository)


}