package com.upc.frostlink.features.machines.domain.model

data class Equipment(
    val id: String,
    val name: String,
    val type: String,
    val model: String,
    val manufacturer: String,
    val serialNumber: String,
    val code: String,
    val installationDate: String,
    val energyConsumption: Double,
    val location: String,
    val address: String,
    val temperature: Double,
    val status: EquipmentStatus,
    val lastMaintenance: String? = null
)

data class EquipmentRequest(
    val name: String = "",
    val type: String = "",
    val model: String = "",
    val manufacturer: String = "",
    val serialNumber: String = "",
    val code: String = "",
    val installationDate: String = "",
    val energyConsumption: Double = 0.0,
    val location: String = "",
    val address: String = "",
    val temperature: Double = 0.0
)

enum class EquipmentStatus {
    NORMAL,
    WARNING,
    CRITICAL,
    OFFLINE
}
