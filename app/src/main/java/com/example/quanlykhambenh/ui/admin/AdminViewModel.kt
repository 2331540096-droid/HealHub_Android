package com.example.quanlykhambenh.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quanlykhambenh.data.model.User
import com.example.quanlykhambenh.data.repository.SupabaseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AdminViewModel : ViewModel() {
    private val repository = SupabaseRepository()

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun fetchAllUsers() {
        viewModelScope.launch {
            _isLoading.value = true
            _users.value = repository.getAllUsers()
            _isLoading.value = false
        }
    }

    fun toggleUserStatus(userId: String, isActive: Boolean, reason: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.updateUserStatus(userId, isActive, reason)
                fetchAllUsers()
            } catch (e: Exception) {
                // Error handling
            }
            _isLoading.value = false
        }
    }
}
