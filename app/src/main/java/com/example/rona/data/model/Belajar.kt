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
