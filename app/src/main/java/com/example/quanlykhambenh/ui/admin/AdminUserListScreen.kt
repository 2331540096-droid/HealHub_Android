package com.example.quanlykhambenh.ui.admin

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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.quanlykhambenh.data.model.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminUserListScreen(
    onBack: () -> Unit,
    adminViewModel: AdminViewModel = viewModel()
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Bệnh nhân", "Bác sĩ")

    val users by adminViewModel.users.collectAsState()
    val isLoading by adminViewModel.isLoading.collectAsState()

    LaunchedEffect(Unit) {
        adminViewModel.fetchAllUsers()
    }

    val filteredUsers = users.filter { user ->
        val userRole = if (selectedTab == 0) "patient" else "doctor"
        val matchesTab = user.role == userRole
        val matchesSearch = user.name.contains(searchQuery, ignoreCase = true) || user.id.contains(searchQuery, ignoreCase = true)
        matchesTab && matchesSearch
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quản lý người dùng") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Tìm kiếm tên, mã số...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    shape = MaterialTheme.shapes.medium
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                if (isLoading) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(filteredUsers) { user ->
                            UserListItem(
                                user = user,
                                onUpdateStatus = { isActive, reason ->
                                    adminViewModel.toggleUserStatus(user.id, isActive, reason)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UserListItem(user: User, onUpdateStatus: (Boolean, String) -> Unit) {
    var showMenu by remember { mutableStateOf(false) }
    var showReasonDialog by remember { mutableStateOf(false) }
    var showDetailDialog by remember { mutableStateOf(false) }
    var reasonText by remember { mutableStateOf("") }

    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(user.name, fontWeight = FontWeight.Bold)
                    if (!user.isActive) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            color = Color.Red.copy(alpha = 0.1f),
                            shape = MaterialTheme.shapes.extraSmall
                        ) {
                            Text(
                                "Đã khóa",
                                color = Color.Red,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text("${user.role} • ${user.id}", fontSize = 12.sp, color = Color.Gray)
            }
            
            Box {
                IconButton(onClick = { showMenu = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Options")
                }
                DropdownMenu(
                    expanded = showMenu,
                    onDismissRequest = { showMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Xem chi tiết") },
                        onClick = { 
                            showMenu = false
                            showDetailDialog = true 
                        },
                        leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) }
                    )
                    DropdownMenuItem(
                        text = { Text(if (user.isActive) "Khóa tài khoản" else "Mở khóa tài khoản") },
                        onClick = { 
                            showMenu = false
                            if (user.isActive) {
                                reasonText = ""
                                showReasonDialog = true
                            } else {
                                onUpdateStatus(true, "")
                            }
                        },
                        leadingIcon = { 
                            Icon(
                                if (user.isActive) Icons.Default.Lock else Icons.Default.Refresh, 
                                contentDescription = null,
                                tint = if (user.isActive) Color.Red else Color.Green
                            ) 
                        }
                    )
                }
            }
        }
    }

    if (showReasonDialog) {
        AlertDialog(
            onDismissRequest = { showReasonDialog = false },
            title = { Text("Lý do khóa tài khoản") },
            text = {
                OutlinedTextField(
                    value = reasonText,
                    onValueChange = { reasonText = it },
                    label = { Text("Nhập lý do...") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (reasonText.isNotBlank()) {
                            onUpdateStatus(false, reasonText)
                            showReasonDialog = false
                        }
                    }
                ) {
                    Text("Xác nhận")
                }
            },
            dismissButton = {
                TextButton(onClick = { showReasonDialog = false }) {
                    Text("Hủy")
                }
            }
        )
    }

    if (showDetailDialog) {
        AlertDialog(
            onDismissRequest = { showDetailDialog = false },
            title = { Text("Thông tin chi tiết") },
            text = {
                Column {
                    DetailRow("Họ tên", user.name)
                    DetailRow("Vai trò", user.role)
                    DetailRow("Mã số", user.id)
                    DetailRow("Trạng thái", if (user.isActive) "Đang hoạt động" else "Đang bị khóa")
                    if (!user.isActive && !user.lockReason.isNullOrEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Lý do khóa:", fontWeight = FontWeight.Bold, color = Color.Red)
                        Text(user.lockReason, color = Color.Red)
                    }
                }
            },
            confirmButton = {
                Button(onClick = { showDetailDialog = false }) {
                    Text("Đóng")
                }
            }
        )
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 4.dp)) {
        Text("$label: ", fontWeight = FontWeight.Bold)
        Text(value)
    }
}
