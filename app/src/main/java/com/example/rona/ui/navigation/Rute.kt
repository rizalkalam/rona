package com.example.rona.ui.navigation

// Nama rute mengikuti tabel 7.5 di docs/referensi/DESAIN-SISTEM-rona.md
object Rute {
    const val MASUK = "masuk"
    const val DAFTAR = "daftar"
    const val BERANDA = "beranda"
    const val RAWAT_DIRI = "rawat-diri"
    const val EDUKASI = "edukasi"
    const val PROFIL = "profil"
    const val PENGINGAT = "pengingat"
    const val LAYANAN = "layanan"
    const val CEK = "cek"
    const val CEK_USIA = "cek/usia"
    const val CEK_JALUR = "cek/jalur"
    const val ARG_UNTUK = "untuk"
    const val CEK_KELUHAN = "cek/keluhan/{$ARG_UNTUK}"
    const val CEK_PERTANYAAN = "cek/pertanyaan"
    const val CEK_HASIL = "cek/hasil"
    const val BANTUAN = "bantuan"

    fun cekKeluhan(untuk: String) = "cek/keluhan/$untuk"
}
