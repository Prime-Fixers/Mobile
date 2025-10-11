package com.upc.frostlink.features.auth.domain.repository

import com.upc.frostlink.features.auth.domain.model.LoginRequest
import com.upc.frostlink.features.auth.domain.model.RegisterRequest
import com.upc.frostlink.features.auth.domain.model.User
import com.upc.frostlink.shared.utils.Result

interface AuthRepository {
    suspend fun login(request: LoginRequest): Result<User>
    suspend fun register(request: RegisterRequest): Result<User>
    suspend fun logout(): Result<Unit>
    suspend fun getCurrentUser(): User?
    suspend fun isUserLoggedIn(): Boolean
}

