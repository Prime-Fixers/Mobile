package com.upc.frostlink.features.home.domain.model

data class HomeData(
    val welcomeMessage: String,
    val description: String,
    val equipmentCount: Int,
    val activeAlerts: Int,
    val temperatureStatus: String,
    val energyConsumption: Double
)

data class Equipment(
    val id: String,
    val name: String,
    val temperature: Double,
    val status: EquipmentStatus,
    val lastMaintenance: String
)

enum class EquipmentStatus {
    ACTIVE,
    WARNING,
    CRITICAL,
    OFFLINE
}
