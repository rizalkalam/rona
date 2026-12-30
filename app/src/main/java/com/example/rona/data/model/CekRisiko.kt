package com.example.rona.data.model

enum class KelompokUsia { USIA_10_12, USIA_13_15, USIA_16_19 }

enum class UntukSiapa { LAKI_LAKI, PEREMPUAN }

/** [cf] adalah keyakinan bahwa gejalanya ada, sesuai tabel Basis aturan di Figma. */
enum class Jawaban(val cf: Double) {
    YA(1.0),
    RAGU(0.5),
    TIDAK_TAHU(0.2),
    TIDAK(0.0),
    LEWATI(0.0),
}

/** Urutannya dari paling ringan, karena dipakai untuk membandingkan. */
enum class TingkatRisiko { RENDAH, SEDANG, TINGGI, DARURAT }

/** Satu keluhan utama beserta daftar pertanyaannya. */
data class Jalur(
    val id: String,
    val nama: String,
    val keterangan: String,
    val label: String,
    val untuk: Set<UntukSiapa>,
    /** Gejala yang sudah pasti "Ya" karena pengguna memilih keluhan ini. */
    val gejalaUtama: GejalaUtama? = null,
)

data class GejalaUtama(val gejalaId: String, val ringkas: String)

data class Pertanyaan(
    val id: String,
    val gejalaId: String,
    val teks: String,
    val penjelasan: String,
    /** Versi pendek untuk bagian "Kenapa hasil ini muncul?". */
    val ringkas: String,
    val tandaBahaya: Boolean = false,
    val bolehDilewati: Boolean = false,
)

enum class TujuanTombol { LAYANAN, BANTUAN, ARTIKEL, RAWAT_DIRI, BERANDA, TELEPON_119, TELEPON_SAPA }

data class TombolHasil(val teks: String, val tujuan: TujuanTombol)

data class Kondisi(
    val id: String,
    val judul: String,
    val tingkat: TingkatRisiko,
    val penjelasan: String,
    val langkah: List<String>,
    val tandaIgd: List<String> = emptyList(),
    val tombolUtama: TombolHasil,
    val tombolKedua: TombolHasil,
    val sumber: String,
)

/** Satu baris alasan. [jawaban] kosong untuk keluhan utama. */
data class Alasan(val ringkas: String, val jawaban: Jawaban? = null)

data class KondisiTerdeteksi(
    val kondisi: Kondisi,
    /** Tingkat setelah disesuaikan dengan usia dan jawaban. */
    val tingkat: TingkatRisiko,
    val cf: Double,
    val alasan: List<Alasan>,
)

sealed interface HasilCek {
    data class Darurat(val kondisi: Kondisi) : HasilCek
    data class Terdeteksi(val daftar: List<KondisiTerdeteksi>) : HasilCek
    data object InformasiKurang : HasilCek
    data object TidakTerdeteksi : HasilCek
}
