package com.example.nammayantrashareagricultureself_employment.data

data class User(
    val id: String,
    val name: String,
    val phone: String,
    val location: String,
    val totalRentals: Int,
    val machinesOwned: Int
)
