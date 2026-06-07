package com.example.quanlykhambenh.ui.doctor

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorHomeScreen(
    onLogout: () -> Unit,
    onProfileClick: () -> Unit,
    onCalendarClick: () -> Unit,
    onExaminationClick: () -> Unit,
    onHistoryClick: () -> Unit,
    onPostsClick: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            modifier = Modifier.size(40.dp).clip(CircleShape).clickable { onProfileClick() },
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("BS. Nguyễn Văn B", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text("MSBS: BS001", fontSize = 12.sp)
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { showMenu = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = null)
                    }
                    DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                        DropdownMenuItem(
                            text = { Text("Thông tin cá nhân") },
                            onClick = { showMenu = false; onProfileClick() },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) }
                        )
                        DropdownMenuItem(
                            text = { Text("Đăng xuất") },
                            onClick = { showMenu = false; onLogout() },
                            leadingIcon = { Icon(Icons.Default.ExitToApp, contentDescription = null) }
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                    label = { Text("Lịch") },
                    selected = false,
                    onClick = onCalendarClick
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home") },
                    selected = true,
                    onClick = { /* Current */ }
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
        val menuItems = listOf(
            DoctorMenuItem("Lịch làm việc", Icons.Default.DateRange, onCalendarClick),
            DoctorMenuItem("Khám bệnh", Icons.Default.PlayArrow, onExaminationClick),
            DoctorMenuItem("Lịch sử khám", Icons.Default.List, onHistoryClick),
            DoctorMenuItem("Bài đăng", Icons.Default.MailOutline, onPostsClick)
        )

        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            Text("Chức năng quản lý", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(24.dp))
            
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(menuItems) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth().height(120.dp).clickable { item.onClick() },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(item.icon, contentDescription = null, modifier = Modifier.size(40.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(item.title, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
        }
    }
}

data class DoctorMenuItem(val title: String, val icon: ImageVector, val onClick: () -> Unit)
