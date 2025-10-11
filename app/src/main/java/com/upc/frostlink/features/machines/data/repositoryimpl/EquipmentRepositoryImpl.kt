package com.upc.frostlink.features.machines.data.repositoryimpl

import com.upc.frostlink.features.machines.domain.model.Equipment
import com.upc.frostlink.features.machines.domain.model.EquipmentRequest
import com.upc.frostlink.features.machines.domain.model.EquipmentStatus
import com.upc.frostlink.features.machines.domain.repository.EquipmentRepository
import com.upc.frostlink.shared.utils.Result
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EquipmentRepositoryImpl @Inject constructor() : EquipmentRepository {
    
    private var equipmentList = mutableListOf(
        Equipment(
            id = "1",
            name = "Vertical display case for frozen foods",
            type = "Display Case",
            model = "VC-2000",
            manufacturer = "CoolTech",
            serialNumber = "VC2000-001",
            code = "VC001",
            installationDate = "2023-01-15",
            energyConsumption = 2.5,
            location = "Main Warehouse",
            address = "Warehouse A, Section 1",
            temperature = 22.5,
            status = EquipmentStatus.NORMAL,
            lastMaintenance = "2024-01-10"
        ),
        Equipment(
            id = "2",
            name = "Ice Cream Display",
            type = "Freezer Display",
            model = "ID-1500",
            manufacturer = "FrostMaster",
            serialNumber = "ID1500-002",
            code = "ID002",
            installationDate = "2023-03-20",
            energyConsumption = 3.2,
            location = "Production area",
            address = "Production Floor, Zone B",
            temperature = 10.4,
            status = EquipmentStatus.NORMAL,
            lastMaintenance = "2024-01-05"
        )
    )
    
    override suspend fun getEquipmentList(): Result<List<Equipment>> {
        // Simulate network delay
        delay(500)
        
        return Result.Success(equipmentList.toList())
    }
    
    override suspend fun addEquipment(equipment: EquipmentRequest): Result<Equipment> {
        // Simulate network delay
        delay(1000)
        
        val newEquipment = Equipment(
            id = (equipmentList.size + 1).toString(),
            name = equipment.name,
            type = equipment.type,
            model = equipment.model,
            manufacturer = equipment.manufacturer,
            serialNumber = equipment.serialNumber,
            code = equipment.code,
            installationDate = equipment.installationDate,
            energyConsumption = equipment.energyConsumption,
            location = equipment.location,
            address = equipment.address,
            temperature = equipment.temperature,
            status = EquipmentStatus.NORMAL
        )
        
        equipmentList.add(newEquipment)
        return Result.Success(newEquipment)
    }
    
    override suspend fun updateEquipment(id: String, equipment: EquipmentRequest): Result<Equipment> {
        // Simulate network delay
        delay(800)
        
        val existingEquipment = equipmentList.find { it.id == id }
            ?: return Result.Error(Exception("Equipment not found"))
        
        val updatedEquipment = existingEquipment.copy(
            name = equipment.name,
            type = equipment.type,
            model = equipment.model,
            manufacturer = equipment.manufacturer,
            serialNumber = equipment.serialNumber,
            code = equipment.code,
            installationDate = equipment.installationDate,
            energyConsumption = equipment.energyConsumption,
            location = equipment.location,
            address = equipment.address,
            temperature = equipment.temperature
        )
        
        val index = equipmentList.indexOfFirst { it.id == id }
        equipmentList[index] = updatedEquipment
        
        return Result.Success(updatedEquipment)
    }
    
    override suspend fun deleteEquipment(id: String): Result<Unit> {
        // Simulate network delay
        delay(500)
        
        equipmentList.removeAll { it.id == id }
        return Result.Success(Unit)
    }
    
    override suspend fun getEquipmentById(id: String): Result<Equipment> {
        // Simulate network delay
        delay(300)
        
        val equipment = equipmentList.find { it.id == id }
            ?: return Result.Error(Exception("Equipment not found"))
        
        return Result.Success(equipment)
    }
}
