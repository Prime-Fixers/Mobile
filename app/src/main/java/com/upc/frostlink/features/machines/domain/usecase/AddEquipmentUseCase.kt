package com.upc.frostlink.features.machines.domain.usecase

import com.upc.frostlink.features.machines.domain.model.Equipment
import com.upc.frostlink.features.machines.domain.model.EquipmentRequest
import com.upc.frostlink.features.machines.domain.repository.EquipmentRepository
import com.upc.frostlink.shared.utils.Result
import javax.inject.Inject

class AddEquipmentUseCase @Inject constructor(
    private val equipmentRepository: EquipmentRepository
) {
    suspend operator fun invoke(equipmentRequest: EquipmentRequest): Result<Equipment> {
        return if (validateEquipmentRequest(equipmentRequest)) {
            equipmentRepository.addEquipment(equipmentRequest)
        } else {
            Result.Error(Exception("Invalid equipment data"))
        }
    }
    
    private fun validateEquipmentRequest(request: EquipmentRequest): Boolean {
        return request.name.isNotBlank() &&
                request.type.isNotBlank() &&
                request.model.isNotBlank() &&
                request.manufacturer.isNotBlank() &&
                request.serialNumber.isNotBlank() &&
                request.code.isNotBlank() &&
                request.installationDate.isNotBlank() &&
                request.location.isNotBlank() &&
                request.address.isNotBlank() &&
                request.energyConsumption > 0 &&
                request.temperature >= -50 && request.temperature <= 50
    }
}
