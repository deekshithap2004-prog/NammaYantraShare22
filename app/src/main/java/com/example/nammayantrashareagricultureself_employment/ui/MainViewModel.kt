package com.example.nammayantrashareagricultureself_employment.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammayantrashareagricultureself_employment.data.Equipment
import com.example.nammayantrashareagricultureself_employment.data.EquipmentType
import com.example.nammayantrashareagricultureself_employment.data.RentalRequest
import com.example.nammayantrashareagricultureself_employment.data.RequestStatus
import com.example.nammayantrashareagricultureself_employment.data.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class MainViewModel : ViewModel() {

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _equipmentList = MutableStateFlow<List<Equipment>>(emptyList())
    val equipmentList: StateFlow<List<Equipment>> = _equipmentList.asStateFlow()

    private val _rentalRequests = MutableStateFlow<List<RentalRequest>>(emptyList())
    val rentalRequests: StateFlow<List<RentalRequest>> = _rentalRequests.asStateFlow()

    init {
        loadMockData()
    }

    fun login(phone: String) {
        // Simulated login logic
        _currentUser.value = User(
            id = "user_123",
            name = "Gagan N",
            phone = phone,
            location = "Mandya, Karnataka",
            totalRentals = 12,
            machinesOwned = 2
        )
        _isLoggedIn.value = true
    }

    fun logout() {
        _currentUser.value = null
        _isLoggedIn.value = false
    }

    private fun loadMockData() {
        _equipmentList.value = listOf(
            Equipment(
                id = "1",
                name = "John Deere 5050D",
                type = EquipmentType.TRACTOR,
                hourlyRate = 500.0,
                dailyRate = 4000.0,
                ownerName = "Rajesh Kumar",
                distanceKm = 2.5,
                isAvailable = true,
                lastServiceDate = "2023-10-15",
                conditionRating = 4.5f
            ),
            Equipment(
                id = "2",
                name = "Mahindra Arjun 555",
                type = EquipmentType.TRACTOR,
                hourlyRate = 450.0,
                dailyRate = 3500.0,
                ownerName = "Suresh Patel",
                distanceKm = 1.2,
                isAvailable = true,
                lastServiceDate = "2023-11-02",
                conditionRating = 4.2f
            ),
            Equipment(
                id = "3",
                name = "Kubota Rice Harvester",
                type = EquipmentType.HARVESTER,
                hourlyRate = 1200.0,
                dailyRate = 9000.0,
                ownerName = "Mahesh Gowda",
                distanceKm = 5.0,
                isAvailable = false,
                lastServiceDate = "2023-09-20",
                conditionRating = 4.8f
            ),
            Equipment(
                id = "4",
                name = "Stihl Power Sprayer",
                type = EquipmentType.SPRAYER,
                hourlyRate = 200.0,
                dailyRate = 1500.0,
                ownerName = "Ramesh Naik",
                distanceKm = 0.8,
                isAvailable = true,
                lastServiceDate = "2023-12-01",
                conditionRating = 4.0f
            )
        )
    }

    fun calculateTotalCost(equipment: Equipment, hours: Int): Double {
        val days = hours / 24
        val remainingHours = hours % 24
        
        var total = days * equipment.dailyRate
        
        // If remaining hours cost more than a full day, just charge for an extra day
        val remainingCost = remainingHours * equipment.hourlyRate
        total += if (remainingCost > equipment.dailyRate) {
            equipment.dailyRate
        } else {
            remainingCost
        }
        
        // Edge case: if total hours < 24 but total hourly cost > daily rate
        if (hours < 24 && (hours * equipment.hourlyRate) > equipment.dailyRate) {
            return equipment.dailyRate
        }

        return if (hours < 24) hours * equipment.hourlyRate else total
    }

    fun sendRentalRequest(equipment: Equipment, hours: Int, date: String) {
        val actualCost = calculateTotalCost(equipment, hours)

        val request = RentalRequest(
            id = UUID.randomUUID().toString(),
            equipmentId = equipment.id,
            equipmentName = equipment.name,
            date = date,
            durationHours = hours,
            totalCost = actualCost,
            status = RequestStatus.PENDING
        )
        
        _rentalRequests.value = _rentalRequests.value + request
    }
}
