package com.example.quanlykhambenh.ui.doctor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorHistoryScreen(onBack: () -> Unit) {
    val history = listOf("Nguyễn Văn A - 19/05/2024", "Trần Thị B - 18/05/2024", "Lê Văn C - 18/05/2024")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lịch sử khám") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            items(history) { item ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Text(item, modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}
