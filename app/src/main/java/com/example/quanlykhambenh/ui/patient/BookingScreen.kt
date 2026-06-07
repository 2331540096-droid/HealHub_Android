package com.example.quanlykhambenh.ui.patient

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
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
fun BookingScreen(
    onClinicClick: (String) -> Unit,
    onHomeClick: () -> Unit,
    onHistoryClick: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Đặt lịch khám") },
                navigationIcon = {
                    IconButton(onClick = onHomeClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.List, contentDescription = null) },
                    label = { Text("Đặt lịch") },
                    selected = true,
                    onClick = { /* Current */ }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Trang chủ") },
                    selected = false,
                    onClick = onHomeClick
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.List, contentDescription = null) },
                    label = { Text("Lịch sử") },
                    selected = false,
                    onClick = onHistoryClick
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Tìm kiếm phòng khám, bác sĩ, bệnh...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = MaterialTheme.shapes.medium
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Phòng khám nổi bật", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            val clinics = listOf(
                Clinic("Phòng khám Đa khoa Quốc tế", "123 Đường ABC, Quận 1, TP.HCM", 4.8f),
                Clinic("Bệnh viện Tai Mũi Họng", "456 Đường XYZ, Quận 3, TP.HCM", 4.5f),
                Clinic("Phòng khám Nhi đồng X", "789 Đường LMN, Quận 10, TP.HCM", 4.7f)
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(clinics) { clinic ->
                    ClinicCard(clinic, onClick = { onClinicClick(clinic.name) })
                }
            }
        }
    }
}

data class Clinic(val name: String, val address: String, val rating: Float)

@Composable
fun ClinicCard(clinic: Clinic, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(clinic.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(clinic.address, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(clinic.rating.toString(), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
