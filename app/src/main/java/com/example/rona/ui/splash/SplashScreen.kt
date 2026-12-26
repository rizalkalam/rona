package com.example.rona.ui.splash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.tooling.preview.Preview
import com.example.rona.ui.component.LogoRona
import com.example.rona.ui.theme.RonaTheme
import kotlinx.coroutines.delay

private const val LAMA_SPLASH_MS = 1200L

// Digambar sendiri supaya tampilannya sama di semua versi Android
@Composable
fun SplashScreen(onSelesai: () -> Unit) {
    val selesai by rememberUpdatedState(onSelesai)
    LaunchedEffect(Unit) {
        delay(LAMA_SPLASH_MS)
        selesai()
    }
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(contentAlignment = Alignment.Center) {
            LogoRona(Modifier.scale(1.6f))
        }
    }
}

@Preview(widthDp = 390, heightDp = 800)
@Composable
private fun SplashScreenPreview() {
    RonaTheme { SplashScreen(onSelesai = {}) }
}
