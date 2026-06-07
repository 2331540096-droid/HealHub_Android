package com.example.quanlykhambenh.ui.hospital

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditDoctorScreen(doctorId: String, onBack: () -> Unit) {
    var name by remember { mutableStateOf("BS. Nguyễn Văn B") }
    var phone by remember { mutableStateOf("0908889999") }
    var bio by remember { mutableStateOf("Thông tin bác sĩ hiện tại...") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Chỉnh sửa thông tin BS") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Chỉnh sửa thông tin cho mã số: $doctorId", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Tên bác sĩ") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Số điện thoại") }, modifier = Modifier.fillMaxWidth())
            
            Text("Thông tin bác sĩ (CV):", fontWeight = FontWeight.Bold)
            OutlinedTextField(value = bio, onValueChange = { bio = it }, modifier = Modifier.fillMaxWidth(), minLines = 5)
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = { /* Update logic */ onBack() },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Lưu thay đổi", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
