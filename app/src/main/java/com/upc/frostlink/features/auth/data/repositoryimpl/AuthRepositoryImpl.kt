package com.upc.frostlink.features.auth.data.repositoryimpl

import com.upc.frostlink.features.auth.domain.model.LoginRequest
import com.upc.frostlink.features.auth.domain.model.RegisterRequest
import com.upc.frostlink.features.auth.domain.model.User
import com.upc.frostlink.features.auth.domain.model.UserType
import com.upc.frostlink.features.auth.domain.repository.AuthRepository
import com.upc.frostlink.shared.utils.Result
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor() : AuthRepository {
    
    // Mock implementation - replace with real API calls
    private var currentUser: User? = null
    
    override suspend fun login(request: LoginRequest): Result<User> {
        // Simulate network delay
        delay(1000)
        
        // Mock authentication - replace with real implementation
        return if (request.username == "admin" && request.password == "password") {
            val user = User(
                id = "1",
                fullName = "Admin User",
                username = request.username,
                email = "admin@frostlink.com",
                userType = UserType.CLIENT,
                isAuthenticated = true
            )
            currentUser = user
            Result.Success(user)
        } else {
            Result.Error(Exception("Invalid credentials"))
        }
    }
    
    override suspend fun register(request: RegisterRequest): Result<User> {
        // Simulate network delay
        delay(1000)
        
        // Mock registration - replace with real implementation
        val user = User(
            id = System.currentTimeMillis().toString(),
            fullName = request.fullName,
            username = request.username,
            email = request.email,
            userType = request.userType,
            isAuthenticated = true
        )
        currentUser = user
        return Result.Success(user)
    }
    
    override suspend fun logout(): Result<Unit> {
        currentUser = null
        return Result.Success(Unit)
    }
    
    override suspend fun getCurrentUser(): User? {
        return currentUser
    }
    
    override suspend fun isUserLoggedIn(): Boolean {
        return currentUser?.isAuthenticated == true
    }
}

