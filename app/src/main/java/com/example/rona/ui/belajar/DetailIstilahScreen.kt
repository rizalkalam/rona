package com.example.rona.ui.belajar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.repository.contoh.istilahContoh
import com.example.rona.ui.cek.TombolGaris
import com.example.rona.ui.component.BilahJudul
import com.example.rona.ui.component.TombolUtama
import com.example.rona.ui.edukasi.Paragraf
import com.example.rona.ui.edukasi.PesanEdukasi
import com.example.rona.ui.edukasi.SedangMemuat
import com.example.rona.ui.theme.RonaTheme

/** Figma 161 dan 162. */
@Composable
fun DetailIstilahScreen(
    uiState: KamusUiState,
    istilahId: String,
    onArtikel: (String) -> Unit,
    onCobaLagi: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        BilahJudul(stringResource(R.string.edukasi_kamus), onKembali)
        val istilah = uiState.istilah(istilahId)
        when {
            uiState.memuat -> SedangMemuat()
            uiState.gagal ->
                PesanEdukasi(stringResource(R.string.kamus_gagal), onCobaLagi = onCobaLagi)
            istilah == null -> PesanEdukasi(stringResource(R.string.kamus_tidak_ada))
            else -> {
                KartuRingkasan(judul = istilah.nama, keterangan = istilah.penjelasan)
                Paragraf(stringResource(R.string.artikel_belum_ditinjau))
                istilah.artikelId?.let {
                    TombolUtama(
                        stringResource(R.string.belajar_baca),
                        onClick = { onArtikel(it) }
                    )
                }
                TombolGaris(stringResource(R.string.kamus_kembali), onKembali)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 560)
@Composable
private fun DetailIstilahScreenPreview() {
    RonaTheme {
        DetailIstilahScreen(
            uiState = KamusUiState(semua = istilahContoh, memuat = false),
            istilahId = "buah-zakar",
            onArtikel = {},
            onCobaLagi = {},
            onKembali = {}
        )
    }
}
