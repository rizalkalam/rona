package com.example.rona.ui.edukasi

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.Artikel
import com.example.rona.data.model.BagianArtikel
import com.example.rona.data.model.TujuanLanjutan
import com.example.rona.data.repository.ArtikelEdukasiContoh
import com.example.rona.ui.component.BilahJudul
import com.example.rona.ui.component.TombolUtama
import com.example.rona.ui.theme.MerahGaris
import com.example.rona.ui.theme.RonaTheme

/** Figma 10, 33–35, dan 135–144. */
@Composable
fun DetailArtikelScreen(
    uiState: DetailArtikelUiState,
    onPanduan: (String) -> Unit,
    onLanjutan: (TujuanLanjutan) -> Unit,
    onCobaLagi: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        BilahJudul(stringResource(R.string.tab_edukasi), onKembali)
        when (uiState) {
            DetailArtikelUiState.Memuat -> SedangMemuat()
            DetailArtikelUiState.TidakAda ->
                PesanEdukasi(stringResource(R.string.edukasi_tidak_ada))
            DetailArtikelUiState.Gagal ->
                PesanEdukasi(stringResource(R.string.edukasi_gagal), onCobaLagi = onCobaLagi)
            is DetailArtikelUiState.Berhasil ->
                IsiArtikel(uiState.artikel, onPanduan, onLanjutan, onKembali)
        }
    }
}

@Composable
private fun IsiArtikel(
    artikel: Artikel,
    onPanduan: (String) -> Unit,
    onLanjutan: (TujuanLanjutan) -> Unit,
    onKembali: () -> Unit,
) {
    Kepala(artikel)
    artikel.bagian.forEach { KartuBagian(it, artikel.terkaitId, onPanduan) }
    KartuSumber(artikel)
    artikel.lanjutan?.let { TombolUtama(it.teks, onClick = { onLanjutan(it.tujuan) }) }
    TombolKembali(stringResource(R.string.artikel_kembali), onKembali)
    Catatan(artikel.catatan ?: stringResource(R.string.artikel_catatan))
}

/** Tombol putih selebar layar. */
@Composable
internal fun TombolKembali(teks: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(15.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp)
    ) {
        Text(teks, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
internal fun Kepala(artikel: Artikel, label: String = artikel.info()) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(artikel.warnaKepala.latar, MaterialTheme.shapes.large)
            .padding(17.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = artikel.warnaKepala.aksen,
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceContainer, CircleShape)
                .padding(horizontal = 10.dp, vertical = 5.dp)
        )
        Text(
            text = artikel.judul,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.semantics { heading() }
        )
        Text(
            text = artikel.ringkasan,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun KartuBagian(
    bagian: BagianArtikel,
    panduanId: String?,
    onPanduan: (String) -> Unit,
) {
    KartuTeks(
        judul = bagian.judul,
        warnaJudul = if (bagian.penting) MaterialTheme.colorScheme.error
        else MaterialTheme.colorScheme.onSurface,
        warnaGaris = if (bagian.penting) MerahGaris else MaterialTheme.colorScheme.outlineVariant
    ) {
        bagian.isi?.let { Paragraf(it) }
        bagian.butir.forEach { Butir(it) }
        if (bagian.adaPanduan && panduanId != null) {
            Surface(
                onClick = { onPanduan(panduanId) },
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = stringResource(R.string.artikel_panduan),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                )
            }
        }
    }
}

@Composable
private fun KartuSumber(artikel: Artikel) {
    val peninjau = artikel.ditinjauOleh?.let { stringResource(R.string.artikel_peninjau, it) }
        ?: stringResource(R.string.artikel_belum_ditinjau)
    // Artikel pubertas di Figma tidak punya kartu sumber
    if (artikel.sumber.isEmpty()) {
        Paragraf(peninjau)
        return
    }
    KartuTeks(
        judul = stringResource(R.string.artikel_sumber),
        warna = MaterialTheme.colorScheme.surfaceVariant
    ) {
        artikel.sumber.forEach { Butir(it) }
        Paragraf(peninjau)
    }
}

@Composable
internal fun KartuTeks(
    judul: String,
    warna: Color = MaterialTheme.colorScheme.surfaceContainer,
    warnaJudul: Color = MaterialTheme.colorScheme.onSurface,
    warnaGaris: Color = MaterialTheme.colorScheme.outlineVariant,
    isi: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = warna,
        border = BorderStroke(1.dp, warnaGaris),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = judul,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.ExtraBold,
                color = warnaJudul,
                modifier = Modifier.semantics { heading() }
            )
            isi()
        }
    }
}

@Composable
internal fun Paragraf(teks: String, modifier: Modifier = Modifier) {
    Text(
        text = teks,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier
    )
}

@Composable
private fun Butir(teks: String) {
    Row(
        modifier = Modifier.padding(start = 7.dp).semantics(mergeDescendants = true) {},
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Paragraf("•")
        Paragraf(teks, Modifier.weight(1f))
    }
}

@Composable
internal fun Catatan(teks: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.shapes.medium)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(9.dp)
    ) {
        Icon(
            painterResource(R.drawable.ic_shield),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
        Text(
            text = teks,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 1700)
@Composable
private fun DetailArtikelScreenPreview() {
    RonaTheme {
        DetailArtikelScreen(
            uiState = DetailArtikelUiState.Berhasil(
                ArtikelEdukasiContoh.first { it.id == "keputihan" }
            ),
            onPanduan = {},
            onLanjutan = {},
            onCobaLagi = {},
            onKembali = {}
        )
    }
}
