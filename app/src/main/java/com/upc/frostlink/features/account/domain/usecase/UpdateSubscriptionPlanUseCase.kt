package com.upc.frostlink.features.account.domain.usecase

import com.upc.frostlink.features.account.domain.repository.AccountRepository
import com.upc.frostlink.shared.utils.Result
import javax.inject.Inject

class UpdateSubscriptionPlanUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    suspend operator fun invoke(planId: String): Result<Unit> {
        return accountRepository.updateSubscriptionPlan(planId)
    }
}
