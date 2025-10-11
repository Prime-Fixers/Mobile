package com.upc.frostlink.features.auth.di

import com.upc.frostlink.features.auth.data.repositoryimpl.AuthRepositoryImpl
import com.upc.frostlink.features.auth.domain.repository.AuthRepository
import com.upc.frostlink.features.auth.domain.usecase.LoginUseCase
import com.upc.frostlink.features.auth.domain.usecase.RegisterUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {
    
    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository
    
    companion object {
        @Provides
        @Singleton
        fun provideLoginUseCase(
            authRepository: AuthRepository
        ): LoginUseCase = LoginUseCase(authRepository)
        
        @Provides
        @Singleton
        fun provideRegisterUseCase(
            authRepository: AuthRepository
        ): RegisterUseCase = RegisterUseCase(authRepository)
    }
}

