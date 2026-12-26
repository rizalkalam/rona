package com.example.rona

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.ui.tooling.preview.Preview
import com.example.rona.ui.theme.RonaTheme
import com.example.rona.ui.beranda.BerandaScreen
import com.example.rona.ui.navigation.NavigasiBawah
import com.example.rona.ui.navigation.Tab
import com.example.rona.ui.splash.SplashScreen

class MainActivity : ComponentActivity() {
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
                if (splashSelesai) MainScreen()
                else SplashScreen(onSelesai = { splashSelesai = true })
            }
        }
    }
}

@Composable
fun MainScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { NavigasiBawah(terpilih = Tab.BERANDA, onPilih = {}) }
    ) { innerPadding ->
        // Nama contoh, diganti nama panggilan dari sesi setelah fitur akun ada
        BerandaScreen(nama = "Ais", modifier = Modifier.padding(innerPadding))
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 800)
@Composable
private fun MainScreenPreview() {
    RonaTheme {
        MainScreen()
    }
}
