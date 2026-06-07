package com.example.quanlykhambenh.data.api

import com.example.quanlykhambenh.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // AUTH
    @POST("auth/login")
    suspend fun login(@Body request: Map<String, String>): Response<LoginResponse>

    @POST("auth/signup")
    suspend fun signUp(@Body request: Map<String, String>): Response<User>

    // PATIENT
    @GET("patient/hospitals")
    suspend fun getHospitals(): Response<List<Hospital>>

    @GET("patient/appointments")
    suspend fun getMyAppointments(@Query("userId") userId: String): Response<List<Appointment>>

    @POST("patient/booking")
    suspend fun bookAppointment(@Body appointment: Appointment): Response<Appointment>

    // DOCTOR
    @GET("doctor/appointments")
    suspend fun getDoctorAppointments(@Query("doctorId") doctorId: String): Response<List<Appointment>>

    @PUT("doctor/appointments/{id}")
    suspend fun updateExaminationResult(@Path("id") id: String, @Body result: Map<String, String>): Response<Appointment>

    // ADMIN
    @GET("admin/users")
    suspend fun getAllUsers(): Response<List<User>>

    @PUT("admin/users/{id}/lock")
    suspend fun lockUser(@Path("id") id: String, @Body reason: Map<String, String>): Response<User>
}
