package com.example.quanlykhambenh.ui.auth

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    onLoginClick: () -> Unit, 
    onBack: () -> Unit,
    authViewModel: AuthViewModel = viewModel()
) {
    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    
    // Account Type Selection
    var selectedRole by remember { mutableStateOf("Bệnh nhân") }
    val roles = listOf("Bệnh nhân", "Cơ sở y tế / Bác sĩ")

    val context = LocalContext.current
    val authState by authViewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        if (authState is AuthState.Success) {
            Toast.makeText(context, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()
            onLoginClick()
        } else if (authState is AuthState.Error) {
            Toast.makeText(context, (authState as AuthState.Error).message, Toast.LENGTH_LONG).show()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Đăng ký tài khoản") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Bạn muốn đăng ký với vai trò gì?", fontWeight = FontWeight.Bold)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                roles.forEach { role ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (role == selectedRole),
                            onClick = { selectedRole = role }
                        )
                        Text(text = role, modifier = Modifier.padding(start = 4.dp), fontSize = 14.sp)
                    }
                }
            }

            HorizontalDivider()

            OutlinedTextField(
                value = name, 
                onValueChange = { name = it }, 
                label = { Text(if (selectedRole == "Bệnh nhân") "Họ và tên" else "Tên Cơ sở / Bác sĩ") }, 
                modifier = Modifier.fillMaxWidth()
            )
            
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email liên hệ") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = phoneNumber, onValueChange = { phoneNumber = it }, label = { Text("Số điện thoại") }, modifier = Modifier.fillMaxWidth())
            
            if (selectedRole != "Bệnh nhân") {
                OutlinedTextField(
                    value = "", 
                    onValueChange = { }, 
                    label = { Text("Mã số thuế / Giấy phép hành nghề") }, 
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Để Admin đối soát duyệt") }
                )
            }

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Mật khẩu") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation()
            )
            
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = { Text("Nhập lại mật khẩu") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (password != confirmPassword) {
                        Toast.makeText(context, "Mật khẩu không khớp", Toast.LENGTH_SHORT).show()
                    } else if (name.isEmpty() || email.isEmpty() || phoneNumber.isEmpty()) {
                        Toast.makeText(context, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                    } else {
                        val role = if (selectedRole == "Bệnh nhân") "patient" else "hospital"
                        Toast.makeText(context, "Đang gửi yêu cầu đăng ký...", Toast.LENGTH_SHORT).show()
                        authViewModel.signUp(email, password, name, role, phoneNumber)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = MaterialTheme.shapes.medium,
                enabled = authState !is AuthState.Loading
            ) {
                if (authState is AuthState.Loading) {
                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                } else {
                    Text("Đăng ký ngay", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
            
            TextButton(onClick = onLoginClick, modifier = Modifier.fillMaxWidth()) {
                Text("Đã có tài khoản? Đăng nhập")
            }
        }
    }
}
