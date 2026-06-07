package com.example.quanlykhambenh.ui.hospital

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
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
fun HospitalProfileScreen(onBack: () -> Unit, onLogout: () -> Unit) {
    var name by remember { mutableStateOf("Phòng khám Đa khoa Quốc tế") }
    var phone by remember { mutableStateOf("028 1234 5678") }
    var email by remember { mutableStateOf("contact@pkdkquoc-te.vn") }
    var address by remember { mutableStateOf("123 Đường ABC, Quận 1, TP.HCM") }
    var info by remember { mutableStateOf("Phòng khám đa khoa hiện đại với hơn 50 chuyên khoa...") }
    val hospitalId = "PK001"
    val rating = 4.8f

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hồ sơ phòng khám") },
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
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Icon(Icons.Default.Home, contentDescription = null, modifier = Modifier.fillMaxSize().padding(20.dp), tint = MaterialTheme.colorScheme.primary)
                }
                FilledIconButton(onClick = { /* Change logo */ }, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Mã số phòng khám: $hospitalId", color = Color.Gray)
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                Text(" $rating", fontWeight = FontWeight.Medium)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Tên phòng khám") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Số điện thoại") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Địa chỉ") }, modifier = Modifier.fillMaxWidth())
                    
                    Text("Giới thiệu phòng khám:", fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = info, 
                        onValueChange = { info = it }, 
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
