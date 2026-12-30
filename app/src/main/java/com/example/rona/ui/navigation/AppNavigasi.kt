package com.example.rona.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.rona.R
import com.example.rona.di.PenyediaRepository
import com.example.rona.ui.akun.DaftarRoute
import com.example.rona.ui.akun.DaftarViewModel
import com.example.rona.ui.akun.MasukScreen
import com.example.rona.ui.akun.MasukViewModel
import com.example.rona.ui.beranda.BerandaScreen
import com.example.rona.ui.cek.navigasiCek
import com.example.rona.ui.component.SegeraHadir

// Dua NavHost dipisah berdasarkan sesi, supaya tombol kembali tidak bisa balik ke layar akun
@Composable
fun AppNavigasi(masukViewModel: MasukViewModel, daftarViewModel: DaftarViewModel) {
    val sesi by PenyediaRepository.akun.sesi.collectAsState()
    val sesiAktif = sesi
    if (sesiAktif == null) NavigasiAkun(masukViewModel, daftarViewModel)
    else NavigasiUtama(nama = sesiAktif.namaPanggilan)
}

@Composable
private fun NavigasiAkun(masukViewModel: MasukViewModel, daftarViewModel: DaftarViewModel) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = Rute.MASUK) {
        composable(Rute.MASUK) {
            val uiState by masukViewModel.uiState.collectAsState()
            MasukScreen(
                uiState = uiState,
                onUbahEmail = masukViewModel::ubahEmail,
                onUbahKataSandi = masukViewModel::ubahKataSandi,
                onMasuk = masukViewModel::masuk,
                onDaftar = { navController.navigate(Rute.DAFTAR) { launchSingleTop = true } }
            )
        }
        composable(Rute.DAFTAR) {
            DaftarRoute(
                viewModel = daftarViewModel,
                // Layar berpindah sendiri karena sesi sudah terisi
                onDaftarBerhasil = {},
                onKeMasuk = { navController.popBackStack(Rute.MASUK, inclusive = false) }
            )
        }
    }
}

@Composable
private fun NavigasiUtama(nama: String) {
    val navController = rememberNavController()
    val entri by navController.currentBackStackEntryAsState()
    val rute = entri?.destination?.route ?: Rute.BERANDA
    val tabAktif = Tab.entries.firstOrNull { it.rute == rute }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            // Navigasi bawah hanya ada di empat layar tab
            if (tabAktif != null) {
                NavigasiBawah(terpilih = tabAktif, onPilih = { navController.keTab(it) })
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Rute.BERANDA,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Rute.BERANDA) {
                BerandaScreen(
                    nama = nama,
                    onCekRisiko = { navController.buka(Rute.CEK) },
                    onRawatDiri = { navController.keTab(Tab.RAWAT_DIRI) },
                    onEdukasi = { navController.keTab(Tab.EDUKASI) },
                    onPengingat = { navController.buka(Rute.PENGINGAT) },
                    onCariLayanan = { navController.buka(Rute.LAYANAN) },
                    onBantuan = { navController.buka(Rute.BANTUAN) }
                )
            }
            composable(Rute.RAWAT_DIRI) {
                SegeraHadir(judul = stringResource(R.string.tab_rawat_diri))
            }
            composable(Rute.EDUKASI) {
                SegeraHadir(judul = stringResource(R.string.tab_edukasi))
            }
            composable(Rute.PROFIL) {
                SegeraHadir(judul = stringResource(R.string.tab_profil))
            }
            composable(Rute.PENGINGAT) {
                SegeraHadir(
                    judul = stringResource(R.string.pengingat_judul),
                    onKembali = { navController.popBackStack() }
                )
            }
            composable(Rute.LAYANAN) {
                SegeraHadir(
                    judul = stringResource(R.string.beranda_layanan),
                    onKembali = { navController.popBackStack() }
                )
            }
            navigasiCek(navController)
            composable(Rute.BANTUAN) {
                // Nomor darurat tetap tampil walau layarnya belum dibuat
                SegeraHadir(
                    judul = stringResource(R.string.bantuan_judul),
                    keterangan = stringResource(R.string.beranda_bantuan_ket),
                    onKembali = { navController.popBackStack() }
                )
            }
        }
    }
}

// launchSingleTop: ketukan ganda tidak membuka layar yang sama dua kali
private fun NavHostController.buka(rute: String) = navigate(rute) { launchSingleTop = true }

private fun NavHostController.keTab(tab: Tab) {
    // Beranda selalu ada di dasar tumpukan. Kalau dibuka dengan restoreState, layar yang baru
    // ditutup ikut dipulihkan, misalnya Edukasi yang dibuka dari hasil cek
    if (tab == Tab.BERANDA) {
        popBackStack(Rute.BERANDA, inclusive = false)
        return
    }
    navigate(tab.rute) {
        popUpTo(Rute.BERANDA) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
