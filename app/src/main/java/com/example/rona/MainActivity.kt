package com.example.rona

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.rona.ui.theme.RonaTheme
import com.example.rona.ui.akun.DaftarViewModel
import com.example.rona.ui.akun.MasukViewModel
import com.example.rona.ui.navigation.AppNavigasi
import com.example.rona.ui.splash.SplashScreen

class MainActivity : ComponentActivity() {
    private val masukViewModel: MasukViewModel by viewModels { MasukViewModel.Factory }
    private val daftarViewModel: DaftarViewModel by viewModels { DaftarViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        // Ikon status bar tetap gelap, karena aplikasi hanya punya mode terang
        val terang = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        enableEdgeToEdge(statusBarStyle = terang, navigationBarStyle = terang)
        setContent {
            RonaTheme {
                // rememberSaveable: splash tidak diulang saat layar diputar
                var splashSelesai by rememberSaveable { mutableStateOf(false) }
                if (splashSelesai) AppNavigasi(masukViewModel, daftarViewModel)
                else SplashScreen(onSelesai = { splashSelesai = true })
            }
        }
    }
}
