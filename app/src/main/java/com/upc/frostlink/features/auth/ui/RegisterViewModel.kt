package com.upc.frostlink.features.auth.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upc.frostlink.features.auth.domain.model.RegisterRequest
import com.upc.frostlink.features.auth.domain.model.UserType
import com.upc.frostlink.features.auth.domain.usecase.RegisterUseCase
import com.upc.frostlink.shared.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()
    
    fun onFullNameChange(fullName: String) {
        _uiState.value = _uiState.value.copy(fullName = fullName)
    }
    
    fun onUsernameChange(username: String) {
        _uiState.value = _uiState.value.copy(username = username)
    }
    
    fun onEmailChange(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
    }
    
    fun onPasswordChange(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }
    
    fun onConfirmPasswordChange(confirmPassword: String) {
        _uiState.value = _uiState.value.copy(confirmPassword = confirmPassword)
    }
    
    fun onUserTypeChange(userType: UserType) {
        _uiState.value = _uiState.value.copy(userType = userType)
    }
    
    fun register() {
        val currentState = _uiState.value
        val request = RegisterRequest(
            fullName = currentState.fullName,
            username = currentState.username,
            email = currentState.email,
            password = currentState.password,
            confirmPassword = currentState.confirmPassword,
            userType = currentState.userType
        )
        
        _uiState.value = currentState.copy(isLoading = true, errorMessage = null)
        
        viewModelScope.launch {
            registerUseCase(request).let { result ->
                when (result) {
                    is Result.Success -> {
                        _uiState.value = currentState.copy(
                            isLoading = false,
                            isRegistrationSuccessful = true,
                            user = result.data
                        )
                    }
                    is Result.Error -> {
                        _uiState.value = currentState.copy(
                            isLoading = false,
                            errorMessage = result.exception.message ?: "Registration failed"
                        )
                    }
                    is Result.Loading -> {
                        _uiState.value = currentState.copy(isLoading = true)
                    }
                }
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class RegisterUiState(
    val fullName: String = "",
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val userType: UserType = UserType.CLIENT,
    val isLoading: Boolean = false,
    val isRegistrationSuccessful: Boolean = false,
    val errorMessage: String? = null,
    val user: com.upc.frostlink.features.auth.domain.model.User? = null
)

