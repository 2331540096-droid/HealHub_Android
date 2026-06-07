package com.example.quanlykhambenh.ui.patient

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quanlykhambenh.data.model.Appointment
import com.example.quanlykhambenh.data.model.Hospital
import com.example.quanlykhambenh.data.repository.SupabaseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PatientViewModel : ViewModel() {
    private val repository = SupabaseRepository()

    private val _hospitals = MutableStateFlow<List<Hospital>>(emptyList())
    val hospitals: StateFlow<List<Hospital>> = _hospitals

    private val _doctors = MutableStateFlow<List<com.example.quanlykhambenh.data.model.Doctor>>(emptyList())
    val doctors: StateFlow<List<com.example.quanlykhambenh.data.model.Doctor>> = _doctors

    private val _appointments = MutableStateFlow<List<Appointment>>(emptyList())
    val appointments: StateFlow<List<Appointment>> = _appointments

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun fetchHospitals() {
        viewModelScope.launch {
            _isLoading.value = true
            _hospitals.value = repository.getHospitals()
            _isLoading.value = false
        }
    }

    fun fetchDoctors(hospitalId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _doctors.value = repository.getDoctorsByHospital(hospitalId)
            _isLoading.value = false
        }
    }

    fun bookAppointment(appointment: Appointment, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.bookAppointment(appointment)
                onSuccess()
            } catch (e: Exception) {
                // Handle error
            }
            _isLoading.value = false
        }
    }

    fun updateProfile(userId: String, data: Map<String, Any>, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.updateUserStatus(userId, true, "") // Using common update function
                onSuccess()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
