package com.example.quanlykhambenh.ui.doctor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorExaminationDetailScreen(
    patientId: String, 
    onBack: () -> Unit, 
    onFinish: () -> Unit,
    doctorViewModel: DoctorViewModel = viewModel()
) {
    var diagnosis by remember { mutableStateOf("") }
    var prescription by remember { mutableStateOf("") }
    var newNotes by remember { mutableStateOf("") }
    var reExamDate by remember { mutableStateOf("") }
    var selectedShift by remember { mutableStateOf("") }
    
    // Logic lưu kết quả
    fun handleFinish() {
        if (diagnosis.isNotBlank()) {
            doctorViewModel.updateResult(patientId, diagnosis, prescription) {
                onFinish()
            }
        }
    }
    
    val patientName = "Phạm Văn D"
    val stt = "01"
    val date = "20/05/2024"
    val shift = "Ca 1"
    val oldNotes = "Bệnh nhân có tiền sử đau dạ dày nhẹ."

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Đang khám bệnh") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(modifier = Modifier.size(60.dp).clip(CircleShape), color = MaterialTheme.colorScheme.primaryContainer) {
                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.fillMaxSize().padding(12.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("$patientName (STT: $stt)", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("MSBN: $patientId | $date | $shift", fontSize = 14.sp, color = Color.Gray)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Chẩn đoán bệnh:", fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = diagnosis,
                onValueChange = { diagnosis = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Ví dụ: Viêm họng cấp, Đau dạ dày...") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Kê đơn thuốc:", fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = prescription,
                onValueChange = { prescription = it },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                placeholder = { Text("1. Paracetamol 500mg - 2 lần/ngày\n2. Amoxicillin... ") }
            )

            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Lời dặn bác sĩ:", fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = newNotes,
                onValueChange = { newNotes = it },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                placeholder = { Text("Uống nhiều nước ấm, nghỉ ngơi...") }
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Hẹn tái khám (Tùy chọn):", fontWeight = FontWeight.Bold)
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = reExamDate,
                    onValueChange = { reExamDate = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Chọn ngày") },
                    trailingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) }
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text("Chọn ca tái khám:", fontSize = 14.sp)
            Row {
                listOf("Ca 1", "Ca 2", "Ca 3").forEach { s ->
                    FilterChip(
                        selected = selectedShift == s,
                        onClick = { selectedShift = s },
                        label = { Text(s) },
                        modifier = Modifier.padding(end = 8.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = { handleFinish() },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Kết thúc & Lưu kết quả", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

