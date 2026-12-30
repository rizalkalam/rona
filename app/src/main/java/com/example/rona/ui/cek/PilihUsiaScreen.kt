package com.example.rona.ui.cek

import androidx.annotation.StringRes
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.rona.R
import com.example.rona.data.model.KelompokUsia
import com.example.rona.ui.component.KartuBaris
import com.example.rona.ui.theme.RonaTheme

/** Figma layar 04. */
@Composable
fun PilihUsiaScreen(
    onPilih: (KelompokUsia) -> Unit,
    onDiLuarRentang: () -> Unit,
    onBantuan: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    KerangkaCek(stringResource(R.string.cek_bilah), onKembali, modifier) {
        KartuPengantar(
            label = stringResource(R.string.cek_usia_label),
            judul = stringResource(R.string.cek_usia_judul),
            keterangan = stringResource(R.string.cek_usia_ket),
            warna = MaterialTheme.colorScheme.primaryContainer,
            warnaLabel = MaterialTheme.colorScheme.primary
        )
        KelompokUsia.entries.forEach { usia ->
            KartuBaris(judul = stringResource(usia.teks), onClick = { onPilih(usia) })
        }
        KartuBaris(judul = stringResource(R.string.cek_usia_luar), onClick = onDiLuarRentang)
        Catatan(stringResource(R.string.cek_usia_catatan))
        TombolGaris(stringResource(R.string.cek_lihat_bantuan), onBantuan)
    }
}

@get:StringRes
internal val KelompokUsia.teks: Int
    get() = when (this) {
        KelompokUsia.USIA_10_12 -> R.string.cek_usia_10_12
        KelompokUsia.USIA_13_15 -> R.string.cek_usia_13_15
        KelompokUsia.USIA_16_19 -> R.string.cek_usia_16_19
    }

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun PilihUsiaPreview() {
    RonaTheme { PilihUsiaScreen({}, {}, {}, {}) }
}
