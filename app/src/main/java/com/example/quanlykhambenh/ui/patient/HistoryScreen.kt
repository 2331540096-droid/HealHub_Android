package com.example.quanlykhambenh.ui.patient

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
fun HistoryScreen(
    onHomeClick: () -> Unit,
    onBookingClick: () -> Unit,
    onReBooking: (Int) -> Unit,
    onPrescriptionClick: (String) -> Unit = {}
) {
    var selectedHistory by remember { mutableStateOf<HistoryData?>(null) }
    var showRatingDialog by remember { mutableStateOf(false) }

    val historyList = listOf(
        HistoryData("1", "Phòng khám Đa khoa Quốc tế", "BS. Nguyễn Văn B", "BS001", "Nội tổng quát", "20/05/2024", "08:30", "Đã khám", "Viêm họng cấp", "Bác sĩ tận tâm", "Uống nước ấm, tránh đồ lạnh", "27/05/2024", "Ca 1", "123 Đường ABC, Quận 1"),
        HistoryData("2", "Bệnh viện Tai Mũi Họng", "BS. Trần Thị D", "BS005", "Tai Mũi Họng", "10/05/2024", "14:00", "Đã khám", "Viêm xoang", "Bình thường", "Rửa mũi hằng ngày", null, null, null)
    )

    Scaffold(
        topBar = { 
            TopAppBar(
                title = { Text("Lịch sử khám") },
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
                    icon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                    label = { Text("Đặt lịch") },
                    selected = false,
                    onClick = onBookingClick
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
                    selected = true,
                    onClick = { /* Current */ }
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(historyList) { history ->
                HistoryListItem(history, onClick = { selectedHistory = history })
            }
        }

        if (selectedHistory != null) {
            HistoryDetailScreen(
                history = selectedHistory!!,
                onDismiss = { selectedHistory = null },
                onReBook = { 
                    selectedHistory = null
                    onReBooking(88) 
                },
                onRate = { showRatingDialog = true },
                onViewPrescription = {
                    val id = selectedHistory!!.id
                    selectedHistory = null
                    onPrescriptionClick(id)
                }
            )
        }

        if (showRatingDialog) {
            FullRatingDialog(onDismiss = { showRatingDialog = false })
        }
    }
}

data class HistoryData(
    val id: String,
    val clinic: String,
    val doctor: String,
    val doctorId: String,
    val department: String,
    val date: String,
    val time: String,
    val status: String,
    val disease: String,
    val doctorReview: String,
    val note: String,
    val reExamDate: String?,
    val reExamShift: String?,
    val reExamAddress: String?
)

@Composable
fun HistoryListItem(history: HistoryData, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(history.clinic, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text("Bác sĩ: ${history.doctor}")
            Text("Thời gian: ${history.date} - ${history.time}")
            Spacer(modifier = Modifier.height(8.dp))
            Text(history.status, color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryDetailScreen(
    history: HistoryData,
    onDismiss: () -> Unit,
    onReBook: () -> Unit,
    onRate: () -> Unit,
    onViewPrescription: () -> Unit = {}
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(modifier = Modifier.fillMaxWidth().padding(24.dp).padding(bottom = 32.dp)) {
            Text("Thông tin chi tiết", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Bệnh nhân: Nguyễn Văn A (BN12345)", fontWeight = FontWeight.Medium)
            Text("Bác sĩ: ${history.doctor} (${history.doctorId}) - Khoa: ${history.department}")
            Divider(modifier = Modifier.padding(vertical = 12.dp))
            
            Text("Bệnh lý: ${history.disease}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text("Đánh giá của bác sĩ: ${history.doctorReview}")
            Text("Lưu ý bác sĩ: ${history.note}")
            
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onViewPrescription,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
            ) {
                Icon(Icons.Default.Info, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Xem đơn thuốc & Kết quả")
            }
            
            if (history.reExamDate != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Lịch tái khám dự kiến:", fontWeight = FontWeight.Bold)
                        Text("Ngày: ${history.reExamDate} - ${history.reExamShift}")
                        Text("Địa chỉ: ${history.reExamAddress}")
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onReBook, modifier = Modifier.fillMaxWidth()) {
                    Text("Đăng ký tái khám ngay")
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedButton(onClick = onRate, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.Star, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Đánh giá buổi khám này")
            }
        }
    }
}

@Composable
fun FullRatingDialog(onDismiss: () -> Unit) {
    var rating by remember { mutableStateOf(5) }
    var comment by remember { mutableStateOf("") }
    var target by remember { mutableStateOf("Phòng khám") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Gửi đánh giá") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = target == "Phòng khám", onClick = { target = "Phòng khám" })
                    Text("Phòng khám")
                    Spacer(modifier = Modifier.width(12.dp))
                    RadioButton(selected = target == "Bác sĩ", onClick = { target = "Bác sĩ" })
                    Text("Bác sĩ")
                }
                
                Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                    repeat(5) { index ->
                        IconButton(onClick = { rating = index + 1 }) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                tint = if (index < rating) Color(0xFFFFC107) else Color.LightGray,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
                
                OutlinedTextField(
                    value = comment,
                    onValueChange = { comment = it },
                    label = { Text("Viết đánh giá (không bắt buộc)") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
                
                OutlinedButton(onClick = { /* Upload photo */ }, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Text("Đăng tải ảnh (không bắt buộc)")
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) { Text("Đăng bài") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}
