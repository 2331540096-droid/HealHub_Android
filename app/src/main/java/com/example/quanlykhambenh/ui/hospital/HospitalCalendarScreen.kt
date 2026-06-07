package com.example.quanlykhambenh.ui.hospital

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HospitalCalendarScreen(onBack: () -> Unit) {
    var selectedDoctor by remember { mutableStateOf("BS. Nguyễn Văn B") }
    var showDoctorMenu by remember { mutableStateOf(false) }
    val doctors = listOf("BS. Nguyễn Văn B", "BS. Trần Thị C", "BS. Lê Văn D")
    
    // State for schedule grid (7 days x 3 shifts)
    val schedule = remember { mutableStateListOf<Pair<Int, Int>>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Đăng ký khung giờ trực") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
            Text("Thiết lập lịch trực cho Bác sĩ:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            
            Box {
                OutlinedButton(
                    onClick = { showDoctorMenu = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(selectedDoctor)
                }
                DropdownMenu(expanded = showDoctorMenu, onDismissRequest = { showDoctorMenu = false }) {
                    doctors.forEach { doc ->
                        DropdownMenuItem(text = { Text(doc) }, onClick = { selectedDoctor = doc; showDoctorMenu = false })
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Chọn ca trực trong tuần:", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            
            CalendarEditGrid(schedule)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = MaterialTheme.shapes.medium
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Lưu ý:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text("- Ca 1: 07:30 - 11:30", fontSize = 12.sp)
                    Text("- Ca 2: 13:30 - 17:00", fontSize = 12.sp)
                    Text("- Ca 3: 18:00 - 21:00", fontSize = 12.sp)
                    Text("- Sau khi lưu, hệ thống sẽ tự động tạo các ô khám (slots) 20 phút cho bệnh nhân đặt.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSecondaryContainer)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = { /* Save schedule */ onBack() },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = MaterialTheme.shapes.large
            ) {
                Text("Xác nhận & Lưu lịch trực")
            }
        }
    }
}

@Composable
fun CalendarEditGrid(schedule: MutableList<Pair<Int, Int>>) {
    val days = listOf("T2", "T3", "T4", "T5", "T6", "T7", "CN")
    val shifts = listOf("Ca 1", "Ca 2", "Ca 3")
    
    Column(modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray, MaterialTheme.shapes.small)) {
        // Header
        Row(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant)) {
            Box(modifier = Modifier.width(60.dp).padding(8.dp)) { Text("Ca", fontWeight = FontWeight.Bold, fontSize = 14.sp) }
            days.forEach { day ->
                Box(modifier = Modifier.weight(1f).padding(8.dp), contentAlignment = Alignment.Center) {
                    Text(day, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
        
        shifts.forEachIndexed { shiftIdx, shiftName ->
            HorizontalDivider(color = Color.LightGray)
            Row(modifier = Modifier.fillMaxWidth().height(55.dp)) {
                Box(modifier = Modifier.width(60.dp).fillMaxHeight().padding(8.dp), contentAlignment = Alignment.CenterStart) {
                    Text(shiftName, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }
                repeat(7) { dayIdx ->
                    VerticalDivider(color = Color.LightGray)
                    val isSelected = schedule.contains(dayIdx to shiftIdx)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(if (isSelected) Color(0xFF4CAF50) else Color.White)
                            .clickable {
                                if (isSelected) schedule.remove(dayIdx to shiftIdx)
                                else schedule.add(dayIdx to shiftIdx)
                            }
                    )
                }
            }
        }
    }
    Spacer(modifier = Modifier.height(12.dp))
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(16.dp).background(Color(0xFF4CAF50), MaterialTheme.shapes.extraSmall))
        Text(" : Có lịch trực", fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Box(modifier = Modifier.size(16.dp).border(1.dp, Color.LightGray, MaterialTheme.shapes.extraSmall))
        Text(" : Trống", fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp))
    }
}
