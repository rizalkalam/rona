package com.example.rona.data.model

data class Artikel(
    val id: String,
    val judul: String,
    val ringkasan: String,
    val kategori: KategoriArtikel,
    val topik: TopikArtikel,
    val target: TargetPembaca,
    val durasiMenit: Int,
    val ikon: IkonArtikel,
    val warna: WarnaArtikel,
    val bagian: List<BagianArtikel>,
    val warnaKepala: WarnaArtikel = WarnaArtikel.HIJAU,
    /** Kartu besar di halaman Edukasi. */
    val utama: Boolean = false,
    /** Tampil di daftar pendek halaman Edukasi. */
    val pilihan: Boolean = false,
    val sumber: List<String> = emptyList(),
    /** Null berarti belum disahkan, jadi ditandai sebagai isi contoh. */
    val ditinjauOleh: String? = null,
    /** Null berarti memakai catatan umum. */
    val catatan: String? = null,
    val lanjutan: Lanjutan? = null,
)

data class BagianArtikel(
    val judul: String,
    val isi: String? = null,
    val butir: List<String> = emptyList(),
    /** Judul merah, untuk "Kapan ke tenaga medis?". */
    val penting: Boolean = false,
    /** Menampilkan tombol ke panduan Rawat diri. */
    val adaPanduan: Boolean = false,
)

/** Tombol hijau di bawah artikel. */
data class Lanjutan(val teks: String, val tujuan: TujuanLanjutan)

enum class TujuanLanjutan { CEK_RISIKO, BANTUAN }

enum class KategoriArtikel { EDUKASI, RAWAT_DIRI }

enum class TargetPembaca { SEMUA, LAKI_LAKI, PEREMPUAN }

enum class TopikArtikel { PUBERTAS, HAID, KELUHAN, BANTUAN }

enum class IkonArtikel { MATAHARI, BUKU, TETES, KALENDER, HATI, PERISAI, PERINGATAN }

enum class WarnaArtikel { HIJAU, UNGU, JINGGA, MERAH }
