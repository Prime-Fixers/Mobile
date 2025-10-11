package com.upc.frostlink.features.home.di

import com.upc.frostlink.features.home.data.repositoryimpl.HomeRepositoryImpl
import com.upc.frostlink.features.home.domain.repository.HomeRepository
import com.upc.frostlink.features.home.domain.usecase.GetHomeDataUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class HomeModule {
    
    @Binds
    @Singleton
    abstract fun bindHomeRepository(
        homeRepositoryImpl: HomeRepositoryImpl
    ): HomeRepository
    
    companion object {
        @Provides
        @Singleton
        fun provideGetHomeDataUseCase(
            homeRepository: HomeRepository
        ): GetHomeDataUseCase = GetHomeDataUseCase(homeRepository)
    }
}
