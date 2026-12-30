package com.example.rona.data.pakar

import com.example.rona.data.model.Jawaban
import com.example.rona.data.model.KelompokUsia

/** Jawaban pengguna. Kuncinya id gejala. */
typealias Fakta = Map<String, Jawaban>

/** [harus] hanya YA atau TIDAK. */
data class Syarat(val gejalaId: String, val harus: Jawaban = Jawaban.YA) {
    init {
        require(harus == Jawaban.YA || harus == Jawaban.TIDAK)
    }

    // Syarat "Tidak" hanya terpenuhi oleh jawaban "Tidak". Ragu, tidak tahu, dan lewati
    // tidak boleh dianggap "Tidak", supaya hasil "kemungkinan normal" tidak muncul keliru.
    fun cf(fakta: Fakta): Double {
        val jawaban = fakta[gejalaId] ?: return 0.0
        return if (harus == Jawaban.YA) jawaban.cf
        else if (jawaban == Jawaban.TIDAK) 1.0 else 0.0
    }
}

/** Satu grup terpenuhi kalau salah satu syaratnya terpenuhi (ATAU). */
data class Grup(val syarat: List<Syarat>) {
    fun cf(fakta: Fakta): Double = syarat.maxOf { it.cf(fakta) }
}

data class Penguat(val grup: Grup, val cf: Double)

sealed class AturanPakar(
    val id: String,
    val jalurId: Set<String>,
    val kondisiId: String,
    /** Antar-grup digabung dengan DAN. */
    val premis: List<Grup>,
) {
    abstract fun hitungCf(fakta: Fakta): Double

    // Beberapa premis: ambil nilai terkecil
    protected fun cfPremis(fakta: Fakta): Double = premis.minOf { it.cf(fakta) }
}

/** Tanda bahaya hanya terpenuhi oleh jawaban pasti, bukan ragu-ragu. */
class AturanBahaya(
    id: String,
    jalurId: Set<String>,
    kondisiId: String,
    premis: List<Grup>,
) : AturanPakar(id, jalurId, kondisiId, premis) {
    override fun hitungCf(fakta: Fakta): Double = if (cfPremis(fakta) >= 1.0) 1.0 else 0.0
}

class AturanDiagnosis(
    id: String,
    jalurId: Set<String>,
    kondisiId: String,
    premis: List<Grup>,
    val cfPakar: Double,
    val penguat: Penguat? = null,
    /** Tingkat naik satu kalau usia pengguna ada di sini. */
    val usiaNaikTingkat: Set<KelompokUsia> = emptySet(),
    /** Tingkat naik satu kalau gejala ini dijawab "Ya". */
    val gejalaNaikTingkat: Set<String> = emptySet(),
) : AturanPakar(id, jalurId, kondisiId, premis) {

    override fun hitungCf(fakta: Fakta): Double {
        val dasar = cfPakar * cfPremis(fakta)
        if (dasar == 0.0 || penguat == null) return dasar
        return gabungkanCf(dasar, penguat.cf * penguat.grup.cf(fakta))
    }

    fun naikTingkat(usia: KelompokUsia, fakta: Fakta): Boolean =
        usia in usiaNaikTingkat || gejalaNaikTingkat.any { fakta[it] == Jawaban.YA }

    /** Syarat yang ikut menghasilkan kondisi ini, untuk ditampilkan sebagai alasan. */
    fun syaratTerpakai(fakta: Fakta): List<Syarat> =
        (premis + listOfNotNull(penguat?.grup))
            .flatMap { it.syarat }
            .filter { it.cf(fakta) > 0.0 }
            .distinctBy { it.gejalaId }
}

fun gabungkanCf(cf1: Double, cf2: Double): Double = cf1 + cf2 * (1 - cf1)
