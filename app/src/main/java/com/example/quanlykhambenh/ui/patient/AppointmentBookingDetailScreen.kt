package com.example.quanlykhambenh.ui.patient

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.quanlykhambenh.data.model.Appointment
import io.github.jan.supabase.gotrue.auth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppointmentBookingDetailScreen(
    diseaseName: String, 
    onBack: () -> Unit, 
    onDoctorInfoClick: (String) -> Unit,
    onBookingSuccess: (Int) -> Unit,
    patientViewModel: PatientViewModel = viewModel()
) {
    var selectedDate by rememberSaveable { mutableStateOf("") }
    var selectedShift by rememberSaveable { mutableStateOf("") }
    var selectedDoctorName by rememberSaveable { mutableStateOf("") }
    var selectedDoctorId by rememberSaveable { mutableStateOf("") }
    
    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val doctors by patientViewModel.doctors.collectAsState()
    val isLoading by patientViewModel.isLoading.collectAsState()

    // Giả sử ta đang ở 1 bệnh viện cụ thể, mã PK001 (thực tế lấy từ screen trước)
    LaunchedEffect(Unit) {
        patientViewModel.fetchDoctors("PK001")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Đặt lịch: $diseaseName") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("1. Chọn ngày khám (Bắt buộc)", fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = selectedDate,
                onValueChange = { selectedDate = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("VD: 20/05/2024") },
                trailingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { keyboardController?.hide() })
            )
            
            if (selectedDate.isNotEmpty()) {
                Spacer(modifier = Modifier.height(24.dp))
                Text("2. Chọn ca làm việc", fontWeight = FontWeight.Bold)
                val shifts = listOf("Ca 1: 7h30-12h", "Ca 2: 13h30-18h", "Ca 3: 18h-21h")
                shifts.forEach { shift ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth().clickable { selectedShift = shift }
                    ) {
                        RadioButton(selected = selectedShift == shift, onClick = { selectedShift = shift })
                        Text(shift)
                    }
                }
                
                if (selectedShift.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text("3. Chọn bác sĩ chuyên khoa (Bấm tên để xem thông tin)", fontWeight = FontWeight.Bold)
                    
                    if (isLoading) {
                        CircularProgressIndicator(modifier = Modifier.padding(16.dp))
                    } else {
                        doctors.forEach { doctor ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                RadioButton(
                                    selected = selectedDoctorId == doctor.id, 
                                    onClick = { 
                                        selectedDoctorId = doctor.id
                                        selectedDoctorName = doctor.name
                                    }
                                )
                                Text(
                                    doctor.name, 
                                    modifier = Modifier.clickable { onDoctorInfoClick(doctor.name) }.padding(8.dp),
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
            
            if (selectedDoctorId.isNotEmpty()) {
                Spacer(modifier = Modifier.height(32.dp))
                // ... (Price card)
                
                Button(
                    onClick = {
                        val currentUserId = com.example.quanlykhambenh.data.api.SupabaseClient.client.auth.currentUserOrNull()?.id ?: ""
                        val appointment = Appointment(
                            id = "", // Firestore tự tạo
                            patientId = currentUserId,
                            doctorId = selectedDoctorId,
                            doctorName = selectedDoctorName,
                            date = selectedDate,
                            shift = selectedShift,
                            status = "Pending"
                        )
                        patientViewModel.bookAppointment(appointment) {
                            onBookingSuccess( (10..99).random() )
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp)
                ) {
                    Text("Đặt lịch ngay", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun BookingSuccessScreen(orderNumber: Int, doctorName: String, disease: String, clinicAddress: String, shiftTime: String, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            modifier = Modifier.padding(bottom = 32.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            shape = MaterialTheme.shapes.medium
        ) {
            Text(shiftTime, modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold)
        }

        Text(orderNumber.toString(), fontSize = 100.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(doctorName, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(disease, fontSize = 18.sp)
        Text(clinicAddress, color = Color.Gray, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth().height(56.dp)) {
            Text("Xác nhận & Quay lại")
        }
    }
}
