package com.upc.frostlink.features.machines.domain.usecase

import com.upc.frostlink.features.machines.domain.model.Equipment
import com.upc.frostlink.features.machines.domain.repository.EquipmentRepository
import com.upc.frostlink.shared.utils.Result
import javax.inject.Inject

class GetEquipmentListUseCase @Inject constructor(
    private val equipmentRepository: EquipmentRepository
) {
    suspend operator fun invoke(): Result<List<Equipment>> {
        return equipmentRepository.getEquipmentList()
    }
}
