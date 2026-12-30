package com.example.rona.ui.cek

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.rona.R
import com.example.rona.data.model.Jalur
import com.example.rona.data.model.UntukSiapa
import com.example.rona.ui.component.KartuBaris
import com.example.rona.ui.theme.MerahMudaMagenta
import com.example.rona.ui.theme.RonaTheme
import com.example.rona.ui.theme.TeksMagenta

/** Figma layar 12 (laki-laki) dan 13 (perempuan). */
@Composable
fun PilihKeluhanScreen(
    untuk: UntukSiapa,
    daftar: List<Jalur>,
    memuat: Boolean,
    gagal: Boolean,
    onPilih: (Jalur) -> Unit,
    onCobaLagi: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val lakiLaki = untuk == UntukSiapa.LAKI_LAKI
    KerangkaCek(stringResource(R.string.cek_bilah), onKembali, modifier) {
        KartuPengantar(
            label = stringResource(
                if (lakiLaki) R.string.cek_keluhan_label_laki
                else R.string.cek_keluhan_label_perempuan
            ),
            judul = stringResource(R.string.cek_keluhan_judul),
            keterangan = stringResource(R.string.cek_keluhan_ket),
            warna = if (lakiLaki) MaterialTheme.colorScheme.secondaryContainer else MerahMudaMagenta,
            warnaLabel = if (lakiLaki) MaterialTheme.colorScheme.secondary else TeksMagenta
        )
        if (daftar.isEmpty()) {
            KeadaanData(memuat, gagal, onCobaLagi)
        } else {
            daftar.forEach { jalur ->
                KartuBaris(
                    judul = jalur.nama,
                    keterangan = jalur.keterangan,
                    onClick = { onPilih(jalur) }
                )
            }
            Catatan(stringResource(R.string.cek_keluhan_catatan))
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun PilihKeluhanPreview() {
    val contoh = Jalur("P1", "Keputihan tidak biasa", "Warna, bau, atau tekstur berubah.", "Keputihan", emptySet())
    RonaTheme {
        PilihKeluhanScreen(UntukSiapa.PEREMPUAN, listOf(contoh), false, false, {}, {}, {})
    }
}
