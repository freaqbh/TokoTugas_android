package com.tugas.tokotugas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat
import com.tugas.tokotugas.navigation.TokoTugasApp
import com.tugas.tokotugas.ui.theme.TokoTugasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Make status bar icons light/dark based on theme
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        setContent {
            TokoTugasTheme {
                TokoTugasApp()
            }
        }
    }
}