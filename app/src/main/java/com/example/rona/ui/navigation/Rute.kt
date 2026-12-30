package com.example.rona.ui.navigation

// Nama rute mengikuti tabel 7.5 di docs/referensi/DESAIN-SISTEM-rona.md
object Rute {
    const val MASUK = "masuk"
    const val DAFTAR = "daftar"
    const val BERANDA = "beranda"
    const val RAWAT_DIRI = "rawat-diri"
    const val EDUKASI = "edukasi"
    const val SEMUA_TOPIK = "edukasi/semua"
    const val MITOS_FAKTA = "edukasi/mitos-fakta"
    const val KUIS = "edukasi/kuis"
    const val KAMUS = "edukasi/kamus"
    const val ARTIKEL_ID = "artikelId"
    const val ARTIKEL = "artikel/{$ARTIKEL_ID}"
    const val PROFIL = "profil"
    const val PENGINGAT = "pengingat"
    const val LAYANAN = "layanan"
    const val CEK_USIA = "cek/usia"
    const val BANTUAN = "bantuan"

    fun artikel(id: String) = "artikel/$id"
}
