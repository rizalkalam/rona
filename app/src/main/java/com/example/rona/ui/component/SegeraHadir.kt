package com.example.rona.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.ui.theme.RonaTheme

// Pengganti sementara untuk layar yang belum dibuat
@Composable
fun SegeraHadir(
    judul: String,
    modifier: Modifier = Modifier,
    keterangan: String = stringResource(R.string.segera_hadir),
    onKembali: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 22.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (onKembali != null) {
            TextButton(onClick = onKembali) { Text(stringResource(R.string.kembali)) }
        }
        Text(judul, style = MaterialTheme.typography.headlineMedium)
        Text(
            text = keterangan,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true, widthDp = 390)
@Composable
private fun SegeraHadirPreview() {
    RonaTheme { SegeraHadir(judul = "Edukasi", onKembali = {}) }
}
