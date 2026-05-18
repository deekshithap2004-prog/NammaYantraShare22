package com.example.nammayantrashareagricultureself_employment.data

data class Equipment(
    val id: String,
    val name: String,
    val type: EquipmentType,
    val hourlyRate: Double,
    val dailyRate: Double,
    val ownerName: String,
    val distanceKm: Double,
    val isAvailable: Boolean,
    val lastServiceDate: String,
    val conditionRating: Float
)

enum class EquipmentType {
    TRACTOR, HARVESTER, SPRAYER, OTHER
}
