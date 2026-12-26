package com.example.rona.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Hanya mode terang, karena Figma belum punya desain mode gelap.
// Warna dinamis tidak dipakai supaya warna Figma tidak tertimpa.
private val SkemaWarna = lightColorScheme(
    primary = Hijau,
    onPrimary = Color.White,
    primaryContainer = HijauMuda,
    onPrimaryContainer = HijauTua,
    secondary = UnguTua,
    onSecondary = Color.White,
    secondaryContainer = UnguMuda,
    onSecondaryContainer = UnguTua,
    tertiary = CokelatTua,
    onTertiary = Color.White,
    tertiaryContainer = JinggaMuda,
    onTertiaryContainer = CokelatTua,
    background = Latar,
    onBackground = TeksUtama,
    surface = Latar,
    onSurface = TeksUtama,
    surfaceVariant = HijauPucat,
    onSurfaceVariant = TeksSekunder,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color.White,
    surfaceContainer = Color.White,
    outline = TeksSekunder,
    outlineVariant = Garis,
    error = Merah,
    onError = Color.White,
    errorContainer = MerahMuda,
    onErrorContainer = MerahTua,
)

private val Bentuk = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(21.dp),
)

@Composable
fun RonaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SkemaWarna,
        typography = Typography,
        shapes = Bentuk,
        content = content
    )
}
