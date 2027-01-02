package com.example.rona.ui.profil

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.ui.component.BilahJudul
import com.example.rona.ui.component.KolomTeks
import com.example.rona.ui.theme.RonaTheme

/** Figma 23. */
@Composable
fun UbahProfilScreen(
    uiState: UbahProfilUiState,
    onUbahNama: (String) -> Unit,
    onSimpan: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BilahJudul(stringResource(R.string.tab_profil), onKembali)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = stringResource(R.string.profil_ubah),
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.semantics { heading() }
            )
            Text(
                text = stringResource(R.string.profil_ubah_ket),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        KolomTeks(
            label = stringResource(R.string.profil_nama),
            nilai = uiState.nama,
            onUbah = onUbahNama,
            contoh = stringResource(R.string.profil_nama),
            keterangan = stringResource(R.string.profil_nama_ket),
            kesalahan = uiState.salahNama?.let { stringResource(it) },
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onDone = { onSimpan() })
        )
        // Server belum punya fitur ubah email. Kalau diubah di HP saja, email barunya
        // tidak bisa dipakai untuk masuk
        KolomTeks(
            label = stringResource(R.string.akun_email),
            nilai = uiState.email,
            onUbah = {},
            contoh = stringResource(R.string.akun_email_contoh),
            keterangan = stringResource(R.string.profil_email_ket),
            hanyaBaca = true
        )
        TombolProfil(
            teks = stringResource(R.string.profil_simpan),
            warna = MaterialTheme.colorScheme.primary,
            warnaTeks = MaterialTheme.colorScheme.onPrimary,
            warnaGaris = null,
            aktif = !uiState.memuat,
            onClick = onSimpan
        )
        TombolProfil(teks = stringResource(R.string.profil_batal), onClick = onKembali)
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 740)
@Composable
private fun UbahProfilScreenPreview() {
    RonaTheme {
        UbahProfilScreen(
            UbahProfilUiState(nama = "Ais", email = "nama@email.com"),
            onUbahNama = {}, onSimpan = {}, onKembali = {}
        )
    }
}
