package com.example.quanlykhambenh.ui.hospital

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
fun HospitalPostsScreen(onBack: () -> Unit) {
    val reviews = listOf(
        HospitalReview("Nguyễn Văn A", 5, "Phòng khám rất sạch sẽ, hiện đại."),
        HospitalReview("Trần Thị B", 4, "Bác sĩ giỏi, nhưng chờ hơi lâu."),
        HospitalReview("Lê Văn C", 5, "Dịch vụ chuyên nghiệp.")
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

data class HospitalReview(val name: String, val stars: Int, val comment: String)
