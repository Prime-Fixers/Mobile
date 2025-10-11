package com.upc.frostlink.features.account.domain.repository

import com.upc.frostlink.features.account.domain.model.SubscriptionPlan
import com.upc.frostlink.features.account.domain.model.UserProfile
import com.upc.frostlink.shared.utils.Result

interface AccountRepository {
    suspend fun getUserProfile(): Result<UserProfile>
    suspend fun getAvailablePlans(): Result<List<SubscriptionPlan>>
    suspend fun updateSubscriptionPlan(planId: String): Result<Unit>
}
