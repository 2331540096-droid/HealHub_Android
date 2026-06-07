package com.example.quanlykhambenh.ui.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quanlykhambenh.data.api.SupabaseClient
import com.example.quanlykhambenh.data.model.User
import com.example.quanlykhambenh.data.repository.SupabaseRepository
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val repository = SupabaseRepository()
    private val auth = SupabaseClient.client.auth

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    fun signUp(emailInput: String, pass: String, name: String, role: String, phone: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            try {
                Log.d("AUTH", "Bắt đầu đăng ký cho: $emailInput")
                auth.signUpWith(Email) {
                    email = emailInput
                    password = pass
                }
                
                val userId = auth.currentUserOrNull()?.id ?: ""
                Log.d("AUTH", "Auth thành công, ID: $userId")
                
                val newUser = User(id = userId, email = emailInput, name = name, role = role, phoneNumber = phone)
                repository.signUp(newUser)
                
                _authState.value = AuthState.Success(newUser)
            } catch (e: Exception) {
                Log.e("AUTH", "Lỗi đăng ký: ${e.message}")
                _authState.value = AuthState.Error("Lỗi: ${e.localizedMessage ?: "Không xác định"}")
            }
        }
    }

    fun login(emailInput: String, pass: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            try {
                auth.signInWith(Email) {
                    email = emailInput
                    password = pass
                }
                val userId = auth.currentUserOrNull()?.id ?: ""
                val userProfile = repository.getUserProfile(userId)
                
                if (userProfile != null) {
                    if (!userProfile.isActive) {
                        _authState.value = AuthState.Error("Tài khoản bị khóa: ${userProfile.lockReason}")
                        auth.signOut()
                    } else {
                        _authState.value = AuthState.Success(userProfile)
                    }
                } else {
                    _authState.value = AuthState.Error("Không tìm thấy hồ sơ người dùng trong Database")
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error("Sai tài khoản hoặc mật khẩu")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            auth.signOut()
            _authState.value = AuthState.Idle
        }
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val user: User) : AuthState()
    data class Error(val message: String) : AuthState()
}
