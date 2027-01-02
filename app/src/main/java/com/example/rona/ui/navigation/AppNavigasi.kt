package com.example.rona.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.rona.R
import com.example.rona.data.model.Sesi
import com.example.rona.data.model.TujuanLanjutan
import com.example.rona.di.PenyediaRepository
import com.example.rona.ui.akun.DaftarRoute
import com.example.rona.ui.akun.DaftarViewModel
import com.example.rona.ui.akun.MasukScreen
import com.example.rona.ui.akun.MasukViewModel
import com.example.rona.ui.belajar.DetailIstilahScreen
import com.example.rona.ui.belajar.KamusScreen
import com.example.rona.ui.belajar.KamusViewModel
import com.example.rona.ui.belajar.KuisScreen
import com.example.rona.ui.belajar.KuisViewModel
import com.example.rona.ui.belajar.MitosFaktaScreen
import com.example.rona.ui.belajar.MitosFaktaViewModel
import com.example.rona.ui.beranda.BerandaScreen
import com.example.rona.ui.cek.navigasiCek
import com.example.rona.ui.component.SegeraHadir
import com.example.rona.ui.edukasi.ArtikelViewModel
import com.example.rona.ui.edukasi.DetailArtikelScreen
import com.example.rona.ui.edukasi.DetailArtikelViewModel
import com.example.rona.ui.edukasi.EdukasiScreen
import com.example.rona.ui.edukasi.SemuaTopikScreen
import com.example.rona.ui.profil.KeluarAkunScreen
import com.example.rona.ui.profil.KeluarAkunViewModel
import com.example.rona.ui.profil.ProfilScreen
import com.example.rona.ui.profil.UbahProfilScreen
import com.example.rona.ui.profil.UbahProfilViewModel
import com.example.rona.ui.rawatdiri.PanduanScreen
import com.example.rona.ui.rawatdiri.RawatDiriScreen
import com.example.rona.ui.rawatdiri.RawatDiriViewModel
import kotlinx.coroutines.launch

// Dua NavHost dipisah berdasarkan sesi, supaya tombol kembali tidak bisa balik ke layar akun
@Composable
fun AppNavigasi(masukViewModel: MasukViewModel, daftarViewModel: DaftarViewModel) {
    val siap by PenyediaRepository.akun.siap.collectAsState()
    val sesi by PenyediaRepository.akun.sesi.collectAsState()
    // Ditahan sampai sesi tersimpan terbaca, supaya layar Masuk tidak berkedip
    if (!siap) return
    val sesiAktif = sesi
    if (sesiAktif == null) NavigasiAkun(masukViewModel, daftarViewModel)
    else NavigasiUtama(sesiAktif)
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
                onKeMasuk = { navController.popBackStack(Rute.MASUK, inclusive = false) }
            )
        }
    }
}

@Composable
private fun NavigasiUtama(sesi: Sesi) {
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
                    nama = sesi.namaPanggilan,
                    onCekRisiko = { navController.buka(Rute.CEK) },
                    onRawatDiri = { navController.keTab(Tab.RAWAT_DIRI) },
                    onEdukasi = { navController.keTab(Tab.EDUKASI) },
                    onPengingat = { navController.buka(Rute.PENGINGAT) },
                    onCariLayanan = { navController.buka(Rute.LAYANAN) },
                    onBantuan = { navController.buka(Rute.BANTUAN) }
                )
            }
            composable(Rute.RAWAT_DIRI) {
                val viewModel = it.viewModel<RawatDiriViewModel>(RawatDiriViewModel.Factory)
                val uiState by viewModel.uiState.collectAsState()
                RawatDiriScreen(
                    uiState = uiState,
                    onPilihTarget = viewModel::pilihTarget,
                    onPanduan = { id -> navController.buka(Rute.panduan(id)) },
                    onArtikel = { id -> navController.buka(Rute.artikel(id)) },
                    onCekRisiko = { navController.buka(Rute.CEK) },
                    onCobaLagi = viewModel::muat
                )
            }
            composable(Rute.PANDUAN) {
                val id = it.arguments?.getString(Rute.PANDUAN_ID).orEmpty()
                val viewModel =
                    it.viewModel<DetailArtikelViewModel>(DetailArtikelViewModel.factory(id))
                val uiState by viewModel.uiState.collectAsState()
                PanduanScreen(
                    uiState = uiState,
                    onArtikel = { artikelId ->
                        navController.bukaPasangan(Rute.ARTIKEL, Rute.artikel(artikelId))
                    },
                    onDaftarPanduan = {
                        // Panduan bisa dibuka dari artikel, jadi daftarnya belum tentu di belakang
                        if (!navController.popBackStack(Rute.RAWAT_DIRI, inclusive = false)) {
                            navController.keTab(Tab.RAWAT_DIRI)
                        }
                    },
                    onCobaLagi = viewModel::muat,
                    onKembali = { navController.popBackStack() }
                )
            }
            composable(Rute.EDUKASI) {
                val viewModel = it.viewModel<ArtikelViewModel>(ArtikelViewModel.Factory)
                val uiState by viewModel.uiState.collectAsState()
                EdukasiScreen(
                    uiState = uiState,
                    onCari = viewModel::cari,
                    onPilihTarget = viewModel::pilihTarget,
                    onArtikel = { id -> navController.buka(Rute.artikel(id)) },
                    onLihatSemua = { navController.buka(Rute.SEMUA_TOPIK) },
                    onMitos = { navController.buka(Rute.MITOS_FAKTA) },
                    onKuis = { navController.buka(Rute.KUIS) },
                    onKamus = { navController.buka(Rute.KAMUS) },
                    onCobaLagi = viewModel::muat
                )
            }
            composable(Rute.SEMUA_TOPIK) {
                val viewModel = it.viewModel<ArtikelViewModel>(ArtikelViewModel.Factory)
                val uiState by viewModel.uiState.collectAsState()
                SemuaTopikScreen(
                    uiState = uiState,
                    onCari = viewModel::cari,
                    onArtikel = { id -> navController.buka(Rute.artikel(id)) },
                    onCobaLagi = viewModel::muat,
                    onKembali = { navController.popBackStack() }
                )
            }
            composable(Rute.ARTIKEL) {
                val id = it.arguments?.getString(Rute.ARTIKEL_ID).orEmpty()
                val viewModel =
                    it.viewModel<DetailArtikelViewModel>(DetailArtikelViewModel.factory(id))
                val uiState by viewModel.uiState.collectAsState()
                DetailArtikelScreen(
                    uiState = uiState,
                    onPanduan = { panduanId ->
                        navController.bukaPasangan(Rute.PANDUAN, Rute.panduan(panduanId))
                    },
                    onLanjutan = { tujuan ->
                        navController.buka(
                            when (tujuan) {
                                TujuanLanjutan.CEK_RISIKO -> Rute.CEK_USIA
                                TujuanLanjutan.BANTUAN -> Rute.BANTUAN
                            }
                        )
                    },
                    onCobaLagi = viewModel::muat,
                    onKembali = { navController.popBackStack() }
                )
            }
            composable(Rute.MITOS_FAKTA) {
                val viewModel = it.viewModel<MitosFaktaViewModel>(MitosFaktaViewModel.Factory)
                val uiState by viewModel.uiState.collectAsState()
                MitosFaktaScreen(
                    uiState = uiState,
                    onTebak = viewModel::tebak,
                    onLanjut = viewModel::lanjut,
                    onUlangi = viewModel::ulangi,
                    onArtikel = { id -> navController.buka(Rute.artikel(id)) },
                    onKuis = { navController.buka(Rute.KUIS) },
                    onCobaLagi = viewModel::muat,
                    onKembali = { navController.popBackStack() }
                )
            }
            composable(Rute.KUIS) {
                val viewModel = it.viewModel<KuisViewModel>(KuisViewModel.Factory)
                val uiState by viewModel.uiState.collectAsState()
                KuisScreen(
                    uiState = uiState,
                    onPilih = viewModel::pilih,
                    onLanjut = viewModel::lanjut,
                    onUlangi = viewModel::ulangi,
                    onArtikel = { id -> navController.buka(Rute.artikel(id)) },
                    // Kuis bisa dibuka dari Mitos atau fakta, jadi Edukasi belum tentu tepat di belakang
                    onEdukasi = { navController.popBackStack(Rute.EDUKASI, inclusive = false) },
                    onCobaLagi = viewModel::muat,
                    onKembali = { navController.popBackStack() }
                )
            }
            composable(Rute.KAMUS) {
                val viewModel = it.viewModel<KamusViewModel>(KamusViewModel.Factory)
                val uiState by viewModel.uiState.collectAsState()
                KamusScreen(
                    uiState = uiState,
                    onCari = viewModel::cari,
                    onIstilah = { id -> navController.buka(Rute.istilah(id)) },
                    onCobaLagi = viewModel::muat,
                    onKembali = { navController.popBackStack() }
                )
            }
            composable(Rute.ISTILAH) {
                val viewModel = it.viewModel<KamusViewModel>(KamusViewModel.Factory)
                val uiState by viewModel.uiState.collectAsState()
                DetailIstilahScreen(
                    uiState = uiState,
                    istilahId = it.arguments?.getString(Rute.ISTILAH_ID).orEmpty(),
                    onArtikel = { id -> navController.buka(Rute.artikel(id)) },
                    onCobaLagi = viewModel::muat,
                    onKembali = { navController.popBackStack() }
                )
            }
            composable(Rute.PROFIL) {
                ProfilScreen(
                    nama = sesi.namaPanggilan,
                    email = sesi.email,
                    onUbah = { navController.buka(Rute.UBAH_PROFIL) },
                    onPrivasi = { navController.buka(Rute.PRIVASI) },
                    onCariLayanan = { navController.buka(Rute.LAYANAN) },
                    onBantuan = { navController.buka(Rute.BANTUAN) },
                    onKeluar = { navController.buka(Rute.KELUAR_AKUN) }
                )
            }
            composable(Rute.UBAH_PROFIL) {
                val viewModel = it.viewModel<UbahProfilViewModel>(UbahProfilViewModel.Factory)
                val uiState by viewModel.uiState.collectAsState()
                LaunchedEffect(uiState.tersimpan) {
                    if (uiState.tersimpan) navController.popBackStack(Rute.PROFIL, inclusive = false)
                }
                UbahProfilScreen(
                    uiState = uiState,
                    onUbahNama = viewModel::ubahNama,
                    onSimpan = viewModel::simpan,
                    onKembali = { navController.popBackStack(Rute.PROFIL, inclusive = false) }
                )
            }
            composable(Rute.KELUAR_AKUN) {
                val viewModel = it.viewModel<KeluarAkunViewModel>(KeluarAkunViewModel.Factory)
                val memuat by viewModel.memuat.collectAsState()
                KeluarAkunScreen(
                    memuat = memuat,
                    onKeluar = viewModel::keluar,
                    onKembali = { navController.popBackStack(Rute.PROFIL, inclusive = false) }
                )
            }
            composable(Rute.PRIVASI) {
                SegeraHadir(
                    judul = stringResource(R.string.profil_privasi),
                    onKembali = { navController.popBackStack() }
                )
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

// ViewModel mengikuti umur layarnya, jadi hilang saat layar ditutup
@Composable
private inline fun <reified VM : ViewModel> NavBackStackEntry.viewModel(
    factory: ViewModelProvider.Factory,
): VM = remember(this) { ViewModelProvider(this, factory)[VM::class.java] }

// launchSingleTop: ketukan ganda tidak membuka layar yang sama dua kali
private fun NavHostController.buka(rute: String) = navigate(rute) { launchSingleTop = true }

// Artikel dan panduan saling menautkan. Kalau pasangannya tepat di belakang, cukup kembali
// supaya tumpukan layar tidak terus bertambah
private fun NavHostController.bukaPasangan(pola: String, rute: String) {
    if (previousBackStackEntry?.destination?.route == pola) popBackStack() else buka(rute)
}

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
