package com.example.rona.data.model

/** Jurnal yang mendasari satu kartu atau soal. */
data class Sumber(val id: String, val sitasi: String, val url: String)

data class KartuMitos(
    val id: String,
    val pernyataan: String,
    /** False berarti mitos. */
    val fakta: Boolean,
    val penjelasan: String,
    val sumber: Sumber,
    val artikelId: String? = null,
)

data class SoalKuis(
    val id: String,
    val pertanyaan: String,
    val pilihan: List<PilihanKuis>,
    val penjelasan: String,
    val sumber: Sumber,
    val artikelId: String? = null,
) {
    val jawaban: PilihanKuis? get() = pilihan.find { it.benar }
}

/** Setiap soal punya tepat satu pilihan yang benar. */
data class PilihanKuis(val id: String, val teks: String, val benar: Boolean = false)

data class Istilah(
    val id: String,
    val nama: String,
    val penjelasan: String,
    val artikelId: String? = null,
)
