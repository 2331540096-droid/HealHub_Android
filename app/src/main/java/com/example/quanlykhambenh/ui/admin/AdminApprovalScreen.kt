package com.example.quanlykhambenh.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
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
fun AdminApprovalScreen(onBack: () -> Unit) {
    val hospitals = remember { mutableStateListOf(
        HospitalItem("Bệnh viện Đa khoa Quốc tế", "123 Quận 1, TP.HCM", "PK001"),
        HospitalItem("Phòng khám Tai Mũi Họng Sài Gòn", "456 Quận 3, TP.HCM", "PK002")
    ) }
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quản lý cơ sở y tế") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Thêm mới")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(hospitals) { hospital ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(hospital.name, fontWeight = FontWeight.Bold)
                            Text(hospital.address, fontSize = 12.sp, color = Color.Gray)
                            Text("Mã: ${hospital.id}", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                        }
                        IconButton(onClick = { hospitals.remove(hospital) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Gỡ bỏ", tint = Color.Red)
                        }
                    }
                }
            }
        }

        if (showAddDialog) {
            AddHospitalDialog(
                onDismiss = { showAddDialog = false },
                onConfirm = { name, addr, id ->
                    hospitals.add(HospitalItem(name, addr, id))
                    showAddDialog = false
                }
            )
        }
    }
}

@Composable
fun AddHospitalDialog(onDismiss: () -> Unit, onConfirm: (String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var addr by remember { mutableStateOf("") }
    var id by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Thêm cơ sở y tế mới") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Nhập thông tin theo hồ sơ bản cứng:", fontSize = 12.sp, color = Color.Gray)
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Tên Bệnh viện/Phòng khám") })
                OutlinedTextField(value = addr, onValueChange = { addr = it }, label = { Text("Địa chỉ trụ sở") })
                OutlinedTextField(value = id, onValueChange = { id = it }, label = { Text("Mã định danh (ID)") })
            }
        },
        confirmButton = {
            Button(onClick = { if(name.isNotBlank()) onConfirm(name, addr, id) }) {
                Text("Lưu hồ sơ")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}

data class HospitalItem(val name: String, val address: String, val id: String)
