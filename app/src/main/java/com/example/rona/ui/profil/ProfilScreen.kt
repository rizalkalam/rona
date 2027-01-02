package com.example.rona.ui.profil

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rona.R
import com.example.rona.ui.component.KartuBaris
import com.example.rona.ui.theme.MerahGaris
import com.example.rona.ui.theme.RonaTheme

/** Figma 08. Tidak ada keadaan memuat atau gagal, karena datanya dari sesi yang sudah terbaca. */
@Composable
fun ProfilScreen(
    nama: String,
    email: String,
    onUbah: () -> Unit,
    onPrivasi: () -> Unit,
    onCariLayanan: () -> Unit,
    onBantuan: () -> Unit,
    onKeluar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(
                text = stringResource(R.string.profil_label),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(R.string.tab_profil),
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.semantics { heading() }
            )
        }
        KartuProfil(nama, email, onUbah)
        Text(
            text = stringResource(R.string.profil_bagian_privasi),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.semantics { heading() }
        )
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            KartuBaris(
                ikon = R.drawable.ic_gembok,
                judul = stringResource(R.string.profil_privasi),
                keterangan = stringResource(R.string.profil_privasi_ket),
                warnaLencana = MaterialTheme.colorScheme.secondaryContainer,
                warnaIkon = MaterialTheme.colorScheme.secondary,
                onClick = onPrivasi
            )
            KartuBaris(
                ikon = R.drawable.ic_pin,
                judul = stringResource(R.string.beranda_layanan),
                keterangan = stringResource(R.string.beranda_layanan_ket),
                onClick = onCariLayanan
            )
            KartuBaris(
                ikon = R.drawable.ic_shield,
                judul = stringResource(R.string.bantuan_judul),
                keterangan = stringResource(R.string.beranda_bantuan_ket),
                warnaLencana = MaterialTheme.colorScheme.errorContainer,
                onClick = onBantuan
            )
        }
        TombolProfil(
            teks = stringResource(R.string.profil_keluar),
            ikon = R.drawable.ic_keluar,
            warnaTeks = MaterialTheme.colorScheme.error,
            warnaGaris = MerahGaris,
            onClick = onKeluar
        )
        CatatanPrivasi()
    }
}

@Composable
private fun KartuProfil(nama: String, email: String, onUbah: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape)
                        // Hanya hiasan, namanya sudah dibaca dari teks di sebelahnya
                        .clearAndSetSemantics {},
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = inisial(nama),
                        style = MaterialTheme.typography.titleLarge
                            .copy(fontSize = 22.sp, lineHeight = 28.sp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
                Column(Modifier.weight(1f)) {
                    Text(
                        text = nama,
                        style = MaterialTheme.typography.titleLarge
                            .copy(fontSize = 20.sp, lineHeight = 28.sp),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            TombolProfil(
                teks = stringResource(R.string.profil_ubah),
                ikon = R.drawable.ic_pensil,
                warnaGaris = null,
                onClick = onUbah
            )
        }
    }
}

@Composable
private fun CatatanPrivasi() {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                painterResource(R.drawable.ic_gembok),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = stringResource(R.string.profil_catatan),
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

/** Huruf pertama nama untuk lingkaran profil. Memakai code point supaya emoji tidak terpotong. */
internal fun inisial(nama: String): String {
    val rapi = nama.trim()
    if (rapi.isEmpty()) return "?"
    return String(Character.toChars(rapi.codePointAt(0))).uppercase()
}

@Preview(showBackground = true, widthDp = 390, heightDp = 740)
@Composable
private fun ProfilScreenPreview() {
    RonaTheme {
        ProfilScreen(
            nama = "Ais",
            email = "nama@email.com",
            onUbah = {}, onPrivasi = {}, onCariLayanan = {}, onBantuan = {}, onKeluar = {}
        )
    }
}
