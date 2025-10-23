package com.tugas.tokotugas.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tugas.tokotugas.components.TokoTugasButton
import com.tugas.tokotugas.components.TokoTugasOutlinedButton
import com.tugas.tokotugas.components.TokoTugasTextField
import com.tugas.tokotugas.ui.theme.*

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToSignUp: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        // Logo atau Title
        Text(
            text = "TokoTugas",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Primary
        )

        Text(
            text = "Marketplace Tugas & Project",
            fontSize = 14.sp,
            color = TextSecondary,
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Welcome Text
        Text(
            text = "Selamat Datang",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Masuk ke akun Anda untuk melanjutkan",
            fontSize = 14.sp,
            color = TextSecondary,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Email Field
        TokoTugasTextField(
            value = email,
            onValueChange = {
                email = it
                emailError = null
            },
            label = "Email atau Username",
            placeholder = "Masukkan email atau username",
            leadingIcon = Icons.Default.Email,
            keyboardType = KeyboardType.Email,
            errorMessage = emailError
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Password Field
        TokoTugasTextField(
            value = password,
            onValueChange = {
                password = it
                passwordError = null
            },
            label = "Password",
            placeholder = "Masukkan password",
            leadingIcon = Icons.Default.Lock,
            isPassword = true,
            errorMessage = passwordError
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Forgot Password
        Text(
            text = "Lupa Password?",
            fontSize = 14.sp,
            color = Primary,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .align(Alignment.End)
                .clickable { /* TODO: Navigate to forgot password */ }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Login Button
        TokoTugasButton(
            text = "LOGIN",
            onClick = {
                var hasError = false

                if (email.isBlank()) {
                    emailError = "Email atau username tidak boleh kosong"
                    hasError = true
                }

                if (password.isBlank()) {
                    passwordError = "Password tidak boleh kosong"
                    hasError = true
                } else if (password.length < 6) {
                    passwordError = "Password minimal 6 karakter"
                    hasError = true
                }

                if (!hasError) {
                    isLoading = true
                    // Simulate API call
                    // In real app, call your authentication API here
                    onLoginSuccess()
                }
            },
            isLoading = isLoading
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Divider with "atau"
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Divider(modifier = Modifier.weight(1f), color = Divider)
            Text(
                text = "atau",
                modifier = Modifier.padding(horizontal = 16.dp),
                color = TextSecondary,
                fontSize = 14.sp
            )
            Divider(modifier = Modifier.weight(1f), color = Divider)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sign Up Text
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Belum punya akun? ",
                fontSize = 14.sp,
                color = TextSecondary
            )
            Text(
                text = "Daftar Sekarang",
                fontSize = 14.sp,
                color = Primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onNavigateToSignUp() }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

