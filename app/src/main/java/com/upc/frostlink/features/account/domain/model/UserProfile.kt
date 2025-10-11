package com.upc.frostlink.features.account.domain.model

data class UserProfile(
    val companyName: String,
    val email: String,
    val username: String,
    val planType: SubscriptionPlan,
    val planDescription: String
)

data class SubscriptionPlan(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val currency: String = "S/.",
    val machineLimit: Int,
    val isCurrent: Boolean = false
)

enum class PlanType {
    BRONZE,
    GOLD,
    DIAMOND
}
