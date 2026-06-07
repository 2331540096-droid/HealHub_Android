package com.example.quanlykhambenh.ui.doctor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quanlykhambenh.data.model.Appointment
import com.example.quanlykhambenh.data.repository.SupabaseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DoctorViewModel : ViewModel() {
    private val repository = SupabaseRepository()

    private val _appointments = MutableStateFlow<List<Appointment>>(emptyList())
    val appointments: StateFlow<List<Appointment>> = _appointments

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun fetchAppointments(doctorId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _appointments.value = repository.getDoctorAppointments(doctorId)
            _isLoading.value = false
        }
    }

    fun updateResult(appointmentId: String, diagnosis: String, prescription: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.updateAppointmentResult(appointmentId, diagnosis, prescription)
                onSuccess()
            } catch (e: Exception) {
                // Handle error
            }
            _isLoading.value = false
        }
    }
}
