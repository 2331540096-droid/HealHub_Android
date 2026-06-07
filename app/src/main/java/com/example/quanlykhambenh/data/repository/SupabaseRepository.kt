package com.example.quanlykhambenh.data.repository

import com.example.quanlykhambenh.data.api.SupabaseClient
import com.example.quanlykhambenh.data.model.*
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns

class SupabaseRepository {
    private val client = SupabaseClient.client

    // --- AUTH ---
    suspend fun getUserProfile(userId: String): User? {
        return try {
            client.from("users")
                .select(columns = Columns.ALL) {
                    filter {
                        eq("id", userId)
                    }
                }
                .decodeSingle<User>()
        } catch (e: Exception) { null }
    }

    suspend fun signUp(user: User) {
        client.from("users").insert(user)
    }

    // --- PATIENT ---
    suspend fun getHospitals(): List<Hospital> {
        return try {
            client.from("hospitals").select().decodeList<Hospital>()
        } catch (e: Exception) { emptyList() }
    }

    suspend fun getDoctorsByHospital(hospitalId: String): List<Doctor> {
        return try {
            client.from("doctors")
                .select {
                    filter {
                        eq("hospitalId", hospitalId)
                    }
                }
                .decodeList<Doctor>()
        } catch (e: Exception) { emptyList() }
    }

    suspend fun bookAppointment(appointment: Appointment) {
        client.from("appointments").insert(appointment)
    }

    suspend fun getPatientAppointments(patientId: String): List<Appointment> {
        return try {
            client.from("appointments")
                .select {
                    filter {
                        eq("patientId", patientId)
                    }
                }
                .decodeList<Appointment>()
        } catch (e: Exception) { emptyList() }
    }

    // --- DOCTOR ---
    suspend fun getDoctorAppointments(doctorId: String): List<Appointment> {
        return try {
            client.from("appointments")
                .select {
                    filter {
                        eq("doctorId", doctorId)
                    }
                }
                .decodeList<Appointment>()
        } catch (e: Exception) { emptyList() }
    }

    suspend fun updateAppointmentResult(appointmentId: String, diagnosis: String, prescription: String) {
        client.from("appointments").update(
            {
                set("diagnosis", diagnosis)
                set("prescription", prescription)
                set("status", "Done")
            }
        ) {
            filter {
                eq("id", appointmentId)
            }
        }
    }

    // --- ADMIN ---
    suspend fun getAllUsers(): List<User> {
        return try {
            client.from("users").select().decodeList<User>()
        } catch (e: Exception) { emptyList() }
    }

    suspend fun updateUserStatus(userId: String, isActive: Boolean, reason: String) {
        client.from("users").update(
            {
                set("isActive", isActive)
                set("lockReason", reason)
            }
        ) {
            filter {
                eq("id", userId)
            }
        }
    }

    suspend fun seedDatabase() {
        // Logic seeding if needed
    }
}
