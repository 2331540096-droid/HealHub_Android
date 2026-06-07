package com.example.quanlykhambenh.ui.doctor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorProfileScreen(onBack: () -> Unit, onLogout: () -> Unit) {
    var name by remember { mutableStateOf("BS. Nguyễn Văn B") }
    var phone by remember { mutableStateOf("0908889999") }
    var email by remember { mutableStateOf("bsnguyenvanb@gmail.com") }
    var address by remember { mutableStateOf("456 Đường ABC, Quận 1, TP.HCM") }
    var bio by remember { mutableStateOf("Bác sĩ có 10 năm kinh nghiệm trong ngành Nội tổng quát. Tốt nghiệp ĐH Y Dược...") }
    val doctorId = "BS001"
    val rating = 4.9f
    val specialty = "Nội tổng quát"
    val clinic = "Phòng khám Đa khoa Quốc tế"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hồ sơ bác sĩ") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                Surface(
                    modifier = Modifier.size(100.dp).clip(CircleShape),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.fillMaxSize(), tint = MaterialTheme.colorScheme.secondary)
                }
                FilledIconButton(onClick = { /* Change avatar */ }, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(name, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Mã số bác sĩ: $doctorId", color = Color.Gray)
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                Text(" $rating", fontWeight = FontWeight.Medium)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ProfileInfoRow(label = "Chuyên ngành", value = specialty)
                    ProfileInfoRow(label = "Phòng khám", value = clinic)
                    
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Số điện thoại") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Địa chỉ") }, modifier = Modifier.fillMaxWidth())
                    
                    Text("Giới thiệu bản thân (CV):", fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = bio, 
                        onValueChange = { bio = it }, 
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Button(onClick = { /* Update */ }, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Text("Cập nhật thông tin")
            }
            
            TextButton(onClick = onLogout, colors = ButtonDefaults.textButtonColors(contentColor = Color.Red)) {
                Text("Đăng xuất")
            }
        }
    }
}

@Composable
fun ProfileInfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Color.Gray)
        Text(value, fontWeight = FontWeight.Medium)
    }
}
