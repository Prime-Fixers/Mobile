package com.upc.frostlink.features.auth.domain.usecase

import com.upc.frostlink.features.auth.domain.model.RegisterRequest
import com.upc.frostlink.features.auth.domain.model.User
import com.upc.frostlink.features.auth.domain.repository.AuthRepository
import com.upc.frostlink.shared.utils.Result
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(request: RegisterRequest): Result<User> {
        return if (validateRegisterRequest(request)) {
            authRepository.register(request)
        } else {
            Result.Error(Exception("Invalid registration data"))
        }
    }
    
    private fun validateRegisterRequest(request: RegisterRequest): Boolean {
        return request.fullName.isNotBlank() &&
                request.username.isNotBlank() &&
                request.email.isNotBlank() &&
                request.password.isNotBlank() &&
                request.confirmPassword.isNotBlank() &&
                request.password == request.confirmPassword &&
                isValidEmail(request.email)
    }
    
    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}

