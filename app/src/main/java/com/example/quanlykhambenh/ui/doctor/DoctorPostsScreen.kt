package com.example.quanlykhambenh.ui.doctor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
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
fun DoctorPostsScreen(onBack: () -> Unit) {
    val reviews = listOf(
        Review("Nguyễn Văn A", 5, "Bác sĩ rất nhiệt tình, tư vấn kỹ."),
        Review("Trần Thị B", 4, "Khám nhanh, dặn dò chu đáo."),
        Review("Lê Văn C", 5, "Dịch vụ tốt.")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Đánh giá của bệnh nhân") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            items(reviews) { review ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(review.name, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.weight(1f))
                            repeat(review.stars) {
                                Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(review.comment, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

data class Review(val name: String, val stars: Int, val comment: String)
