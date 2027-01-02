package com.example.rona.ui.belajar

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.KartuMitos
import com.example.rona.data.model.Sumber
import com.example.rona.data.repository.contoh.kartuMitosContoh
import com.example.rona.ui.cek.BilahKemajuan
import com.example.rona.ui.cek.LabelBulat
import com.example.rona.ui.cek.TombolGaris
import com.example.rona.ui.component.BilahJudul
import com.example.rona.ui.component.TombolUtama
import com.example.rona.ui.edukasi.Paragraf
import com.example.rona.ui.edukasi.PesanEdukasi
import com.example.rona.ui.edukasi.SedangMemuat
import com.example.rona.ui.theme.CokelatJawaban
import com.example.rona.ui.theme.JinggaJawaban
import com.example.rona.ui.theme.RonaTheme

/** Figma 148–153. Menebak, jawaban, dan selesai adalah keadaan di layar yang sama. */
@Composable
fun MitosFaktaScreen(
    uiState: MitosFaktaUiState,
    onTebak: (Boolean) -> Unit,
    onLanjut: () -> Unit,
    onUlangi: () -> Unit,
    onArtikel: (String) -> Unit,
    onKuis: () -> Unit,
    onCobaLagi: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // key: posisi gulir kembali ke atas setiap ganti kartu
    key(uiState.indeks) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            BilahJudul(stringResource(R.string.edukasi_mitos), onKembali)
            val kartu = uiState.kartu
            when {
                uiState.memuat -> SedangMemuat()
                uiState.gagal ->
                    PesanEdukasi(stringResource(R.string.mitos_gagal), onCobaLagi = onCobaLagi)
                kartu != null -> {
                    Kemajuan(uiState.indeks + 1, uiState.daftar.size)
                    KartuPernyataan(kartu.pernyataan)
                    if (uiState.tebakan == null) {
                        PilihanTebakan(onTebak)
                    } else {
                        KartuJawaban(kartu, uiState.tepat)
                        TombolUtama(
                            stringResource(
                                if (uiState.terakhir) R.string.mitos_lihat_selesai
                                else R.string.mitos_lanjut
                            ),
                            onClick = onLanjut
                        )
                        kartu.artikelId?.let {
                            TombolGaris(stringResource(R.string.mitos_baca), { onArtikel(it) })
                        }
                    }
                }
                uiState.selesai -> Selesai(uiState.daftar.size, onKuis, onUlangi, onKembali)
                else -> PesanEdukasi(stringResource(R.string.mitos_kosong))
            }
        }
    }
}

@Composable
private fun Kemajuan(nomor: Int, total: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = stringResource(R.string.mitos_nomor, nomor, total),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        BilahKemajuan(nomor, total)
    }
}

@Composable
private fun KartuPernyataan(pernyataan: String) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(17.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            LabelBulat(
                stringResource(R.string.mitos_label),
                MaterialTheme.colorScheme.surfaceContainer,
                MaterialTheme.colorScheme.secondary
            )
            Text(
                text = pernyataan,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.semantics { heading() }
            )
        }
    }
}

@Composable
private fun PilihanTebakan(onTebak: (Boolean) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        TombolTebakan(
            teks = stringResource(R.string.mitos_mitos),
            warna = MaterialTheme.colorScheme.tertiaryContainer,
            warnaTeks = MaterialTheme.colorScheme.tertiary,
            onClick = { onTebak(false) },
            modifier = Modifier.weight(1f)
        )
        TombolTebakan(
            teks = stringResource(R.string.mitos_fakta),
            warna = MaterialTheme.colorScheme.primaryContainer,
            warnaTeks = MaterialTheme.colorScheme.primary,
            onClick = { onTebak(true) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun TombolTebakan(
    teks: String,
    warna: Color,
    warnaTeks: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(15.dp),
        color = warna,
        contentColor = warnaTeks,
        modifier = modifier.semantics { role = Role.Button }
    ) {
        Box(Modifier.heightIn(min = 54.dp), contentAlignment = Alignment.Center) {
            Text(teks, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun KartuJawaban(kartu: KartuMitos, tepat: Boolean) {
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
                stringResource(if (tepat) R.string.mitos_tepat else R.string.mitos_belum_tepat),
                MaterialTheme.colorScheme.surfaceContainer,
                if (tepat) MaterialTheme.colorScheme.primary else CokelatJawaban
            )
            Text(
                text = stringResource(
                    if (kartu.fakta) R.string.mitos_ini_fakta else R.string.mitos_ini_mitos
                ),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = kartu.penjelasan,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            TautanSumber(kartu.sumber)
        }
    }
}

/** Sitasi jurnal yang membuka halaman jurnalnya. */
@Composable
internal fun TautanSumber(sumber: Sumber) {
    val pembuka = LocalUriHandler.current
    Text(
        text = stringResource(R.string.mitos_sumber, sumber.sitasi),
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

@Composable
private fun Selesai(
    jumlah: Int,
    onKuis: () -> Unit,
    onUlangi: () -> Unit,
    onKembali: () -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(17.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.mitos_selesai),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.semantics { heading() }
            )
            Text(
                text = stringResource(R.string.mitos_selesai_ket, jumlah),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    Paragraf(stringResource(R.string.artikel_belum_ditinjau))
    TombolUtama(stringResource(R.string.mitos_ke_kuis), onClick = onKuis)
    TombolGaris(stringResource(R.string.mitos_ulangi), onUlangi)
    TombolGaris(stringResource(R.string.artikel_kembali), onKembali)
}

@Composable
private fun Contoh(uiState: MitosFaktaUiState) {
    RonaTheme { MitosFaktaScreen(uiState, {}, {}, {}, {}, {}, {}, {}) }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 560)
@Composable
private fun MitosTebakPreview() {
    Contoh(MitosFaktaUiState(daftar = kartuMitosContoh, memuat = false))
}

@Preview(showBackground = true, widthDp = 390, heightDp = 760)
@Composable
private fun MitosBelumTepatPreview() {
    Contoh(MitosFaktaUiState(daftar = kartuMitosContoh, tebakan = true, memuat = false))
}

@Preview(showBackground = true, widthDp = 390, heightDp = 560)
@Composable
private fun MitosSelesaiPreview() {
    Contoh(MitosFaktaUiState(daftar = kartuMitosContoh, indeks = 5, memuat = false))
}
