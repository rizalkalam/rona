package com.example.rona.ui.belajar

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.Sumber
import com.example.rona.ui.cek.BilahKemajuan
import com.example.rona.ui.cek.LabelBulat
import com.example.rona.ui.theme.CokelatJawaban
import com.example.rona.ui.theme.JinggaJawaban

@Composable
internal fun Kemajuan(nomor: Int, total: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = stringResource(R.string.belajar_nomor, nomor, total),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        BilahKemajuan(nomor, total)
    }
}

/** Jawaban, penjelasan, dan sumber yang muncul setelah menjawab. */
@Composable
internal fun KartuJawaban(tepat: Boolean, judul: String, penjelasan: String, sumber: Sumber) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = if (tepat) MaterialTheme.colorScheme.primaryContainer else JinggaJawaban,
        // Pembaca layar langsung membacakan jawabannya setelah menebak
        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(17.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LabelBulat(
                stringResource(if (tepat) R.string.belajar_tepat else R.string.belajar_belum_tepat),
                MaterialTheme.colorScheme.surfaceContainer,
                if (tepat) MaterialTheme.colorScheme.primary else CokelatJawaban
            )
            Text(
                text = judul,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = penjelasan,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            TautanSumber(sumber)
        }
    }
}

/** Sitasi jurnal yang membuka halaman jurnalnya. */
@Composable
internal fun TautanSumber(sumber: Sumber) {
    val pembuka = LocalUriHandler.current
    Text(
        text = stringResource(R.string.belajar_sumber, sumber.sitasi),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textDecoration = TextDecoration.Underline,
        modifier = Modifier
            .clickable(role = Role.Button) {
                // HP tanpa aplikasi browser melempar kesalahan ini
                try {
                    pembuka.openUri(sumber.url)
                } catch (_: IllegalArgumentException) {
                }
            }
            .padding(vertical = 8.dp)
    )
}

/** Kartu hijau untuk layar Selesai dan detail istilah. */
@Composable
internal fun KartuRingkasan(judul: String, keterangan: String) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(17.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = judul,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.semantics { heading() }
            )
            Text(
                text = keterangan,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
