package com.example.quanlykhambenh.ui.patient

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClinicInfoDetailScreen(clinicName: String, onBack: () -> Unit, onStartBooking: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thông tin phòng khám") },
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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(modifier = Modifier.size(120.dp).background(Color.LightGray)) {
                Text("Logo", modifier = Modifier.align(Alignment.Center))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(clinicName, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107))
                Text(" 4.8", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                TextButton(onClick = { /* Show ratings */ }) {
                    Text("( Xem 150 đánh giá )")
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Các chuyên khoa:", fontWeight = FontWeight.Bold)
                    Text("• Nội tổng quát\n• Tai Mũi Họng\n• Nhi khoa\n• Răng Hàm Mặt")
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text("Giới thiệu:", fontWeight = FontWeight.Bold)
                    Text("Phòng khám $clinicName là một trong những cơ sở y tế uy tín, với đội ngũ bác sĩ giàu kinh nghiệm và trang thiết bị hiện đại. Chúng tôi cam kết mang lại dịch vụ tốt nhất cho bệnh nhân.")
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onStartBooking,
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Đặt lịch khám tại đây", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
