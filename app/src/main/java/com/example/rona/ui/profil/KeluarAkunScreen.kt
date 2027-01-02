package com.example.rona.ui.profil

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rona.R
import com.example.rona.ui.component.BilahJudul
import com.example.rona.ui.component.Lencana
import com.example.rona.ui.theme.MerahGaris
import com.example.rona.ui.theme.MerahPucat
import com.example.rona.ui.theme.RonaTheme

/** Figma 24. */
@Composable
fun KeluarAkunScreen(
    memuat: Boolean,
    onKeluar: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Kalau layar ditutup di tengah proses, token bisa sudah dicabut server
    // sementara sesi di HP belum terhapus
    BackHandler(enabled = memuat) {}
    val kembali = { if (!memuat) onKembali() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BilahJudul(stringResource(R.string.tab_profil), kembali)
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MerahPucat,
            border = BorderStroke(1.dp, MerahGaris)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(17.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Lencana(
                    ikon = R.drawable.ic_keluar,
                    ukuran = 40,
                    sudut = 13,
                    warna = MaterialTheme.colorScheme.surfaceContainer,
                    warnaIkon = MaterialTheme.colorScheme.error
                )
                Text(
                    text = stringResource(R.string.profil_keluar_judul),
                    style = MaterialTheme.typography.headlineMedium
                        .copy(fontSize = 28.sp, lineHeight = 36.sp),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.semantics { heading() }
                )
                Text(
                    text = stringResource(R.string.profil_keluar_ket),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        TombolProfil(
            teks = stringResource(R.string.profil_keluar_ya),
            warna = MaterialTheme.colorScheme.error,
            warnaTeks = MaterialTheme.colorScheme.onError,
            warnaGaris = null,
            aktif = !memuat,
            onClick = onKeluar
        )
        TombolProfil(
            teks = stringResource(R.string.profil_batal),
            aktif = !memuat,
            onClick = kembali
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 740)
@Composable
private fun KeluarAkunScreenPreview() {
    RonaTheme { KeluarAkunScreen(memuat = false, onKeluar = {}, onKembali = {}) }
}
