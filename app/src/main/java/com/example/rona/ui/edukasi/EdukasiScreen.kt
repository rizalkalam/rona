package com.example.rona.ui.edukasi

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.Artikel
import com.example.rona.data.model.TargetPembaca
import com.example.rona.data.repository.ArtikelEdukasiContoh
import com.example.rona.ui.component.Kartu
import com.example.rona.ui.component.KartuBaris
import com.example.rona.ui.component.KolomCari
import com.example.rona.ui.component.Lencana
import com.example.rona.ui.theme.RonaTheme

/** Figma 09, 27, dan 28. */
@Composable
fun EdukasiScreen(
    uiState: ArtikelUiState,
    onCari: (String) -> Unit,
    onPilihTarget: (TargetPembaca) -> Unit,
    onArtikel: (String) -> Unit,
    onLihatSemua: () -> Unit,
    onMitos: () -> Unit,
    onKuis: () -> Unit,
    onKamus: () -> Unit,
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
        KolomCari(uiState.kata, onCari, stringResource(R.string.edukasi_cari))
        BelajarInteraktif(onMitos, onKuis, onKamus)
        Saringan(uiState.target, onPilihTarget)
        when {
            uiState.memuat -> SedangMemuat()
            uiState.gagal ->
                PesanEdukasi(stringResource(R.string.edukasi_gagal), onCobaLagi = onCobaLagi)
            else -> {
                uiState.utama?.let { KartuUtama(it, onClick = { onArtikel(it.id) }) }
                JudulDaftar(uiState, onLihatSemua)
                if (uiState.bacaan.isEmpty()) PesanEdukasi(stringResource(R.string.edukasi_kosong))
                Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    uiState.bacaan.forEach { artikel ->
                        KartuBaris(
                            judul = artikel.judul,
                            keterangan = artikel.info(),
                            ikon = artikel.ikon.gambar,
                            warnaLencana = artikel.warna.lencana,
                            warnaIkon = artikel.warna.aksen,
                            onClick = { onArtikel(artikel.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Pembuka() {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(
            text = stringResource(R.string.edukasi_label),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(R.string.tab_edukasi),
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.semantics { heading() }
        )
        Text(
            text = stringResource(R.string.edukasi_pengantar),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun BelajarInteraktif(onMitos: () -> Unit, onKuis: () -> Unit, onKamus: () -> Unit) {
    Row(
        modifier = Modifier.height(IntrinsicSize.Max),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        KartuBelajar(
            ikon = R.drawable.ic_tanya,
            judul = stringResource(R.string.edukasi_mitos),
            warna = MaterialTheme.colorScheme.secondaryContainer,
            onClick = onMitos,
            modifier = Modifier.weight(1f).fillMaxHeight()
        )
        KartuBelajar(
            ikon = R.drawable.ic_kuis,
            judul = stringResource(R.string.edukasi_kuis),
            warna = MaterialTheme.colorScheme.tertiaryContainer,
            onClick = onKuis,
            modifier = Modifier.weight(1f).fillMaxHeight()
        )
        KartuBelajar(
            ikon = R.drawable.ic_kamus,
            judul = stringResource(R.string.edukasi_kamus),
            warna = MaterialTheme.colorScheme.primaryContainer,
            onClick = onKamus,
            modifier = Modifier.weight(1f).fillMaxHeight()
        )
    }
}

@Composable
private fun KartuBelajar(
    @DrawableRes ikon: Int,
    judul: String,
    warna: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Kartu(onClick, warna, RoundedCornerShape(18.dp), modifier) {
        Column(
            modifier = Modifier.padding(11.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Lencana(ikon, 40, 13, MaterialTheme.colorScheme.surfaceContainer)
            Text(
                text = judul,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
internal fun Saringan(terpilih: TargetPembaca, onPilih: (TargetPembaca) -> Unit) {
    Row(
        modifier = Modifier.selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TargetPembaca.entries.forEach { target ->
            val aktif = target == terpilih
            Surface(
                selected = aktif,
                onClick = { onPilih(target) },
                shape = CircleShape,
                color = if (aktif) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.surfaceContainer,
                contentColor = if (aktif) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.primary,
                border = if (aktif) null
                else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.weight(1f).semantics { role = Role.RadioButton }
            ) {
                Box(Modifier.heightIn(min = 44.dp), contentAlignment = Alignment.Center) {
                    Text(
                        text = stringResource(
                            if (target == TargetPembaca.SEMUA) R.string.edukasi_semua
                            else target.label
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun KartuUtama(artikel: Artikel, onClick: () -> Unit) {
    val aksen = artikel.warna.aksen
    Kartu(onClick, artikel.warna.latar, MaterialTheme.shapes.large) {
        Row(
            modifier = Modifier.padding(horizontal = 15.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = artikel.info().uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = aksen
                )
                Text(
                    text = artikel.judul,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = stringResource(R.string.edukasi_baca),
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = aksen
                )
            }
            Box(
                modifier = Modifier
                    .size(82.dp)
                    .background(aksen.copy(alpha = 0.08f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(Modifier.size(68.dp).border(1.dp, aksen, CircleShape))
                Box(Modifier.size(52.dp).border(1.dp, aksen, CircleShape))
                Icon(
                    painterResource(artikel.ikon.gambar),
                    contentDescription = null,
                    tint = aksen,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    }
}

@Composable
private fun JudulDaftar(uiState: ArtikelUiState, onLihatSemua: () -> Unit) {
    val judul = when {
        uiState.mencari -> R.string.edukasi_hasil_cari
        uiState.target == TargetPembaca.LAKI_LAKI -> R.string.edukasi_bacaan_laki_laki
        uiState.target == TargetPembaca.PEREMPUAN -> R.string.edukasi_bacaan_perempuan
        else -> R.string.edukasi_bacaan_semua
    }
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = stringResource(judul),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f).semantics { heading() }
        )
        Text(
            text = stringResource(R.string.edukasi_lihat_semua),
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .clip(MaterialTheme.shapes.small)
                .clickable(role = Role.Button, onClick = onLihatSemua)
                .padding(vertical = 8.dp)
        )
    }
}

@Composable
private fun Contoh(uiState: ArtikelUiState) {
    RonaTheme {
        EdukasiScreen(uiState, {}, {}, {}, {}, {}, {}, {}, {})
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 840)
@Composable
private fun EdukasiScreenPreview() {
    Contoh(ArtikelUiState(artikel = ArtikelEdukasiContoh, memuat = false))
}

@Preview(showBackground = true, widthDp = 390, heightDp = 840)
@Composable
private fun EdukasiPerempuanPreview() {
    Contoh(
        ArtikelUiState(
            target = TargetPembaca.PEREMPUAN,
            artikel = ArtikelEdukasiContoh,
            memuat = false
        )
    )
}

@Preview(showBackground = true, widthDp = 390, heightDp = 640)
@Composable
private fun EdukasiGagalPreview() {
    Contoh(ArtikelUiState(memuat = false, gagal = true))
}
