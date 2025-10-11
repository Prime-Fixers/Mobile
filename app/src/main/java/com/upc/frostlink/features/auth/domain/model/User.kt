package com.upc.frostlink.features.auth.domain.model

data class User(
    val id: String,
    val fullName: String,
    val username: String,
    val email: String,
    val userType: UserType,
    val isAuthenticated: Boolean = false
)

enum class UserType {
    CLIENT,
    COMPANY
}

data class LoginRequest(
    val username: String,
    val password: String
)

data class RegisterRequest(
    val fullName: String,
    val username: String,
    val email: String,
    val password: String,
    val confirmPassword: String,
    val userType: UserType
)

