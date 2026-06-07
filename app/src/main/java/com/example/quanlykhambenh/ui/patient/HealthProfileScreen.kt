package com.example.quanlykhambenh.ui.patient

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.jan.supabase.gotrue.auth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthProfileScreen(
    onBack: () -> Unit,
    patientViewModel: PatientViewModel = viewModel()
) {
    var isEditing by remember { mutableStateOf(false) }
    val userId = com.example.quanlykhambenh.data.api.SupabaseClient.client.auth.currentUserOrNull()?.id ?: ""
    
    // Bệnh nhân tự quản lý các chỉ số này
    var height by remember { mutableStateOf("170") }
    var weight by remember { mutableStateOf("65") }
    var bloodType by remember { mutableStateOf("O+") }
    var allergies by remember { mutableStateOf("Dị ứng Penicillin, Aspirin") }
    var chronicDiseases by remember { mutableStateOf("Đau dạ dày, Viêm xoang") }

    // Logic to save
    fun saveProfile() {
        val data = mapOf(
            "height" to height,
            "weight" to weight,
            "bloodType" to bloodType,
            "allergies" to allergies,
            "chronicDiseases" to chronicDiseases
        )
        patientViewModel.updateProfile(userId, data) {
            isEditing = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hồ sơ sức khỏe") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    TextButton(onClick = { 
                        if (isEditing) saveProfile() else isEditing = true 
                    }) {
                        Text(if (isEditing) "Xong" else "Chỉnh sửa")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // BMI Card (Tự động tính)
            val bmi = try {
                val h = height.toFloat() / 100
                val w = weight.toFloat()
                String.format("%.1f", w / (h * h))
            } catch (e: Exception) { "0.0" }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Chỉ số BMI (Tự động)", fontSize = 14.sp)
                        Text("$bmi - Bình thường", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                    Icon(Icons.Default.Favorite, contentDescription = null, modifier = Modifier.size(40.dp), tint = Color.Red)
                }
            }

            Text("Chỉ số cơ bản (Bệnh nhân tự nhập)", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                EditableHealthCard("Chiều cao", height, "cm", isEditing, { height = it }, Modifier.weight(1f))
                EditableHealthCard("Cân nặng", weight, "kg", isEditing, { weight = it }, Modifier.weight(1f))
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                EditableHealthCard("Nhóm máu", bloodType, "", isEditing, { bloodType = it }, Modifier.weight(1f))
                EditableHealthCard("Huyết áp", "120/80", "", false, {}, Modifier.weight(1f)) // Huyết áp nên đo tại phòng khám
            }

            Text("Tiền sử bệnh lý", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            if (isEditing) {
                OutlinedTextField(value = allergies, onValueChange = { allergies = it }, label = { Text("Dị ứng thuốc") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = chronicDiseases, onValueChange = { chronicDiseases = it }, label = { Text("Bệnh nền mãn tính") }, modifier = Modifier.fillMaxWidth())
            } else {
                MedicalInfoItem(title = "Dị ứng thuốc", content = allergies, icon = Icons.Default.Warning, color = Color(0xFFE57373))
                MedicalInfoItem(title = "Bệnh nền", content = chronicDiseases, icon = Icons.Default.Info, color = Color(0xFFFFB74D))
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            
            Text("Lịch sử khám (Từ Bác sĩ - Chỉ xem)", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
            DoctorRecordItem("20/05/2024", "Viêm họng cấp", "BS. Nguyễn Văn B")
            DoctorRecordItem("10/01/2024", "Khám sức khỏe định kỳ", "BS. Trần Thị C")

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun EditableHealthCard(label: String, value: String, unit: String, isEditing: Boolean, onValueChange: (String) -> Unit, modifier: Modifier) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, fontSize = 12.sp, color = Color.Gray)
            if (isEditing) {
                TextField(
                    value = value,
                    onValueChange = onValueChange,
                    modifier = Modifier.width(80.dp),
                    textStyle = androidx.compose.ui.text.TextStyle(textAlign = androidx.compose.ui.text.style.TextAlign.Center, fontWeight = FontWeight.Bold),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent
                    )
                )
            } else {
                Text("$value $unit", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun MedicalInfoItem(title: String, content: String, icon: ImageVector, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(color.copy(alpha = 0.1f)).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = color)
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(content, fontSize = 14.sp)
        }
    }
}

@Composable
fun DoctorRecordItem(date: String, diagnosis: String, doctor: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.DateRange, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(diagnosis, fontWeight = FontWeight.Bold)
                Text("Ngày khám: $date • $doctor", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}
