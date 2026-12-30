package com.example.rona.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.ui.theme.HijauPucat
import com.example.rona.ui.theme.RonaTheme

/** Kartu satu baris dengan panah. Ikon dan keterangan boleh kosong. */
@Composable
fun KartuBaris(
    judul: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    keterangan: String? = null,
    @DrawableRes ikon: Int? = null,
    warnaLencana: Color = HijauPucat,
    warna: Color = MaterialTheme.colorScheme.surfaceContainer,
    warnaGaris: Color = MaterialTheme.colorScheme.outlineVariant,
    warnaJudul: Color = MaterialTheme.colorScheme.onSurface,
    warnaIkon: Color = Color.Unspecified,
) {
    val bentuk = if (ikon != null) MaterialTheme.shapes.medium else RoundedCornerShape(15.dp)
    Kartu(onClick, warna, bentuk, modifier, border = BorderStroke(1.dp, warnaGaris)) {
        IsiBaris(judul, keterangan, ikon, warnaLencana, warnaIkon, warnaJudul)
    }
}

/** Isi [KartuBaris] tanpa kartunya, untuk beberapa baris di dalam satu kartu. */
@Composable
fun IsiBaris(
    judul: String,
    keterangan: String? = null,
    @DrawableRes ikon: Int? = null,
    warnaLencana: Color = HijauPucat,
    warnaIkon: Color = Color.Unspecified,
    warnaJudul: Color = MaterialTheme.colorScheme.onSurface,
) {
    Row(
        modifier = Modifier.heightIn(min = 55.dp).padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(if (ikon != null) 12.dp else 10.dp)
    ) {
        if (ikon != null) Lencana(ikon, 40, 13, warnaLencana, warnaIkon)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(judul, style = MaterialTheme.typography.titleSmall, color = warnaJudul)
            if (keterangan != null) {
                Text(
                    keterangan,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Icon(
            painterResource(R.drawable.ic_chevron),
            contentDescription = null,
            tint = Color.Unspecified
        )
    }
}

@Preview(showBackground = true, widthDp = 390)
@Composable
private fun KartuBarisPreview() {
    RonaTheme {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            KartuBaris(
                judul = "Cari layanan kesehatan",
                keterangan = "Puskesmas, klinik, atau dokter",
                ikon = R.drawable.ic_pin,
                onClick = {}
            )
            KartuBaris(judul = "Panduan bantuan darurat", onClick = {})
        }
    }
}
