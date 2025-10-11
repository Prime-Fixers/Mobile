package com.upc.frostlink.features.account.domain.usecase

import com.upc.frostlink.features.account.domain.model.UserProfile
import com.upc.frostlink.features.account.domain.repository.AccountRepository
import com.upc.frostlink.shared.utils.Result
import javax.inject.Inject

class GetUserProfileUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    suspend operator fun invoke(): Result<UserProfile> {
        return accountRepository.getUserProfile()
    }
}
