package com.upc.frostlink.features.home.data.repositoryimpl

import com.upc.frostlink.features.home.domain.model.HomeData
import com.upc.frostlink.features.home.domain.repository.HomeRepository
import com.upc.frostlink.shared.utils.Result
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeRepositoryImpl @Inject constructor() : HomeRepository {
    
    override suspend fun getHomeData(): Result<HomeData> {
        // Simulate network delay
        delay(500)
        
        // Mock data - replace with real implementation
        val homeData = HomeData(
            welcomeMessage = "Welcome to Frostlink",
            description = "Intelligent management of refrigeration equipment.",
            equipmentCount = 12,
            activeAlerts = 3,
            temperatureStatus = "Optimal",
            energyConsumption = 85.5
        )
        
        return Result.Success(homeData)
    }
    
    override suspend fun getEquipmentList(): Result<List<com.upc.frostlink.features.home.domain.model.Equipment>> {
        // Simulate network delay
        delay(300)
        
        // Mock equipment data - replace with real implementation
        val equipmentList = listOf(
            com.upc.frostlink.features.home.domain.model.Equipment(
                id = "1",
                name = "Main Refrigeration Unit",
                temperature = -18.5,
                status = com.upc.frostlink.features.home.domain.model.EquipmentStatus.ACTIVE,
                lastMaintenance = "2024-01-15"
            ),
            com.upc.frostlink.features.home.domain.model.Equipment(
                id = "2",
                name = "Cold Storage Room A",
                temperature = -2.0,
                status = com.upc.frostlink.features.home.domain.model.EquipmentStatus.WARNING,
                lastMaintenance = "2024-01-10"
            ),
            com.upc.frostlink.features.home.domain.model.Equipment(
                id = "3",
                name = "Freezer Unit B",
                temperature = -25.0,
                status = com.upc.frostlink.features.home.domain.model.EquipmentStatus.ACTIVE,
                lastMaintenance = "2024-01-20"
            )
        )
        
        return Result.Success(equipmentList)
    }
}
