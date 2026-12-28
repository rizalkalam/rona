package com.example.rona.ui.akun

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rona.data.model.Sesi
import com.example.rona.ui.component.KolomKataSandi
import com.example.rona.ui.component.KolomTeks
import com.example.rona.ui.component.LogoRona
import com.example.rona.ui.component.TombolUtama
import com.example.rona.ui.theme.RonaTheme

@Suppress("unused")
@Composable
fun DaftarRoute(
    viewModel: DaftarViewModel,
    onDaftarBerhasil: (Sesi) -> Unit,
    onKeMasuk: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.sesiBerhasil) {
        uiState.sesiBerhasil?.let { sesi ->
            onDaftarBerhasil(sesi)
            viewModel.selesaiNavigasi()
        }
    }

    DaftarScreen(
        uiState = uiState,
        onNamaPanggilanBerubah = viewModel::ubahNamaPanggilan,
        onEmailBerubah = viewModel::ubahEmail,
        onKataSandiBerubah = viewModel::ubahKataSandi,
        onIsiDataContoh = viewModel::isiDataContoh,
        onKlikDaftar = viewModel::daftar,
        onKeMasuk = onKeMasuk,
        modifier = modifier
    )
}

@Composable
fun DaftarScreen(
    uiState: DaftarUiState,
    onNamaPanggilanBerubah: (String) -> Unit,
    onEmailBerubah: (String) -> Unit,
    onKataSandiBerubah: (String) -> Unit,
    onIsiDataContoh: () -> Unit,
    onKlikDaftar: () -> Unit,
    onKeMasuk: () -> Unit,
    modifier: Modifier = Modifier
) {
    val warnaHijauUtama = Color(0xFF1F5342)
    val warnaLatarPrivasi = Color(0xFFEBF2EE)
    val warnaGarisTipis = Color(0xFFE0E5E2)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFCFDFA))
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 20.dp)
    ) {
        LogoRona()

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "MULAI DI SINI",
            style = MaterialTheme.typography.labelSmall.copy(
                color = warnaHijauUtama,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.8.sp
            )
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Buat akun",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1A2421)
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Belajar tentang tubuh dan pilih topik yang relevan buatmu.",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = Color(0xFF5A6562),
                lineHeight = 20.sp
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Input Nama panggilan
        KolomTeks(
            label = "Nama panggilan",
            nilai = uiState.namaPanggilan,
            onUbah = onNamaPanggilanBerubah,
            contoh = "Contoh: Ais",
            kesalahan = uiState.kesalahanNama,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Input Email
        KolomTeks(
            label = "Email",
            nilai = uiState.email,
            onUbah = onEmailBerubah,
            contoh = "nama@email.com",
            kesalahan = uiState.kesalahanEmail,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Input Kata sandi
        KolomKataSandi(
            nilai = uiState.kataSandi,
            onUbah = onKataSandiBerubah,
            kesalahan = uiState.kesalahanKataSandi
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Tombol Isi data contoh
        OutlinedButton(
            onClick = onIsiDataContoh,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, warnaGarisTipis),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White,
                contentColor = warnaHijauUtama
            )
        ) {
            Text(
                text = "Isi data contoh",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = warnaHijauUtama
                )
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Kartu info Kebijakan Privasi
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = warnaLatarPrivasi
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Baca Kebijakan Privasi sebelum membuat akun.",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = warnaHijauUtama,
                        fontWeight = FontWeight.Medium
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Gunakan data contoh untuk mencoba prototipe.",
            style = MaterialTheme.typography.bodySmall.copy(
                color = warnaHijauUtama,
                fontWeight = FontWeight.SemiBold
            )
        )

        if (uiState.pesanKesalahan != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = uiState.pesanKesalahan,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tombol Utama Buat akun
        TombolUtama(
            teks = if (uiState.sedangMemuat) "Memproses..." else "Buat akun",
            onClick = onKlikDaftar,
            aktif = !uiState.sedangMemuat
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Link kembali ke Masuk
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Sudah punya akun? ",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = Color(0xFF5A6562)
                )
            )
            Text(
                text = "Masuk",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = warnaHijauUtama,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.clickable(onClick = onKeMasuk)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DaftarScreenPreview() {
    RonaTheme {
        DaftarScreen(
            uiState = DaftarUiState(),
            onNamaPanggilanBerubah = {},
            onEmailBerubah = {},
            onKataSandiBerubah = {},
            onIsiDataContoh = {},
            onKlikDaftar = {},
            onKeMasuk = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DaftarScreenSalahPreview() {
    RonaTheme {
        DaftarScreen(
            uiState = DaftarUiState(
                email = "nama",
                kesalahanNama = "Nama panggilan belum diisi",
                kesalahanEmail = "Format email belum benar, contoh: nama@email.com",
                kesalahanKataSandi = "Kata sandi belum diisi"
            ),
            onNamaPanggilanBerubah = {},
            onEmailBerubah = {},
            onKataSandiBerubah = {},
            onIsiDataContoh = {},
            onKlikDaftar = {},
            onKeMasuk = {}
        )
    }
}