package com.example.rona.ui.component

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.ui.theme.RonaTheme

/** Tombol hijau selebar layar dengan ikon panah. */
@Composable
fun TombolUtama(
    teks: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    aktif: Boolean = true,
) {
    Button(
        onClick = onClick,
        enabled = aktif,
        shape = RoundedCornerShape(15.dp),
        modifier = modifier.fillMaxWidth().heightIn(min = 50.dp)
    ) {
        Icon(
            painterResource(R.drawable.ic_arrow),
            contentDescription = null,
            tint = Color.Unspecified
        )
        Spacer(Modifier.width(9.dp))
        Text(text = teks, style = MaterialTheme.typography.labelLarge)
    }
}

@Preview(showBackground = true, widthDp = 390)
@Composable
private fun TombolUtamaPreview() {
    RonaTheme { TombolUtama(teks = "Masuk", onClick = {}) }
}
