package com.example.rona.ui.cek

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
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
import com.example.rona.data.model.Jalur
import com.example.rona.data.model.Jawaban
import com.example.rona.data.model.Pertanyaan
import com.example.rona.data.model.UntukSiapa
import com.example.rona.ui.component.KartuBaris
import com.example.rona.ui.theme.BiruMuda
import com.example.rona.ui.theme.BiruTua
import com.example.rona.ui.theme.MerahMudaMagenta
import com.example.rona.ui.theme.RonaTheme
import com.example.rona.ui.theme.TeksMagenta

/** Figma layar 39–130. Semua pertanyaan memakai layar ini. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PertanyaanScreen(
    uiState: CekRisikoUiState,
    onJawab: (Pertanyaan, Jawaban) -> Unit,
    onBantuan: () -> Unit,
    onCobaLagi: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // key: posisi gulir kembali ke atas setiap ganti pertanyaan
    key(uiState.pertanyaan?.id) {
        KerangkaCek(stringResource(R.string.cek_bilah), onKembali, modifier) {
            val pertanyaan = uiState.pertanyaan
            val jalur = uiState.jalur
            if (pertanyaan == null || jalur == null) {
                KeadaanData(uiState.memuat, uiState.gagal, onCobaLagi)
                return@KerangkaCek
            }
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(7.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                LabelUntuk(jalur)
                LabelBulat(
                    jalur.label,
                    MaterialTheme.colorScheme.surfaceVariant,
                    MaterialTheme.colorScheme.primary
                )
            }
            BilahKemajuan(uiState.indeks + 1, uiState.daftarPertanyaan.size)
            IsiPertanyaan(pertanyaan, uiState.indeks + 1, uiState.daftarPertanyaan.size)
            PilihanJawaban(pertanyaan) { onJawab(pertanyaan, it) }
            CatatanPertanyaan(pertanyaan)
            KartuBaris(judul = stringResource(R.string.cek_panduan_bantuan), onClick = onBantuan)
        }
    }
}

@Composable
private fun LabelUntuk(jalur: Jalur) = when (jalur.untuk.singleOrNull()) {
    UntukSiapa.LAKI_LAKI -> LabelBulat(
        stringResource(R.string.cek_laki),
        MaterialTheme.colorScheme.secondaryContainer,
        MaterialTheme.colorScheme.secondary
    )
    UntukSiapa.PEREMPUAN -> LabelBulat(
        stringResource(R.string.cek_perempuan), MerahMudaMagenta, TeksMagenta
    )
    null -> LabelBulat(stringResource(R.string.cek_semua), BiruMuda, BiruTua)
}

@Composable
private fun IsiPertanyaan(pertanyaan: Pertanyaan, nomor: Int, total: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (pertanyaan.tandaBahaya) {
            LabelBulat(
                stringResource(R.string.cek_nomor_bahaya, nomor, total),
                MaterialTheme.colorScheme.errorContainer,
                MaterialTheme.colorScheme.error
            )
        } else {
            LabelBulat(
                stringResource(R.string.cek_nomor, nomor, total),
                MaterialTheme.colorScheme.primaryContainer,
                MaterialTheme.colorScheme.primary
            )
        }
        Text(
            pertanyaan.teks,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.semantics { heading() }
        )
        Text(
            pertanyaan.penjelasan,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PilihanJawaban(pertanyaan: Pertanyaan, onJawab: (Jawaban) -> Unit) {
    val baris = listOf(
        listOf(Jawaban.YA to R.string.cek_ya, Jawaban.TIDAK to R.string.cek_tidak),
        listOf(Jawaban.RAGU to R.string.cek_ragu, Jawaban.TIDAK_TAHU to R.string.cek_tidak_tahu),
    )
    baris.forEach { pilihan ->
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            pilihan.forEach { (jawaban, teks) ->
                TombolGaris(stringResource(teks), { onJawab(jawaban) }, Modifier.weight(1f))
            }
        }
    }
    if (pertanyaan.bolehDilewati) {
        TombolGaris(stringResource(R.string.cek_lewati), { onJawab(Jawaban.LEWATI) })
    }
}

@Composable
private fun CatatanPertanyaan(pertanyaan: Pertanyaan) = when {
    pertanyaan.tandaBahaya -> Catatan(
        stringResource(R.string.cek_catatan_bahaya),
        MaterialTheme.colorScheme.errorContainer,
        MaterialTheme.colorScheme.error
    )
    pertanyaan.bolehDilewati -> Catatan(stringResource(R.string.cek_catatan_sensitif))
    else -> Catatan(stringResource(R.string.cek_catatan_umum))
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun PertanyaanPreview() {
    val contoh = Pertanyaan(
        "L1-Q1", "bahaya_umum",
        "Apakah kamu merasa sangat lemas, bingung, atau sulit tetap terjaga?",
        "Ini bisa tanda infeksi yang sudah menyebar.", "", tandaBahaya = true
    )
    val jalur = Jalur("L1", "", "", "Nyeri saat BAK", setOf(UntukSiapa.LAKI_LAKI))
    RonaTheme {
        PertanyaanScreen(
            CekRisikoUiState(jalur = jalur, daftarPertanyaan = List(7) { contoh }),
            { _, _ -> }, {}, {}, {}
        )
    }
}
