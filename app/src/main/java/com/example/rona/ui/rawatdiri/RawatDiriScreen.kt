package com.example.rona.ui.rawatdiri

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.Artikel
import com.example.rona.data.model.TargetPembaca
import com.example.rona.data.repository.ArtikelEdukasiContoh
import com.example.rona.data.repository.PanduanRawatDiriContoh
import com.example.rona.ui.component.KartuBaris
import com.example.rona.ui.edukasi.PesanEdukasi
import com.example.rona.ui.edukasi.Saringan
import com.example.rona.ui.edukasi.SedangMemuat
import com.example.rona.ui.edukasi.aksen
import com.example.rona.ui.edukasi.gambar
import com.example.rona.ui.edukasi.info
import com.example.rona.ui.edukasi.lencana
import com.example.rona.ui.theme.RonaTheme

/** Figma 07, 25, dan 26. */
@Composable
fun RawatDiriScreen(
    uiState: RawatDiriUiState,
    onPilihTarget: (TargetPembaca) -> Unit,
    onPanduan: (String) -> Unit,
    onArtikel: (String) -> Unit,
    onCekRisiko: () -> Unit,
    onCobaLagi: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Pembuka()
        Saringan(uiState.target, onPilihTarget)
        KartuTips()
        when {
            uiState.memuat -> SedangMemuat()
            uiState.gagal ->
                PesanEdukasi(stringResource(R.string.rawat_diri_gagal), onCobaLagi = onCobaLagi)
            uiState.panduan.isEmpty() -> PesanEdukasi(stringResource(R.string.rawat_diri_kosong))
            else -> {
                Daftar(
                    judul = stringResource(R.string.rawat_diri_panduan),
                    isi = uiState.panduan,
                    keterangan = { it.info() },
                    onPilih = onPanduan
                )
                if (uiState.bacaan.isNotEmpty()) {
                    Daftar(
                        judul = stringResource(R.string.rawat_diri_bacaan),
                        isi = uiState.bacaan,
                        keterangan = { artikel ->
                            artikel.durasiMenit?.let {
                                stringResource(R.string.rawat_diri_bacaan_info, it)
                            }
                        },
                        onPilih = onArtikel
                    )
                }
            }
        }
        KartuBaris(
            judul = stringResource(R.string.rawat_diri_cek),
            keterangan = stringResource(R.string.rawat_diri_cek_ket),
            ikon = R.drawable.ic_denyut,
            warna = MaterialTheme.colorScheme.surfaceVariant,
            warnaLencana = MaterialTheme.colorScheme.surfaceContainer,
            warnaGaris = MaterialTheme.colorScheme.surfaceVariant,
            onClick = onCekRisiko
        )
    }
}

@Composable
private fun Pembuka() {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(
            text = stringResource(R.string.rawat_diri_label),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(R.string.tab_rawat_diri),
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.semantics { heading() }
        )
        Text(
            text = stringResource(R.string.rawat_diri_pengantar),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun KartuTips() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.shapes.large)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = stringResource(R.string.rawat_diri_tips_judul),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = stringResource(R.string.rawat_diri_tips_isi),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun Daftar(
    judul: String,
    isi: List<Artikel>,
    keterangan: @Composable (Artikel) -> String?,
    onPilih: (String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
        Text(
            text = judul,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.semantics { heading() }
        )
        isi.forEach { artikel ->
            KartuBaris(
                judul = artikel.judul,
                keterangan = keterangan(artikel),
                ikon = artikel.ikon.gambar,
                warnaLencana = artikel.warna.lencana,
                warnaIkon = artikel.warna.aksen,
                onClick = { onPilih(artikel.id) }
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 900)
@Composable
private fun RawatDiriScreenPreview() {
    RonaTheme {
        RawatDiriScreen(
            uiState = RawatDiriUiState(
                target = TargetPembaca.PEREMPUAN,
                semuaPanduan = PanduanRawatDiriContoh,
                semuaArtikel = ArtikelEdukasiContoh,
                memuat = false
            ),
            onPilihTarget = {},
            onPanduan = {},
            onArtikel = {},
            onCekRisiko = {},
            onCobaLagi = {}
        )
    }
}
