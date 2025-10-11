package com.upc.frostlink.features.auth.domain.usecase

import com.upc.frostlink.features.auth.domain.model.LoginRequest
import com.upc.frostlink.features.auth.domain.model.User
import com.upc.frostlink.features.auth.domain.repository.AuthRepository
import com.upc.frostlink.shared.utils.Result
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(request: LoginRequest): Result<User> {
        return if (validateLoginRequest(request)) {
            authRepository.login(request)
        } else {
            Result.Error(Exception("Invalid login credentials"))
        }
    }
    
    private fun validateLoginRequest(request: LoginRequest): Boolean {
        return request.username.isNotBlank() && request.password.isNotBlank()
    }
}

