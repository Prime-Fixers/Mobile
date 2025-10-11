package com.upc.frostlink.features.auth.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upc.frostlink.features.auth.domain.model.LoginRequest
import com.upc.frostlink.features.auth.domain.usecase.LoginUseCase
import com.upc.frostlink.shared.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()
    
    fun onUsernameChange(username: String) {
        _uiState.value = _uiState.value.copy(username = username)
    }
    
    fun onPasswordChange(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }
    
    fun onRememberMeChange(rememberMe: Boolean) {
        _uiState.value = _uiState.value.copy(rememberMe = rememberMe)
    }
    
    fun login() {
        val currentState = _uiState.value
        val request = LoginRequest(
            username = currentState.username,
            password = currentState.password
        )
        
        _uiState.value = currentState.copy(isLoading = true, errorMessage = null)
        
        viewModelScope.launch {
            loginUseCase(request).let { result ->
                when (result) {
                    is Result.Success -> {
                        _uiState.value = currentState.copy(
                            isLoading = false,
                            isLoginSuccessful = true,
                            user = result.data
                        )
                    }
                    is Result.Error -> {
                        _uiState.value = currentState.copy(
                            isLoading = false,
                            errorMessage = result.exception.message ?: "Login failed"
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

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val rememberMe: Boolean = false,
    val isLoading: Boolean = false,
    val isLoginSuccessful: Boolean = false,
    val errorMessage: String? = null,
    val user: com.upc.frostlink.features.auth.domain.model.User? = null
)

