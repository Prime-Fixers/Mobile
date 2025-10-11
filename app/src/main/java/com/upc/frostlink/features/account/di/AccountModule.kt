package com.upc.frostlink.features.account.di

import com.upc.frostlink.features.account.data.repositoryimpl.AccountRepositoryImpl
import com.upc.frostlink.features.account.domain.repository.AccountRepository
import com.upc.frostlink.features.account.domain.usecase.GetAvailablePlansUseCase
import com.upc.frostlink.features.account.domain.usecase.GetUserProfileUseCase
import com.upc.frostlink.features.account.domain.usecase.UpdateSubscriptionPlanUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AccountModule {
    
    @Binds
    @Singleton
    abstract fun bindAccountRepository(
        accountRepositoryImpl: AccountRepositoryImpl
    ): AccountRepository
    
    companion object {
        @Provides
        @Singleton
        fun provideGetUserProfileUseCase(
            accountRepository: AccountRepository
        ): GetUserProfileUseCase = GetUserProfileUseCase(accountRepository)
        
        @Provides
        @Singleton
        fun provideGetAvailablePlansUseCase(
            accountRepository: AccountRepository
        ): GetAvailablePlansUseCase = GetAvailablePlansUseCase(accountRepository)
        
        @Provides
        @Singleton
        fun provideUpdateSubscriptionPlanUseCase(
            accountRepository: AccountRepository
        ): UpdateSubscriptionPlanUseCase = UpdateSubscriptionPlanUseCase(accountRepository)
    }
}
