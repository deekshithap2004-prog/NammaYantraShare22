package com.example.nammayantrashareagricultureself_employment.data

data class RentalRequest(
    val id: String,
    val equipmentId: String,
    val equipmentName: String,
    val date: String,
    val durationHours: Int,
    val totalCost: Double,
    val status: RequestStatus
)

enum class RequestStatus {
    PENDING, ACCEPTED, DECLINED
}
