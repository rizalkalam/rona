package com.example.rona.ui.cek

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.example.rona.data.model.TujuanTombol
import com.example.rona.data.model.UntukSiapa
import com.example.rona.ui.navigation.Rute

/** Semua layar cek risiko. Berada di satu graph supaya berbagi [CekRisikoViewModel]. */
fun NavGraphBuilder.navigasiCek(navController: NavHostController) {
    fun buka(rute: String) = navController.navigate(rute) { launchSingleTop = true }
    fun kembali() {
        navController.popBackStack()
    }

    navigation(startDestination = Rute.CEK_USIA, route = Rute.CEK) {
        composable(Rute.CEK_USIA) { entri ->
            val viewModel = cekViewModel(navController, entri)
            PilihUsiaScreen(
                onPilih = {
                    viewModel.pilihUsia(it)
                    buka(Rute.CEK_JALUR)
                },
                onDiLuarRentang = {
                    viewModel.lewatiCek()
                    buka(Rute.CEK_HASIL)
                },
                onBantuan = { buka(Rute.BANTUAN) },
                onKembali = ::kembali
            )
        }
        composable(Rute.CEK_JALUR) { entri ->
            val viewModel = cekViewModel(navController, entri)
            val uiState by viewModel.uiState.collectAsState()
            UlangJikaKosong(uiState.usia == null, Rute.CEK_JALUR, navController)
            PilihJalurScreen(
                usia = uiState.usia,
                onPilih = { buka(Rute.cekKeluhan(it.name)) },
                onTidakYakin = {
                    viewModel.lewatiCek()
                    buka(Rute.CEK_HASIL)
                },
                onKembali = ::kembali
            )
        }
        composable(Rute.CEK_KELUHAN) { entri ->
            val viewModel = cekViewModel(navController, entri)
            val uiState by viewModel.uiState.collectAsState()
            val untuk = UntukSiapa.entries
                .firstOrNull { it.name == entri.arguments?.getString(Rute.ARG_UNTUK) }
                ?: UntukSiapa.PEREMPUAN
            UlangJikaKosong(uiState.usia == null, Rute.CEK_KELUHAN, navController)
            LaunchedEffect(untuk) { viewModel.muatKeluhan(untuk) }
            val sesuai = uiState.untuk == untuk
            PilihKeluhanScreen(
                untuk = untuk,
                daftar = if (sesuai) uiState.daftarJalur else emptyList(),
                memuat = uiState.memuat || !sesuai,
                gagal = uiState.gagal,
                onPilih = {
                    viewModel.pilihKeluhan(it)
                    buka(Rute.CEK_PERTANYAAN)
                },
                onCobaLagi = { viewModel.muatKeluhan(untuk) },
                onKembali = ::kembali
            )
        }
        composable(Rute.CEK_PERTANYAAN) { entri ->
            val viewModel = cekViewModel(navController, entri)
            val uiState by viewModel.uiState.collectAsState()
            UlangJikaKosong(uiState.jalur == null, Rute.CEK_PERTANYAAN, navController)
            LaunchedEffect(uiState.hasil) {
                if (uiState.hasil != null) {
                    // Pertanyaan dilepas dari tumpukan, jadi kembali dari hasil menuju pilih keluhan
                    navController.navigate(Rute.CEK_HASIL) {
                        popUpTo(Rute.CEK_PERTANYAAN) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
            BackHandler(enabled = uiState.indeks > 0) { viewModel.kembali() }
            PertanyaanScreen(
                uiState = uiState,
                onJawab = viewModel::jawab,
                onBantuan = { buka(Rute.BANTUAN) },
                onCobaLagi = viewModel::muatPertanyaan,
                onKembali = { if (!viewModel.kembali()) kembali() }
            )
        }
        composable(Rute.CEK_HASIL) { entri ->
            val viewModel = cekViewModel(navController, entri)
            val uiState by viewModel.uiState.collectAsState()
            val konteks = LocalContext.current
            UlangJikaKosong(uiState.hasil == null, Rute.CEK_HASIL, navController)
            uiState.hasil?.let { hasil ->
                HasilScreen(
                    hasil = hasil,
                    sarankanCekKeluhan = uiState.sarankanCekKeluhan,
                    onTombol = { tujuan ->
                        when (tujuan) {
                            TujuanTombol.LAYANAN -> buka(Rute.LAYANAN)
                            TujuanTombol.BANTUAN -> buka(Rute.BANTUAN)
                            // Nanti diarahkan ke artikelnya setelah layar Edukasi siap
                            TujuanTombol.ARTIKEL -> buka(Rute.EDUKASI)
                            TujuanTombol.RAWAT_DIRI -> buka(Rute.RAWAT_DIRI)
                            TujuanTombol.BERANDA ->
                                navController.popBackStack(Rute.BERANDA, inclusive = false)
                            TujuanTombol.TELEPON_119 ->
                                if (!konteks.bukaTelepon("119")) buka(Rute.BANTUAN)
                            TujuanTombol.TELEPON_SAPA ->
                                if (!konteks.bukaTelepon("129")) buka(Rute.BANTUAN)
                        }
                    },
                    onCekKeluhan = ::kembali,
                    onKembali = ::kembali
                )
            }
        }
    }
}

@Composable
private fun cekViewModel(
    navController: NavHostController,
    entri: NavBackStackEntry,
): CekRisikoViewModel = remember(entri) {
    ViewModelProvider(
        navController.getBackStackEntry(Rute.CEK), CekRisikoViewModel.Factory
    )[CekRisikoViewModel::class.java]
}

/** Jawaban hanya di memori. Kalau Android menutup aplikasi di latar, cek diulang dari awal. */
@Composable
private fun UlangJikaKosong(kosong: Boolean, rute: String, navController: NavHostController) {
    LaunchedEffect(kosong) {
        if (kosong && navController.currentDestination?.route == rute) {
            navController.popBackStack(Rute.CEK_USIA, inclusive = false)
        }
    }
}

/** Membuka aplikasi telepon dengan nomor terisi, jadi tidak butuh izin panggilan. */
private fun Context.bukaTelepon(nomor: String): Boolean = try {
    startActivity(Intent(Intent.ACTION_DIAL, "tel:$nomor".toUri()))
    true
} catch (_: ActivityNotFoundException) {
    false
}
