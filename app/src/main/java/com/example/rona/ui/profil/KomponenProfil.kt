package com.example.rona.ui.profil

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

/** Tombol selebar layar tanpa panah. Bawaannya putih dengan teks hijau, seperti "Batal". */
@Composable
internal fun TombolProfil(
    teks: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes ikon: Int? = null,
    warna: Color = MaterialTheme.colorScheme.surfaceContainer,
    warnaTeks: Color = MaterialTheme.colorScheme.primary,
    warnaGaris: Color? = MaterialTheme.colorScheme.outlineVariant,
    aktif: Boolean = true,
) {
    Button(
        onClick = onClick,
        enabled = aktif,
        shape = RoundedCornerShape(15.dp),
        colors = ButtonDefaults.buttonColors(containerColor = warna, contentColor = warnaTeks),
        border = warnaGaris?.let { BorderStroke(1.dp, it) },
        modifier = modifier.fillMaxWidth().heightIn(min = 50.dp)
    ) {
        if (ikon != null) {
            Icon(painterResource(ikon), contentDescription = null, modifier = Modifier.size(19.dp))
            Spacer(Modifier.width(9.dp))
        }
        Text(teks, style = MaterialTheme.typography.labelLarge)
    }
}
