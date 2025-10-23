package com.tugas.tokotugas.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tugas.tokotugas.components.TokoTugasButton
import com.tugas.tokotugas.components.TokoTugasTextField
import com.tugas.tokotugas.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    onSignUpSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onBack: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var agreeToTerms by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    var fullNameError by remember { mutableStateOf<String?>(null) }
    var usernameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var confirmPasswordError by remember { mutableStateOf<String?>(null) }
    var locationError by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Akun Baru") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Primary,
                    titleContentColor = androidx.compose.ui.graphics.Color.White,
                    navigationIconContentColor = androidx.compose.ui.graphics.Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .verticalScroll(rememberScrollState())
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Buat Akun Anda",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "Lengkapi data berikut untuk mendaftar",
                fontSize = 14.sp,
                color = TextSecondary,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Full Name
            TokoTugasTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                    fullNameError = null
                },
                label = "Nama Lengkap",
                placeholder = "Masukkan nama lengkap sesuai KTP",
                leadingIcon = Icons.Default.Person,
                errorMessage = fullNameError
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Username
            TokoTugasTextField(
                value = username,
                onValueChange = {
                    username = it.lowercase().filter { char -> char.isLetterOrDigit() || char == '_' }
                    usernameError = null
                },
                label = "Username",
                placeholder = "Minimal 5 karakter",
                leadingIcon = Icons.Default.AccountCircle,
                errorMessage = usernameError
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Email
            TokoTugasTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = null
                },
                label = "Email",
                placeholder = "Masukkan alamat email aktif",
                leadingIcon = Icons.Default.Email,
                keyboardType = KeyboardType.Email,
                errorMessage = emailError
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Phone
            TokoTugasTextField(
                value = phone,
                onValueChange = {
                    phone = it.filter { char -> char.isDigit() }
                    phoneError = null
                },
                label = "Nomor Telepon",
                placeholder = "08xxxxxxxxxx",
                leadingIcon = Icons.Default.Phone,
                keyboardType = KeyboardType.Phone,
                errorMessage = phoneError
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Location
            TokoTugasTextField(
                value = location,
                onValueChange = {
                    location = it
                    locationError = null
                },
                label = "Kota/Lokasi",
                placeholder = "Pilih kota domisili",
                leadingIcon = Icons.Default.LocationOn,
                errorMessage = locationError
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Password
            TokoTugasTextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = null
                },
                label = "Password",
                placeholder = "Minimal 8 karakter",
                leadingIcon = Icons.Default.Lock,
                isPassword = true,
                errorMessage = passwordError
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Confirm Password
            TokoTugasTextField(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    confirmPasswordError = null
                },
                label = "Konfirmasi Password",
                placeholder = "Masukkan kembali password",
                leadingIcon = Icons.Default.Lock,
                isPassword = true,
                errorMessage = confirmPasswordError
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Terms and Conditions
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = agreeToTerms,
                    onCheckedChange = { agreeToTerms = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Primary,
                        uncheckedColor = TextSecondary
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column {
                    Row {
                        Text(
                            text = "Saya setuju dengan ",
                            fontSize = 13.sp,
                            color = TextSecondary
                        )
                        Text(
                            text = "Syarat dan Ketentuan",
                            fontSize = 13.sp,
                            color = Primary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.clickable { /* TODO */ }
                        )
                    }
                    Row {
                        Text(
                            text = "serta ",
                            fontSize = 13.sp,
                            color = TextSecondary
                        )
                        Text(
                            text = "Kebijakan Privasi",
                            fontSize = 13.sp,
                            color = Primary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.clickable { /* TODO */ }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sign Up Button
            TokoTugasButton(
                text = "DAFTAR",
                onClick = {
                    var hasError = false

                    if (fullName.isBlank()) {
                        fullNameError = "Nama lengkap tidak boleh kosong"
                        hasError = true
                    }

                    if (username.isBlank()) {
                        usernameError = "Username tidak boleh kosong"
                        hasError = true
                    } else if (username.length < 5) {
                        usernameError = "Username minimal 5 karakter"
                        hasError = true
                    }

                    if (email.isBlank()) {
                        emailError = "Email tidak boleh kosong"
                        hasError = true
                    } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                        emailError = "Format email tidak valid"
                        hasError = true
                    }

                    if (phone.isBlank()) {
                        phoneError = "Nomor telepon tidak boleh kosong"
                        hasError = true
                    } else if (phone.length < 10) {
                        phoneError = "Nomor telepon minimal 10 digit"
                        hasError = true
                    }

                    if (location.isBlank()) {
                        locationError = "Kota/lokasi tidak boleh kosong"
                        hasError = true
                    }

                    if (password.isBlank()) {
                        passwordError = "Password tidak boleh kosong"
                        hasError = true
                    } else if (password.length < 8) {
                        passwordError = "Password minimal 8 karakter"
                        hasError = true
                    }

                    if (confirmPassword.isBlank()) {
                        confirmPasswordError = "Konfirmasi password tidak boleh kosong"
                        hasError = true
                    } else if (password != confirmPassword) {
                        confirmPasswordError = "Password tidak cocok"
                        hasError = true
                    }

                    if (!agreeToTerms) {
                        hasError = true
                        // Show snackbar or toast
                    }

                    if (!hasError) {
                        isLoading = true
                        // Simulate API call
                        onSignUpSuccess()
                    }
                },
                isLoading = isLoading,
                enabled = agreeToTerms
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Login Text
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Sudah punya akun? ",
                    fontSize = 14.sp,
                    color = TextSecondary
                )
                Text(
                    text = "Login",
                    fontSize = 14.sp,
                    color = Primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToLogin() }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

