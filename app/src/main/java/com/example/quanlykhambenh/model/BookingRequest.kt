package com.example.quanlykhambenh.model

data class BookingRequest(
    val id: String,
    val patientName: String,
    val symptom: String,
    val date: String,
    val status: String // "Pending", "Confirmed", "Rejected", "Completed"
)
