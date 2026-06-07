package com.example.quanlykhambenh.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Hospital(
    val id: String = "",
    val userId: String = "",
    val name: String = "",
    val address: String = "",
    val taxId: String? = null,
    val rating: Float = 5.0f
)

@Serializable
data class Doctor(
    val id: String = "",
    val userId: String = "",
    val hospitalId: String = "",
    val name: String = "",
    val specialty: String = "",
    val bio: String? = null,
    val rating: Float = 5.0f
)

@Serializable
data class Appointment(
    val id: String = "",
    val patientId: String = "",
    val doctorId: String = "",
    val doctorName: String = "",
    val date: String = "",
    val shift: String = "",
    val status: String = "Pending", // Pending, Confirmed, Done, Cancelled
    val diagnosis: String? = null,
    val prescription: String? = null
)
