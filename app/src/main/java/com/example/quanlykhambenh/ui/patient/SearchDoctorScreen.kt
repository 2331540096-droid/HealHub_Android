package com.example.quanlykhambenh.ui.patient

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchDoctorScreen(onBack: () -> Unit, onDoctorClick: (String) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Tất cả") }
    
    val categories = listOf("Tất cả", "Khoa Nội", "Khoa Nhi", "Khoa Sản", "Khoa Ngoại", "Răng Hàm Mặt")
    val allDoctors = listOf(
        DoctorBrief("BS. Nguyễn Văn B", "Khoa Nội", "4.8"),
        DoctorBrief("BS. Trần Thị D", "Tai Mũi Họng", "4.5"),
        DoctorBrief("BS. Lê Văn C", "Khoa Nhi", "4.9"),
        DoctorBrief("BS. Phạm Thị E", "Khoa Sản", "4.7")
    )

    val filteredDoctors = allDoctors.filter {
        (selectedCategory == "Tất cả" || it.category == selectedCategory) &&
        (it.name.contains(searchQuery, ignoreCase = true))
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tìm kiếm bác sĩ") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                placeholder = { Text("Tên bác sĩ hoặc chuyên khoa...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = MaterialTheme.shapes.medium
            )

            // Category Filter
            LazyRow(
                modifier = Modifier.padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Results
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredDoctors) { doc ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onDoctorClick(doc.name) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text(doc.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text(doc.category, fontSize = 14.sp, color = Color.Gray)
                            }
                            Text("⭐ ${doc.rating}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}

data class DoctorBrief(val name: String, val category: String, val rating: String)
