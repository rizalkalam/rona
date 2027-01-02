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
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.SoalKuis
import com.example.rona.data.repository.contoh.soalKuisContoh
import com.example.rona.ui.cek.TombolGaris
import com.example.rona.ui.component.BilahJudul
import com.example.rona.ui.component.TombolUtama
import com.example.rona.ui.edukasi.Paragraf
import com.example.rona.ui.edukasi.PesanEdukasi
import com.example.rona.ui.edukasi.SedangMemuat
import com.example.rona.ui.theme.RonaTheme

/** Figma 154–159. Soal, jawaban, dan selesai adalah keadaan di layar yang sama. */
@Composable
fun KuisScreen(
    uiState: KuisUiState,
    onPilih: (String) -> Unit,
    onLanjut: () -> Unit,
    onUlangi: () -> Unit,
    onArtikel: (String) -> Unit,
    onEdukasi: () -> Unit,
    onCobaLagi: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // key: posisi gulir kembali ke atas setiap ganti soal
    key(uiState.indeks) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            BilahJudul(stringResource(R.string.edukasi_kuis), onKembali)
            val soal = uiState.soal
            when {
                uiState.memuat -> SedangMemuat()
                uiState.gagal ->
                    PesanEdukasi(stringResource(R.string.kuis_gagal), onCobaLagi = onCobaLagi)
                soal != null -> {
                    Kemajuan(uiState.indeks + 1, uiState.daftar.size)
                    Text(
                        text = soal.pertanyaan,
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.semantics { heading() }
                    )
                    if (uiState.terpilih == null) {
                        soal.pilihan.forEach { pilihan ->
                            TombolGaris(pilihan.teks, { onPilih(pilihan.id) })
                        }
                    } else {
                        Jawaban(soal, uiState.terpilih.benar, uiState.terakhir, onLanjut, onArtikel)
                    }
                }
                uiState.selesai -> {
                    KartuRingkasan(
                        judul = stringResource(
                            R.string.kuis_skor, uiState.skor, uiState.daftar.size
                        ),
                        keterangan = stringResource(R.string.kuis_selesai_ket)
                    )
                    Paragraf(stringResource(R.string.artikel_belum_ditinjau))
                    TombolUtama(stringResource(R.string.kuis_ulangi), onClick = onUlangi)
                    TombolGaris(stringResource(R.string.artikel_kembali), onEdukasi)
                }
                else -> PesanEdukasi(stringResource(R.string.kuis_kosong))
            }
        }
    }
}

@Composable
private fun Jawaban(
    soal: SoalKuis,
    tepat: Boolean,
    terakhir: Boolean,
    onLanjut: () -> Unit,
    onArtikel: (String) -> Unit,
) {
    KartuJawaban(
        tepat = tepat,
        judul = stringResource(R.string.kuis_jawaban, soal.jawaban?.teks.orEmpty()),
        penjelasan = soal.penjelasan,
        sumber = soal.sumber
    )
    TombolUtama(
        stringResource(if (terakhir) R.string.belajar_lihat_selesai else R.string.belajar_lanjut),
        onClick = onLanjut
    )
    soal.artikelId?.let {
        TombolGaris(stringResource(R.string.belajar_baca), { onArtikel(it) })
    }
}

@Composable
private fun Contoh(uiState: KuisUiState) {
    RonaTheme { KuisScreen(uiState, {}, {}, {}, {}, {}, {}, {}) }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 560)
@Composable
private fun KuisSoalPreview() {
    Contoh(KuisUiState(daftar = soalKuisContoh, memuat = false))
}

@Preview(showBackground = true, widthDp = 390, heightDp = 700)
@Composable
private fun KuisBelumTepatPreview() {
    Contoh(KuisUiState(daftar = soalKuisContoh, memuat = false).pilih("a"))
}

@Preview(showBackground = true, widthDp = 390, heightDp = 560)
@Composable
private fun KuisSelesaiPreview() {
    Contoh(KuisUiState(daftar = soalKuisContoh, indeks = 5, skor = 4, memuat = false))
}
