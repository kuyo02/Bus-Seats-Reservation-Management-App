package com.example.busseatreservationmanagementapp.models

data class Transaction(
    val id: String = "",
    val passengerId: String = "",
    val amount: String = "",
    val phoneNumber: String = "",
    val transactionId: String = "", // e.g., M-Pesa Receipt Number
    val status: String = "Pending",
    val timestamp: Long = System.currentTimeMillis()
)
