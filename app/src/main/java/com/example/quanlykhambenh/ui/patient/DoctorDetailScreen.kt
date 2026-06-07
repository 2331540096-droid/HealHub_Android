package com.example.quanlykhambenh.ui.patient

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorDetailScreen(doctorName: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thông tin bác sĩ") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier.size(120.dp).clip(CircleShape),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.fillMaxSize().padding(20.dp), tint = MaterialTheme.colorScheme.primary)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(doctorName, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Mã số bác sĩ: BS001", color = Color.Gray)
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107))
                Text(" 4.9", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                TextButton(onClick = { /* Show ratings */ }) {
                    Text("( Xem 120 đánh giá )")
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Khoa đảm nhiệm:", fontWeight = FontWeight.Bold)
                    Text("Nội tổng quát, Tim mạch, Huyết áp")
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text("Thông tin cá nhân:", fontWeight = FontWeight.Bold)
                    Text("Bác sĩ có hơn 15 năm kinh nghiệm làm việc tại các bệnh viện lớn. Tốt nghiệp thủ khoa Đại học Y Dược. Chuyên điều trị các bệnh lý mãn tính và tư vấn sức khỏe cộng đồng.")
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Quay lại", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
