package com.example.rona.ui.edukasi

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.Artikel
import com.example.rona.data.repository.ArtikelEdukasiContoh
import com.example.rona.ui.component.BilahJudul
import com.example.rona.ui.component.IsiBaris
import com.example.rona.ui.component.KolomCari
import com.example.rona.ui.theme.RonaTheme

/** Figma 29. */
@Composable
fun SemuaTopikScreen(
    uiState: ArtikelUiState,
    onCari: (String) -> Unit,
    onArtikel: (String) -> Unit,
    onCobaLagi: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        BilahJudul(stringResource(R.string.edukasi_semua_topik), onKembali)
        KolomCari(uiState.kata, onCari, stringResource(R.string.edukasi_semua_topik_cari))
        when {
            uiState.memuat -> SedangMemuat()
            uiState.gagal ->
                PesanEdukasi(stringResource(R.string.edukasi_gagal), onCobaLagi = onCobaLagi)
            uiState.perTopik.isEmpty() -> PesanEdukasi(stringResource(R.string.edukasi_kosong))
            else -> uiState.perTopik.forEach { (topik, artikel) ->
                Text(
                    text = stringResource(topik.label),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.semantics { heading() }
                )
                KartuTopik(artikel, onArtikel)
            }
        }
    }
}

@Composable
private fun KartuTopik(daftar: List<Artikel>, onArtikel: (String) -> Unit) {
    val garis = MaterialTheme.colorScheme.outlineVariant
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, garis),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            daftar.forEachIndexed { urutan, artikel ->
                if (urutan > 0) HorizontalDivider(color = garis)
                Box(Modifier.clickable(role = Role.Button) { onArtikel(artikel.id) }) {
                    IsiBaris(
                        judul = artikel.judul,
                        keterangan = artikel.info(),
                        ikon = artikel.ikon.gambar,
                        warnaLencana = artikel.warna.lencana,
                        warnaIkon = artikel.warna.aksen
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 1400)
@Composable
private fun SemuaTopikScreenPreview() {
    RonaTheme {
        SemuaTopikScreen(
            uiState = ArtikelUiState(artikel = ArtikelEdukasiContoh, memuat = false),
            onCari = {},
            onArtikel = {},
            onCobaLagi = {},
            onKembali = {}
        )
    }
}
