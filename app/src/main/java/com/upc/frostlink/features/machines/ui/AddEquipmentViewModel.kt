package com.upc.frostlink.features.machines.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upc.frostlink.features.machines.domain.model.EquipmentRequest
import com.upc.frostlink.features.machines.domain.usecase.AddEquipmentUseCase
import com.upc.frostlink.shared.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEquipmentViewModel @Inject constructor(
    private val addEquipmentUseCase: AddEquipmentUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(AddEquipmentUiState())
    val uiState: StateFlow<AddEquipmentUiState> = _uiState.asStateFlow()
    
    fun onNameChange(name: String) {
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(name = name)
        )
    }
    
    fun onTypeChange(type: String) {
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(type = type)
        )
    }
    
    fun onModelChange(model: String) {
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(model = model)
        )
    }
    
    fun onManufacturerChange(manufacturer: String) {
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(manufacturer = manufacturer)
        )
    }
    
    fun onSerialNumberChange(serialNumber: String) {
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(serialNumber = serialNumber)
        )
    }
    
    fun onCodeChange(code: String) {
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(code = code)
        )
    }
    
    fun onInstallationDateChange(installationDate: String) {
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(installationDate = installationDate)
        )
    }
    
    fun onEnergyConsumptionChange(energyConsumption: String) {
        val value = energyConsumption.toDoubleOrNull() ?: 0.0
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(energyConsumption = value)
        )
    }
    
    fun onLocationChange(location: String) {
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(location = location)
        )
    }
    
    fun onAddressChange(address: String) {
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(address = address)
        )
    }
    
    fun onTemperatureChange(temperature: String) {
        val value = temperature.toDoubleOrNull() ?: 0.0
        _uiState.value = _uiState.value.copy(
            equipmentRequest = _uiState.value.equipmentRequest.copy(temperature = value)
        )
    }
    
    fun addEquipment() {
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
        
        viewModelScope.launch {
            addEquipmentUseCase(_uiState.value.equipmentRequest).let { result ->
                when (result) {
                    is Result.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            isSuccess = true,
                            equipmentRequest = EquipmentRequest() // Reset form
                        )
                    }
                    is Result.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = result.exception.message ?: "Failed to add equipment"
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
    
    fun clearSuccess() {
        _uiState.value = _uiState.value.copy(isSuccess = false)
    }
}

data class AddEquipmentUiState(
    val equipmentRequest: EquipmentRequest = EquipmentRequest(),
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)
