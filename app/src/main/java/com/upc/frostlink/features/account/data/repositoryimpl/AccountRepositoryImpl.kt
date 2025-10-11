package com.upc.frostlink.features.account.data.repositoryimpl

import com.upc.frostlink.features.account.domain.model.SubscriptionPlan
import com.upc.frostlink.features.account.domain.model.UserProfile
import com.upc.frostlink.features.account.domain.repository.AccountRepository
import com.upc.frostlink.shared.utils.Result
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AccountRepositoryImpl @Inject constructor() : AccountRepository {
    
    override suspend fun getUserProfile(): Result<UserProfile> {
        // Simulate network delay
        delay(500)
        
        // Mock user profile data - replace with real implementation
        val userProfile = UserProfile(
            companyName = "COOLPROV S.A.C.",
            email = "coolprovsac@gmail.com",
            username = "Coolprov01",
            planType = SubscriptionPlan(
                id = "bronze",
                name = "Bronze",
                description = "Up to 10 machines",
                price = 250.0,
                currency = "S/.",
                machineLimit = 10,
                isCurrent = true
            ),
            planDescription = "Bronze (Up to 10 machines)"
        )
        
        return Result.Success(userProfile)
    }
    
    override suspend fun getAvailablePlans(): Result<List<SubscriptionPlan>> {
        // Simulate network delay
        delay(300)
        
        // Mock subscription plans - replace with real implementation
        val availablePlans = listOf(
            SubscriptionPlan(
                id = "gold",
                name = "Gold Plan",
                description = "Up to 20 machines",
                price = 350.0,
                currency = "S/.",
                machineLimit = 20,
                isCurrent = false
            ),
            SubscriptionPlan(
                id = "diamond",
                name = "Diamond Plan",
                description = "Up to 50 machines",
                price = 500.0,
                currency = "S/.",
                machineLimit = 50,
                isCurrent = false
            )
        )
        
        return Result.Success(availablePlans)
    }
    
    override suspend fun updateSubscriptionPlan(planId: String): Result<Unit> {
        // Simulate network delay
        delay(1000)
        
        // Mock plan update - replace with real implementation
        return Result.Success(Unit)
    }
}
