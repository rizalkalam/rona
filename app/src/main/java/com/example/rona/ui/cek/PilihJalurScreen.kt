package com.example.rona.ui.cek

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.rona.R
import com.example.rona.data.model.KelompokUsia
import com.example.rona.data.model.UntukSiapa
import com.example.rona.ui.component.KartuBaris
import com.example.rona.ui.theme.RonaTheme

/** Figma layar 11. */
@Composable
fun PilihJalurScreen(
    usia: KelompokUsia?,
    onPilih: (UntukSiapa) -> Unit,
    onTidakYakin: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    KerangkaCek(stringResource(R.string.cek_bilah), onKembali, modifier) {
        KartuPengantar(
            label = stringResource(R.string.cek_jalur_label),
            judul = stringResource(R.string.cek_jalur_judul),
            keterangan = stringResource(R.string.cek_jalur_ket),
            warna = MaterialTheme.colorScheme.primaryContainer,
            warnaLabel = MaterialTheme.colorScheme.primary
        )
        LabelBulat(
            teks = usia?.let { stringResource(R.string.cek_jalur_usia, stringResource(it.teks)) }
                ?: stringResource(R.string.cek_jalur_usia_kosong),
            warna = MaterialTheme.colorScheme.surfaceVariant,
            warnaTeks = MaterialTheme.colorScheme.primary
        )
        KartuBaris(
            judul = stringResource(R.string.cek_laki),
            keterangan = stringResource(R.string.cek_laki_ket),
            onClick = { onPilih(UntukSiapa.LAKI_LAKI) }
        )
        KartuBaris(
            judul = stringResource(R.string.cek_perempuan),
            keterangan = stringResource(R.string.cek_perempuan_ket),
            onClick = { onPilih(UntukSiapa.PEREMPUAN) }
        )
        KartuBaris(
            judul = stringResource(R.string.cek_tidak_yakin),
            keterangan = stringResource(R.string.cek_tidak_yakin_ket),
            onClick = onTidakYakin
        )
        Catatan(stringResource(R.string.cek_jalur_catatan))
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun PilihJalurPreview() {
    RonaTheme { PilihJalurScreen(KelompokUsia.USIA_13_15, {}, {}, {}) }
}
