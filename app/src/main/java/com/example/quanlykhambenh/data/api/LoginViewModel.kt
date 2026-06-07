package com.example.quanlykhambenh.data.api

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quanlykhambenh.data.model.LoginResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    private val _loginState = MutableStateFlow<ApiState<LoginResponse>>(ApiState.Idle)
    val loginState: StateFlow<ApiState<LoginResponse>> = _loginState

    fun login(email: String, pass: String) {
        viewModelScope.launch {
            _loginState.value = ApiState.Loading
            try {
                val response = RetrofitClient.apiService.login(mapOf("emailOrPhone" to email, "password" to pass))
                if (response.isSuccessful && response.body() != null) {
                    _loginState.value = ApiState.Success(response.body()!!)
                } else {
                    _loginState.value = ApiState.Error("Sai tài khoản hoặc mật khẩu")
                }
            } catch (e: Exception) {
                _loginState.value = ApiState.Error("Lỗi kết nối: ${e.message}")
            }
        }
    }
}

sealed class ApiState<out T> {
    object Idle : ApiState<Nothing>()
    object Loading : ApiState<Nothing>()
    data class Success<T>(val data: T) : ApiState<T>()
    data class Error(val message: String) : ApiState<Nothing>()
}
