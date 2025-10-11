package com.upc.frostlink.features.machines.domain.repository

import com.upc.frostlink.features.machines.domain.model.Equipment
import com.upc.frostlink.features.machines.domain.model.EquipmentRequest
import com.upc.frostlink.shared.utils.Result

interface EquipmentRepository {
    suspend fun getEquipmentList(): Result<List<Equipment>>
    suspend fun addEquipment(equipment: EquipmentRequest): Result<Equipment>
    suspend fun updateEquipment(id: String, equipment: EquipmentRequest): Result<Equipment>
    suspend fun deleteEquipment(id: String): Result<Unit>
    suspend fun getEquipmentById(id: String): Result<Equipment>
}
