package com.example.rona.ui.akun

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.ui.component.KolomKataSandi
import com.example.rona.ui.component.KolomTeks
import com.example.rona.ui.component.LogoRona
import com.example.rona.ui.component.TombolUtama
import com.example.rona.ui.theme.RonaTheme

// Figma 01
@Composable
fun MasukScreen(
    uiState: MasukUiState,
    onUbahEmail: (String) -> Unit,
    onUbahKataSandi: (String) -> Unit,
    onMasuk: () -> Unit,
    modifier: Modifier = Modifier,
    onLupaSandi: () -> Unit = {},
    onDaftar: () -> Unit = {},
) {
    Surface(modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        BoxWithConstraints(Modifier.safeDrawingPadding()) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .heightIn(min = maxHeight)
                    .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 14.dp),
                // Formulir menempel di bawah layar, dan bisa digulir saat keyboard terbuka
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.padding(bottom = 32.dp),
                    verticalArrangement = Arrangement.spacedBy(60.dp)
                ) {
                    LogoRona()
                    JudulAkun(
                        label = stringResource(R.string.masuk_label),
                        judul = stringResource(R.string.masuk_judul),
                        pengantar = stringResource(R.string.masuk_pengantar)
                    )
                }
                Column(Modifier.fillMaxWidth()) {
                    KolomTeks(
                        label = stringResource(R.string.akun_email),
                        nilai = uiState.email,
                        onUbah = onUbahEmail,
                        contoh = stringResource(R.string.akun_email_contoh),
                        kesalahan = uiState.salahEmail?.let { stringResource(it) },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    KolomKataSandi(
                        nilai = uiState.kataSandi,
                        onUbah = onUbahKataSandi,
                        kesalahan = uiState.salahKataSandi?.let { stringResource(it) },
                        onSelesai = onMasuk
                    )
                    TautanTeks(
                        teks = stringResource(R.string.masuk_lupa_sandi),
                        onClick = onLupaSandi,
                        modifier = Modifier.align(Alignment.End)
                    )
                    uiState.gagalMasuk?.let { pesan ->
                        Text(
                            text = stringResource(pesan),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                        )
                    }
                    TombolUtama(
                        teks = stringResource(R.string.masuk_tombol),
                        onClick = onMasuk,
                        aktif = !uiState.memuat,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                    PindahLayarAkun(
                        pertanyaan = stringResource(R.string.masuk_belum_punya),
                        tautan = stringResource(R.string.masuk_daftar),
                        onClick = onDaftar
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun MasukScreenPreview() {
    RonaTheme {
        MasukScreen(MasukUiState(), onUbahEmail = {}, onUbahKataSandi = {}, onMasuk = {})
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun MasukScreenSalahPreview() {
    RonaTheme {
        MasukScreen(
            MasukUiState(
                email = "nama",
                salahEmail = R.string.akun_email_salah,
                salahKataSandi = R.string.akun_kata_sandi_kosong
            ),
            onUbahEmail = {}, onUbahKataSandi = {}, onMasuk = {}
        )
    }
}
