package com.example.quanlykhambenh.data.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String = "",
    val email: String = "",
    val name: String = "",
    val role: String = "patient", // patient, doctor, hospital, admin
    val phoneNumber: String? = null,
    val isActive: Boolean = true,
    val lockReason: String? = null,
    // Thông tin sức khỏe bổ sung cho Bệnh nhân
    val height: String = "",
    val weight: String = "",
    val bloodType: String = "",
    val allergies: String = "",
    val chronicDiseases: String = ""
)

@Serializable
data class LoginResponse(
    val token: String = "",
    val user: User = User()
)
