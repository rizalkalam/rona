package com.example.rona.ui.belajar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.repository.contoh.istilahContoh
import com.example.rona.ui.component.BilahJudul
import com.example.rona.ui.component.KartuBaris
import com.example.rona.ui.component.KolomCari
import com.example.rona.ui.edukasi.PesanEdukasi
import com.example.rona.ui.edukasi.SedangMemuat
import com.example.rona.ui.theme.RonaTheme

/** Figma 160. */
@Composable
fun KamusScreen(
    uiState: KamusUiState,
    onCari: (String) -> Unit,
    onIstilah: (String) -> Unit,
    onCobaLagi: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        BilahJudul(stringResource(R.string.edukasi_kamus), onKembali)
        Text(
            text = stringResource(R.string.kamus_pengantar),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        KolomCari(uiState.kata, onCari, stringResource(R.string.kamus_cari))
        when {
            uiState.memuat -> SedangMemuat()
            uiState.gagal ->
                PesanEdukasi(stringResource(R.string.kamus_gagal), onCobaLagi = onCobaLagi)
            uiState.daftar.isEmpty() -> PesanEdukasi(stringResource(R.string.kamus_kosong))
            else -> uiState.daftar.forEach { istilah ->
                KartuBaris(judul = istilah.nama, onClick = { onIstilah(istilah.id) })
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 700)
@Composable
private fun KamusScreenPreview() {
    RonaTheme {
        KamusScreen(
            uiState = KamusUiState(semua = istilahContoh, memuat = false),
            onCari = {},
            onIstilah = {},
            onCobaLagi = {},
            onKembali = {}
        )
    }
}
