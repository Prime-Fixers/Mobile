package com.upc.frostlink.features.account.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upc.frostlink.features.account.domain.model.SubscriptionPlan
import com.upc.frostlink.features.account.domain.model.UserProfile
import com.upc.frostlink.features.account.domain.usecase.GetAvailablePlansUseCase
import com.upc.frostlink.features.account.domain.usecase.GetUserProfileUseCase
import com.upc.frostlink.features.account.domain.usecase.UpdateSubscriptionPlanUseCase
import com.upc.frostlink.shared.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val getAvailablePlansUseCase: GetAvailablePlansUseCase,
    private val updateSubscriptionPlanUseCase: UpdateSubscriptionPlanUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(AccountUiState())
    val uiState: StateFlow<AccountUiState> = _uiState.asStateFlow()
    
    init {
        loadUserData()
    }
    
    fun loadUserData() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        
        viewModelScope.launch {
            // Load user profile
            getUserProfileUseCase().let { profileResult ->
                when (profileResult) {
                    is Result.Success -> {
                        _uiState.value = _uiState.value.copy(
                            userProfile = profileResult.data
                        )
                    }
                    is Result.Error -> {
                        _uiState.value = _uiState.value.copy(
                            errorMessage = profileResult.exception.message ?: "Failed to load profile"
                        )
                    }
                    is Result.Loading -> { /* Already loading */ }
                }
            }
            
            // Load available plans
            getAvailablePlansUseCase().let { plansResult ->
                when (plansResult) {
                    is Result.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            availablePlans = plansResult.data
                        )
                    }
                    is Result.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = plansResult.exception.message ?: "Failed to load plans"
                        )
                    }
                    is Result.Loading -> { /* Already loading */ }
                }
            }
        }
    }
    
    fun updatePlan(planId: String) {
        _uiState.value = _uiState.value.copy(isUpdatingPlan = true)
        
        viewModelScope.launch {
            updateSubscriptionPlanUseCase(planId).let { result ->
                when (result) {
                    is Result.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isUpdatingPlan = false,
                            showPlanUpdatedMessage = true
                        )
                        // Reload data to reflect changes
                        loadUserData()
                    }
                    is Result.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isUpdatingPlan = false,
                            errorMessage = result.exception.message ?: "Failed to update plan"
                        )
                    }
                    is Result.Loading -> { /* Already updating */ }
                }
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
    
    fun clearPlanUpdatedMessage() {
        _uiState.value = _uiState.value.copy(showPlanUpdatedMessage = false)
    }
}

data class AccountUiState(
    val isLoading: Boolean = false,
    val userProfile: UserProfile? = null,
    val availablePlans: List<SubscriptionPlan> = emptyList(),
    val isUpdatingPlan: Boolean = false,
    val errorMessage: String? = null,
    val showPlanUpdatedMessage: Boolean = false
)
