package com.example.rona.ui.edukasi

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.Artikel
import com.example.rona.data.model.IkonArtikel
import com.example.rona.data.model.TargetPembaca
import com.example.rona.data.model.TopikArtikel
import com.example.rona.data.model.WarnaArtikel
import com.example.rona.ui.component.TombolUtama
import com.example.rona.ui.theme.HijauPucat

@get:DrawableRes
internal val IkonArtikel.gambar: Int
    get() = when (this) {
        IkonArtikel.MATAHARI -> R.drawable.ic_matahari
        IkonArtikel.BUKU -> R.drawable.ic_tab_book
        IkonArtikel.TETES -> R.drawable.ic_tetes
        IkonArtikel.KALENDER -> R.drawable.ic_kalender
        IkonArtikel.HATI -> R.drawable.ic_hati
        IkonArtikel.PERISAI -> R.drawable.ic_shield
        IkonArtikel.PERINGATAN -> R.drawable.ic_peringatan
    }

/** Latar lencana kecil di daftar. */
internal val WarnaArtikel.lencana: Color
    @Composable get() = if (this == WarnaArtikel.HIJAU) HijauPucat else latar

/** Latar kartu besar dan kepala artikel. */
internal val WarnaArtikel.latar: Color
    @Composable get() = when (this) {
        WarnaArtikel.HIJAU -> MaterialTheme.colorScheme.primaryContainer
        WarnaArtikel.UNGU -> MaterialTheme.colorScheme.secondaryContainer
        WarnaArtikel.JINGGA -> MaterialTheme.colorScheme.tertiaryContainer
        WarnaArtikel.MERAH -> MaterialTheme.colorScheme.errorContainer
    }

/** Warna ikon dan label di atas [latar]. */
internal val WarnaArtikel.aksen: Color
    @Composable get() = when (this) {
        WarnaArtikel.HIJAU -> MaterialTheme.colorScheme.primary
        WarnaArtikel.UNGU -> MaterialTheme.colorScheme.secondary
        WarnaArtikel.JINGGA -> MaterialTheme.colorScheme.tertiary
        WarnaArtikel.MERAH -> MaterialTheme.colorScheme.error
    }

@get:StringRes
internal val TargetPembaca.label: Int
    get() = when (this) {
        TargetPembaca.SEMUA -> R.string.edukasi_untuk_semua
        TargetPembaca.LAKI_LAKI -> R.string.edukasi_laki_laki
        TargetPembaca.PEREMPUAN -> R.string.edukasi_perempuan
    }

@get:StringRes
internal val TopikArtikel.label: Int
    get() = when (this) {
        TopikArtikel.PUBERTAS -> R.string.edukasi_topik_pubertas
        TopikArtikel.HAID -> R.string.edukasi_topik_haid
        TopikArtikel.KELUHAN -> R.string.edukasi_topik_keluhan
        TopikArtikel.BANTUAN -> R.string.edukasi_topik_bantuan
    }

/** Contoh: "Perempuan · 5 menit", atau "Perempuan · 4 langkah" untuk panduan. */
@Composable
internal fun Artikel.info(): String {
    val menit = durasiMenit
    return if (menit == null) {
        stringResource(R.string.panduan_info, stringResource(target.label), jumlahLangkah)
    } else {
        stringResource(R.string.edukasi_info, stringResource(target.label), menit)
    }
}

@Composable
internal fun SedangMemuat(modifier: Modifier = Modifier) {
    val keterangan = stringResource(R.string.edukasi_memuat)
    Box(modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(Modifier.semantics { contentDescription = keterangan })
    }
}

/** Pesan untuk keadaan kosong atau gagal. Tombol "Coba lagi" hanya ada kalau [onCobaLagi] diisi. */
@Composable
internal fun PesanEdukasi(
    pesan: String,
    modifier: Modifier = Modifier,
    onCobaLagi: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = pesan,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (onCobaLagi != null) TombolUtama(stringResource(R.string.coba_lagi), onCobaLagi)
    }
}
