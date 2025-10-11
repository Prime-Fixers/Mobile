package com.upc.frostlink.features.machines.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upc.frostlink.features.machines.domain.model.Equipment
import com.upc.frostlink.features.machines.domain.usecase.GetEquipmentListUseCase
import com.upc.frostlink.shared.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MachinesViewModel @Inject constructor(
    private val getEquipmentListUseCase: GetEquipmentListUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(MachinesUiState())
    val uiState: StateFlow<MachinesUiState> = _uiState.asStateFlow()
    
    init {
        loadEquipmentList()
    }
    
    fun loadEquipmentList() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        
        viewModelScope.launch {
            getEquipmentListUseCase().let { result ->
                when (result) {
                    is Result.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            equipmentList = result.data
                        )
                    }
                    is Result.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = result.exception.message ?: "Failed to load equipment"
                        )
                    }
                    is Result.Loading -> {
                        _uiState.value = _uiState.value.copy(isLoading = true)
                    }
                }
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class MachinesUiState(
    val isLoading: Boolean = false,
    val equipmentList: List<Equipment> = emptyList(),
    val errorMessage: String? = null
)
