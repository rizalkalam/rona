package com.example.rona.ui.cek

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.ui.component.BilahJudul

@Composable
internal fun KerangkaCek(
    judul: String,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    isi: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        BilahJudul(judul, onKembali)
        isi()
    }
}

/** Kartu besar berwarna di bagian atas layar. */
@Composable
internal fun KartuPengantar(
    label: String,
    judul: String,
    keterangan: String,
    warna: Color,
    warnaLabel: Color,
    tambahan: @Composable ColumnScope.() -> Unit = {},
) {
    Surface(shape = RoundedCornerShape(23.dp), color = warna) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(17.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LabelBulat(label, MaterialTheme.colorScheme.surfaceContainer, warnaLabel)
            Text(
                judul,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.semantics { heading() }
            )
            Text(
                keterangan,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            tambahan()
        }
    }
}

@Composable
internal fun LabelBulat(teks: String, warna: Color, warnaTeks: Color) {
    Surface(shape = RoundedCornerShape(20.dp), color = warna) {
        Text(
            teks,
            style = MaterialTheme.typography.labelMedium,
            color = warnaTeks,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

/** Kotak catatan dengan ikon perisai. */
@Composable
internal fun Catatan(
    teks: String,
    warna: Color = MaterialTheme.colorScheme.surfaceVariant,
    warnaTeks: Color = MaterialTheme.colorScheme.primary,
) {
    Surface(shape = RoundedCornerShape(15.dp), color = warna) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Icon(painterResource(R.drawable.ic_shield), contentDescription = null, tint = warnaTeks)
            Text(teks, style = MaterialTheme.typography.bodySmall, color = warnaTeks)
        }
    }
}

@Composable
internal fun TombolBerwarna(teks: String, warna: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(15.dp),
        colors = ButtonDefaults.buttonColors(containerColor = warna, contentColor = Color.White),
        modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp)
    ) {
        Icon(painterResource(R.drawable.ic_arrow), contentDescription = null, tint = Color.White)
        Spacer(Modifier.width(9.dp))
        Text(teks, style = MaterialTheme.typography.labelLarge, textAlign = TextAlign.Center)
    }
}

@Composable
internal fun TombolGaris(teks: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(15.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier.fillMaxWidth()
    ) {
        Box(
            Modifier.heightIn(min = 48.dp).padding(horizontal = 10.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                teks,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )
        }
    }
}

/** Tiga keadaan selain berhasil: memuat, gagal, dan kosong. */
@Composable
internal fun KeadaanData(memuat: Boolean, gagal: Boolean, onCobaLagi: () -> Unit) {
    if (memuat) {
        Box(Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }
    Text(
        stringResource(if (gagal) R.string.cek_gagal else R.string.cek_kosong),
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    if (gagal) TombolGaris(stringResource(R.string.cek_coba_lagi), onCobaLagi)
}

/** Bilah kemajuan beruas, satu ruas per pertanyaan. */
@Composable
internal fun BilahKemajuan(nomor: Int, total: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        repeat(total) { urutan ->
            Box(
                Modifier
                    .weight(1f)
                    .heightIn(min = 5.dp)
                    .background(
                        if (urutan < nomor) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outlineVariant,
                        RoundedCornerShape(3.dp)
                    )
            )
        }
    }
}
