package com.example.quanlykhambenh.ui.hospital

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
fun HospitalDoctorManagementScreen(
    onBack: () -> Unit,
    onAddDoctorClick: () -> Unit,
    onEditDoctorClick: (String) -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf<String?>(null) }
    val doctors = listOf(
        DoctorData("BS001", "BS. Nguyễn Văn B", 4.9f),
        DoctorData("BS002", "BS. Trần Thị C", 4.7f),
        DoctorData("BS003", "BS. Lê Văn D", 4.8f)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quản lý bác sĩ") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddDoctorClick,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Thêm bác sĩ") }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items(doctors) { doctor ->
                DoctorManageCard(
                    doctor = doctor,
                    onEdit = { onEditDoctorClick(doctor.id) },
                    onDelete = { showDeleteDialog = doctor.name }
                )
            }
        }

        if (showDeleteDialog != null) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = null },
                title = { Text("Xác nhận xóa") },
                text = { Text("Bạn có chắc chắn muốn xóa bác sĩ $showDeleteDialog khỏi hệ thống?") },
                confirmButton = {
                    TextButton(onClick = { showDeleteDialog = null }) { Text("Xác nhận", color = Color.Red) }
                },
                dismissButton = {
                    TextButton(onClick = { showDeleteDialog = null }) { Text("Hủy") }
                }
            )
        }
    }
}

data class DoctorData(val id: String, val name: String, val rating: Float)

@Composable
fun DoctorManageCard(doctor: DoctorData, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(MaterialTheme.colorScheme.primaryContainer)) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(60.dp).align(Alignment.Center), tint = MaterialTheme.colorScheme.primary)
            }
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(doctor.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("Mã số: ${doctor.id}", fontSize = 12.sp, color = Color.Gray)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                        Text(" ${doctor.rating}", fontSize = 14.sp)
                    }
                }
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red) }
            }
        }
    }
}
