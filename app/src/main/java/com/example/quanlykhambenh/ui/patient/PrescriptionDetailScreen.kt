package com.example.quanlykhambenh.ui.patient

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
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
fun PrescriptionDetailScreen(appointmentId: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Chi tiết đơn thuốc") },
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
            Text("Kết quả khám ngày 20/05/2024", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            
            // Diagnosis Box
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Chẩn đoán:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Text("Viêm họng cấp / Sốt siêu vi nhẹ", fontSize = 16.sp)
                }
            }

            // Prescription Box
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Đơn thuốc:", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("1. Paracetamol 500mg\n   - 20 viên. Sáng 1, Chiều 1 sau ăn.")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("2. Augmentin 1g\n   - 14 viên. Sáng 1, Chiều 1.")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("3. Decolgen\n   - 10 viên. Uống khi có sốt.")
                }
            }

            // Doctor's Note
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Info, contentDescription = null, tint = Color.Gray)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Lời dặn của bác sĩ:", fontWeight = FontWeight.Bold)
            }
            Text(
                "Nghỉ ngơi tại chỗ, uống nhiều nước ấm, súc miệng bằng nước muối sinh lý 3 lần/ngày. Tránh tiếp xúc với nước lạnh.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))
            
            Button(onClick = { /* In đơn thuốc/Tải PDF */ }, modifier = Modifier.fillMaxWidth()) {
                Text("Tải file đơn thuốc (PDF)")
            }
        }
    }
}
