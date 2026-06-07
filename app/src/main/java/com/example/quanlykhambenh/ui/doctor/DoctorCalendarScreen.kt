package com.example.quanlykhambenh.ui.doctor

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorCalendarScreen(onBack: () -> Unit) {
    var searchDate by remember { mutableStateOf("") }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lịch làm việc") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = searchDate,
                    onValueChange = { searchDate = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Ngày/tháng/năm") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    shape = MaterialTheme.shapes.medium
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Button(onClick = { /* Today */ }) { Text("Hiện tại") }
                Row {
                    OutlinedButton(onClick = { /* Back */ }) { Text("Trở về") }
                    Spacer(modifier = Modifier.width(8.dp))
                    OutlinedButton(onClick = { /* Next */ }) { Text("Tiếp") }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Calendar Grid
            CalendarGrid()
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Legend
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LegendItem(Color.White, "Không có ca", border = true)
                LegendItem(Color(0xFF4CAF50), "Có ca làm")
                LegendItem(Color.Red, "Lịch nghỉ")
                LegendItem(Color.Blue, "Ngày lễ")
            }
        }
    }
}

@Composable
fun CalendarGrid() {
    val days = listOf("T2", "T3", "T4", "T5", "T6", "T7", "CN")
    val shifts = listOf("Ca 1", "Ca 2", "Ca 3")
    
    Column(modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray)) {
        // Header
        Row(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant)) {
            Box(modifier = Modifier.width(60.dp).padding(8.dp)) { Text("Ca", fontWeight = FontWeight.Bold) }
            days.forEach { day ->
                Box(modifier = Modifier.weight(1f).padding(8.dp), contentAlignment = Alignment.Center) {
                    Text(day, fontWeight = FontWeight.Bold)
                }
            }
        }
        
        // Shifts rows
        shifts.forEachIndexed { index, shiftName ->
            Divider(color = Color.LightGray)
            Row(modifier = Modifier.fillMaxWidth().height(60.dp)) {
                Box(modifier = Modifier.width(60.dp).fillMaxHeight().padding(8.dp), contentAlignment = Alignment.CenterStart) {
                    Text(shiftName, fontSize = 12.sp)
                }
                repeat(7) { dayIndex ->
                    VerticalDivider(color = Color.LightGray)
                    val isShift = (index == 0 && dayIndex < 5) || (index == 1 && dayIndex % 2 == 0)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(if (isShift) Color(0xFF4CAF50) else Color.White)
                    )
                }
            }
        }
    }
    
    Spacer(modifier = Modifier.height(8.dp))
    Text("Ca 1: 7h30-12h | Ca 2: 13h30-18h | Ca 3: 18h-21h", fontSize = 11.sp, color = Color.Gray)
}

@Composable
fun LegendItem(color: Color, label: String, border: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .background(color)
                .then(if (border) Modifier.border(1.dp, Color.LightGray) else Modifier)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, fontSize = 14.sp)
    }
}
