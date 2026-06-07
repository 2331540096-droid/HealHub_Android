package com.example.quanlykhambenh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quanlykhambenh.ui.auth.*
import com.example.quanlykhambenh.ui.patient.*
import com.example.quanlykhambenh.ui.doctor.*
import com.example.quanlykhambenh.ui.hospital.*
import com.example.quanlykhambenh.ui.admin.*
import com.example.quanlykhambenh.ui.theme.QuanLyKhamBenhTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuanLyKhamBenhTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "intro") {
        // --- AUTH ---
        composable("intro") {
            IntroScreen(
                onLoginClick = { navController.navigate("login") },
                onSignUpClick = { navController.navigate("signup") }
            )
        }
        composable("login") {
            LoginScreen(
                onLoginSuccess = { role ->
                    val dest = when (role) {
                        "admin" -> "admin_home"
                        "doctor" -> "doctor_home"
                        "hospital" -> "hospital_home"
                        else -> "patient_home"
                    }
                    navController.navigate(dest) {
                        popUpTo("intro") { inclusive = true }
                    }
                },
                onSignUpClick = { navController.navigate("signup") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("signup") {
            SignUpScreen(
                onLoginClick = { 
                    navController.navigate("login") {
                        popUpTo("signup") { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        // --- PATIENT ---
        composable("patient_home") {
            PatientHomeScreen(
                onLogout = { navController.navigate("intro") { popUpTo(0) } },
                onProfileClick = { navController.navigate("patient_profile") },
                onBookingClick = { navController.navigate("patient_booking") },
                onHistoryClick = { navController.navigate("patient_history") },
                onClinicClick = { clinicName -> navController.navigate("clinic_info/$clinicName") },
                onDoctorClick = { doctorName -> navController.navigate("doctor_detail/$doctorName") },
                onHealthProfileClick = { navController.navigate("health_profile") }
            )
        }
        composable("health_profile") {
            HealthProfileScreen(onBack = { navController.popBackStack() })
        }
        composable("patient_search") {
            SearchDoctorScreen(
                onBack = { navController.popBackStack() },
                onDoctorClick = { doctorName -> navController.navigate("doctor_detail/$doctorName") }
            )
        }
        composable("patient_prescription/{appointmentId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("appointmentId") ?: ""
            PrescriptionDetailScreen(appointmentId = id, onBack = { navController.popBackStack() })
        }
        composable("patient_profile") {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onLogout = { navController.navigate("intro") { popUpTo(0) } }
            )
        }
        composable("patient_booking") {
            BookingScreen(
                onClinicClick = { clinicName -> navController.navigate("clinic_info/$clinicName") },
                onHomeClick = { navController.navigate("patient_home") },
                onHistoryClick = { navController.navigate("patient_history") }
            )
        }
        composable("clinic_info/{clinicName}") { backStackEntry ->
            val clinicName = backStackEntry.arguments?.getString("clinicName") ?: ""
            ClinicInfoDetailScreen(
                clinicName = clinicName,
                onBack = { navController.popBackStack() },
                onStartBooking = { navController.navigate("clinic_detail/$clinicName") }
            )
        }
        composable("clinic_detail/{clinicName}") { backStackEntry ->
            val clinicName = backStackEntry.arguments?.getString("clinicName") ?: ""
            ClinicDetailScreen(
                clinicName = clinicName,
                onBack = { navController.popBackStack() },
                onDiseaseClick = { diseaseName ->
                    navController.navigate("booking_detail/$diseaseName")
                }
            )
        }
        composable("booking_detail/{diseaseName}") { backStackEntry ->
            val diseaseName = backStackEntry.arguments?.getString("diseaseName") ?: ""
            var bookingSuccessOrder by remember { mutableStateOf<Int?>(null) }
            
            if (bookingSuccessOrder == null) {
                AppointmentBookingDetailScreen(
                    diseaseName = diseaseName,
                    onBack = { navController.popBackStack() },
                    onDoctorInfoClick = { doctorName ->
                        navController.navigate("doctor_detail/$doctorName")
                    },
                    onBookingSuccess = { order -> bookingSuccessOrder = order }
                )
            } else {
                BookingSuccessScreen(
                    orderNumber = bookingSuccessOrder!!,
                    doctorName = "BS. Nguyễn Văn B",
                    disease = diseaseName,
                    clinicAddress = "123 Đường ABC, Quận 1",
                    shiftTime = "Ca 1: 7h30 - 12h00",
                    onBack = { 
                        bookingSuccessOrder = null
                        navController.navigate("patient_home") {
                            popUpTo("patient_home") { inclusive = true }
                        }
                    }
                )
            }
        }
        composable("doctor_detail/{doctorName}") { backStackEntry ->
            val doctorName = backStackEntry.arguments?.getString("doctorName") ?: ""
            DoctorDetailScreen(
                doctorName = doctorName,
                onBack = { navController.popBackStack() }
            )
        }
        composable("patient_history") {
            var reBookOrder by remember { mutableStateOf<Int?>(null) }
            
            if (reBookOrder == null) {
                HistoryScreen(
                    onHomeClick = { navController.navigate("patient_home") },
                    onBookingClick = { navController.navigate("patient_booking") },
                    onReBooking = { order -> reBookOrder = order },
                    onPrescriptionClick = { id -> navController.navigate("patient_prescription/$id") }
                )
            } else {
                BookingSuccessScreen(
                    orderNumber = reBookOrder!!,
                    doctorName = "BS. Nguyễn Văn B",
                    disease = "Tái khám định kỳ",
                    clinicAddress = "123 Đường ABC, Quận 1",
                    shiftTime = "Ca 1: 7h30 - 12h00",
                    onBack = { 
                        reBookOrder = null
                        navController.navigate("patient_home") {
                            popUpTo("patient_home") { inclusive = true }
                        }
                    }
                )
            }
        }

        // --- DOCTOR ---
        composable("doctor_home") {
            DoctorHomeScreen(
                onLogout = { navController.navigate("intro") { popUpTo(0) } },
                onProfileClick = { navController.navigate("doctor_profile") },
                onCalendarClick = { navController.navigate("doctor_calendar") },
                onExaminationClick = { navController.navigate("doctor_examination") },
                onHistoryClick = { navController.navigate("doctor_history") },
                onPostsClick = { navController.navigate("doctor_posts") }
            )
        }
        composable("doctor_profile") {
            DoctorProfileScreen(
                onBack = { navController.popBackStack() },
                onLogout = { navController.navigate("intro") { popUpTo(0) } }
            )
        }
        composable("doctor_calendar") {
            DoctorCalendarScreen(onBack = { navController.popBackStack() })
        }
        composable("doctor_examination") {
            DoctorExaminationScreen(
                onBack = { navController.popBackStack() },
                onPatientClick = { patientId -> navController.navigate("doctor_examination_detail/$patientId") }
            )
        }
        composable("doctor_examination_detail/{patientId}") { backStackEntry ->
            val patientId = backStackEntry.arguments?.getString("patientId") ?: ""
            DoctorExaminationDetailScreen(
                patientId = patientId,
                onBack = { navController.popBackStack() },
                onFinish = { navController.popBackStack() }
            )
        }
        composable("doctor_history") {
            DoctorHistoryScreen(onBack = { navController.popBackStack() })
        }
        composable("doctor_posts") {
            DoctorPostsScreen(onBack = { navController.popBackStack() })
        }

        // --- HOSPITAL ---
        composable("hospital_home") {
            HospitalHomeScreen(
                onLogout = { navController.navigate("intro") { popUpTo(0) } },
                onProfileClick = { navController.navigate("hospital_profile") },
                onCalendarClick = { navController.navigate("hospital_calendar") },
                onDoctorManagementClick = { navController.navigate("hospital_doctor_management") },
                onPostsClick = { navController.navigate("hospital_posts") },
                onStatsClick = { navController.navigate("hospital_stats") }
            )
        }
        composable("hospital_stats") {
            HospitalStatisticsScreen(onBack = { navController.popBackStack() })
        }
        composable("hospital_profile") {
            HospitalProfileScreen(
                onBack = { navController.popBackStack() },
                onLogout = { navController.navigate("intro") { popUpTo(0) } }
            )
        }
        composable("hospital_calendar") {
            HospitalCalendarScreen(onBack = { navController.popBackStack() })
        }
        composable("hospital_doctor_management") {
            HospitalDoctorManagementScreen(
                onBack = { navController.popBackStack() },
                onAddDoctorClick = { navController.navigate("hospital_add_doctor") },
                onEditDoctorClick = { doctorId -> navController.navigate("hospital_edit_doctor/$doctorId") }
            )
        }
        composable("hospital_add_doctor") {
            AddDoctorScreen(onBack = { navController.popBackStack() })
        }
        composable("hospital_edit_doctor/{doctorId}") { backStackEntry ->
            val doctorId = backStackEntry.arguments?.getString("doctorId") ?: ""
            EditDoctorScreen(doctorId = doctorId, onBack = { navController.popBackStack() })
        }
        composable("hospital_posts") {
            HospitalPostsScreen(onBack = { navController.popBackStack() })
        }

        // --- ADMIN ---
        composable("admin_home") {
            AdminHomeScreen(
                onLogout = { navController.navigate("intro") { popUpTo(0) } },
                onCategoryManagementClick = { navController.navigate("admin_categories") },
                onHospitalApprovalClick = { navController.navigate("admin_approvals") },
                onGlobalStatsClick = { navController.navigate("admin_global_stats") },
                onUserManagementClick = { navController.navigate("admin_users") }
            )
        }
        composable("admin_users") {
            AdminUserListScreen(onBack = { navController.popBackStack() })
        }
        composable("admin_categories") {
            AdminCategoryScreen(onBack = { navController.popBackStack() })
        }
        composable("admin_approvals") {
            AdminApprovalScreen(onBack = { navController.popBackStack() })
        }
        composable("admin_global_stats") {
            HospitalStatisticsScreen(onBack = { navController.popBackStack() })
        }
    }
}
