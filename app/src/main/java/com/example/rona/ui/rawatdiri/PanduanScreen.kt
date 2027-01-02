package com.example.rona.ui.rawatdiri

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.Artikel
import com.example.rona.data.repository.PanduanRawatDiriContoh
import com.example.rona.ui.component.BilahJudul
import com.example.rona.ui.component.TombolUtama
import com.example.rona.ui.edukasi.Catatan
import com.example.rona.ui.edukasi.DetailArtikelUiState
import com.example.rona.ui.edukasi.KartuTeks
import com.example.rona.ui.edukasi.Kepala
import com.example.rona.ui.edukasi.Paragraf
import com.example.rona.ui.edukasi.PesanEdukasi
import com.example.rona.ui.edukasi.SedangMemuat
import com.example.rona.ui.edukasi.TombolKembali
import com.example.rona.ui.edukasi.label
import com.example.rona.ui.theme.RonaTheme

/** Figma 30, 31, dan 32. */
@Composable
fun PanduanScreen(
    uiState: DetailArtikelUiState,
    onArtikel: (String) -> Unit,
    onDaftarPanduan: () -> Unit,
    onCobaLagi: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        BilahJudul(stringResource(R.string.rawat_diri_panduan), onKembali)
        when (uiState) {
            DetailArtikelUiState.Memuat -> SedangMemuat()
            DetailArtikelUiState.TidakAda ->
                PesanEdukasi(stringResource(R.string.panduan_tidak_ada))
            DetailArtikelUiState.Gagal ->
                PesanEdukasi(stringResource(R.string.rawat_diri_gagal), onCobaLagi = onCobaLagi)
            is DetailArtikelUiState.Berhasil ->
                IsiPanduan(uiState.artikel, onArtikel, onDaftarPanduan)
        }
    }
}

@Composable
private fun IsiPanduan(
    panduan: Artikel,
    onArtikel: (String) -> Unit,
    onDaftarPanduan: () -> Unit,
) {
    Kepala(
        panduan,
        label = stringResource(R.string.panduan_label, stringResource(panduan.target.label))
    )
    panduan.bagian.forEach { bagian ->
        KartuTeks(judul = bagian.judul) {
            bagian.butir.forEachIndexed { urutan, langkah -> Langkah(urutan + 1, langkah) }
        }
    }
    if (panduan.ditinjauOleh == null) Paragraf(stringResource(R.string.artikel_belum_ditinjau))
    panduan.catatan?.let { Catatan(it) }
    panduan.terkaitId?.let {
        TombolUtama(stringResource(R.string.panduan_alasan), onClick = { onArtikel(it) })
    }
    TombolKembali(stringResource(R.string.panduan_kembali), onDaftarPanduan)
}

@Composable
private fun Langkah(nomor: Int, teks: String) {
    Row(
        // Pembaca layar menyebut nomor dan langkahnya sekaligus
        modifier = Modifier.padding(top = 4.dp).semantics(mergeDescendants = true) {},
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = nomor.toString(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Paragraf(teks, Modifier.weight(1f))
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 800)
@Composable
private fun PanduanScreenPreview() {
    RonaTheme {
        PanduanScreen(
            uiState = DetailArtikelUiState.Berhasil(
                PanduanRawatDiriContoh.first { it.id == "panduan-vulva" }
            ),
            onArtikel = {},
            onDaftarPanduan = {},
            onCobaLagi = {},
            onKembali = {}
        )
    }
}
