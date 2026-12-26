package com.example.rona.ui.beranda

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.ui.component.LogoRona
import com.example.rona.ui.theme.HijauPucat
import com.example.rona.ui.theme.MerahGaris
import com.example.rona.ui.theme.MerahPucat
import com.example.rona.ui.theme.RonaTheme

// Tampilan saja: belum ada ViewModel, dan aksi tombol diisi saat navigasi dibuat.
@Composable
fun BerandaScreen(
    nama: String,
    modifier: Modifier = Modifier,
    onNotifikasi: () -> Unit = {},
    onCekRisiko: () -> Unit = {},
    onRawatDiri: () -> Unit = {},
    onEdukasi: () -> Unit = {},
    onPengingat: () -> Unit = {},
    onBantuan: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Identitas(onNotifikasi)
        Sapaan(nama)
        KartuCekRisiko(onCekRisiko)
        Text(
            text = stringResource(R.string.beranda_jelajahi),
            style = MaterialTheme.typography.titleMedium
        )
        Row(
            modifier = Modifier.height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            KartuJelajah(
                ikon = R.drawable.ic_leaf_card,
                judul = stringResource(R.string.tab_rawat_diri),
                keterangan = stringResource(R.string.beranda_rawat_diri_ket),
                warna = MaterialTheme.colorScheme.secondaryContainer,
                onClick = onRawatDiri,
                modifier = Modifier.weight(1f).fillMaxHeight()
            )
            KartuJelajah(
                ikon = R.drawable.ic_book_card,
                judul = stringResource(R.string.tab_edukasi),
                keterangan = stringResource(R.string.beranda_edukasi_ket),
                warna = MaterialTheme.colorScheme.tertiaryContainer,
                onClick = onEdukasi,
                modifier = Modifier.weight(1f).fillMaxHeight()
            )
        }
        KartuBaris(
            ikon = R.drawable.ic_bell,
            judul = stringResource(R.string.beranda_pengingat),
            keterangan = stringResource(R.string.beranda_pengingat_ket),
            warnaLencana = HijauPucat,
            warna = MaterialTheme.colorScheme.surfaceContainer,
            warnaGaris = MaterialTheme.colorScheme.outlineVariant,
            warnaJudul = MaterialTheme.colorScheme.onSurface,
            onClick = onPengingat
        )
        KartuBaris(
            ikon = R.drawable.ic_shield,
            judul = stringResource(R.string.beranda_bantuan),
            keterangan = stringResource(R.string.beranda_bantuan_ket),
            warnaLencana = MaterialTheme.colorScheme.errorContainer,
            warna = MerahPucat,
            warnaGaris = MerahGaris,
            warnaJudul = MaterialTheme.colorScheme.error,
            onClick = onBantuan
        )
    }
}

@Composable
private fun Identitas(onNotifikasi: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(9.dp)
    ) {
        LogoRona()
        Spacer(Modifier.weight(1f))
        Surface(
            onClick = onNotifikasi,
            shape = MaterialTheme.shapes.small,
            color = MaterialTheme.colorScheme.surfaceContainer
        ) {
            Box(Modifier.size(36.dp), contentAlignment = Alignment.Center) {
                Icon(
                    painterResource(R.drawable.ic_bell),
                    contentDescription = stringResource(R.string.beranda_notifikasi),
                    tint = Color.Unspecified
                )
            }
        }
    }
}

@Composable
private fun Sapaan(nama: String) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(
            text = stringResource(R.string.beranda_label),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(R.string.beranda_sapaan, nama),
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = stringResource(R.string.beranda_pengantar),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun KartuCekRisiko(onClick: () -> Unit) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(11.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        text = stringResource(R.string.cek_label),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = stringResource(R.string.cek_judul),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(Modifier.width(8.dp))
                Image(
                    painterResource(R.drawable.ic_pulse),
                    contentDescription = null,
                    modifier = Modifier.size(82.dp)
                )
            }
            Text(
                text = stringResource(R.string.cek_keterangan),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(
                onClick = onClick,
                shape = RoundedCornerShape(15.dp),
                modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp)
            ) {
                Icon(
                    painterResource(R.drawable.ic_arrow),
                    contentDescription = null,
                    tint = Color.Unspecified
                )
                Spacer(Modifier.width(9.dp))
                Text(
                    text = stringResource(R.string.cek_tombol),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun KartuJelajah(
    @DrawableRes ikon: Int,
    judul: String,
    keterangan: String,
    warna: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Kartu(onClick, warna, RoundedCornerShape(18.dp), modifier) {
        Column(
            modifier = Modifier.padding(13.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Lencana(ikon, 34, 11, MaterialTheme.colorScheme.surfaceContainer)
            Text(
                judul,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                keterangan,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun KartuBaris(
    @DrawableRes ikon: Int,
    judul: String,
    keterangan: String,
    warnaLencana: Color,
    warna: Color,
    warnaGaris: Color,
    warnaJudul: Color,
    onClick: () -> Unit,
) {
    Kartu(onClick, warna, MaterialTheme.shapes.medium, border = BorderStroke(1.dp, warnaGaris)) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Lencana(ikon, 40, 13, warnaLencana)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(judul, style = MaterialTheme.typography.titleSmall, color = warnaJudul)
                Text(
                    keterangan,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                painterResource(R.drawable.ic_chevron),
                contentDescription = null,
                tint = Color.Unspecified
            )
        }
    }
}

@Composable
private fun Kartu(
    onClick: () -> Unit,
    warna: Color,
    bentuk: Shape,
    modifier: Modifier = Modifier,
    border: BorderStroke? = null,
    isi: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = bentuk,
        color = warna,
        border = border,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(content = isi)
    }
}

@Composable
private fun Lencana(@DrawableRes ikon: Int, ukuran: Int, sudut: Int, warna: Color) {
    Surface(shape = RoundedCornerShape(sudut.dp), color = warna) {
        Box(Modifier.size(ukuran.dp), contentAlignment = Alignment.Center) {
            Icon(painterResource(ikon), contentDescription = null, tint = Color.Unspecified)
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 730)
@Composable
private fun BerandaScreenPreview() {
    RonaTheme { BerandaScreen(nama = "Ais") }
}
