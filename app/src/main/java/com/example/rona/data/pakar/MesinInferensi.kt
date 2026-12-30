package com.example.rona.data.pakar

import com.example.rona.data.model.Alasan
import com.example.rona.data.model.HasilCek
import com.example.rona.data.model.Jalur
import com.example.rona.data.model.Jawaban
import com.example.rona.data.model.KelompokUsia
import com.example.rona.data.model.Kondisi
import com.example.rona.data.model.KondisiTerdeteksi
import com.example.rona.data.model.Pertanyaan
import com.example.rona.data.model.TingkatRisiko

/** Forward chaining dan Certainty Factor untuk satu jalur keluhan. */
class MesinInferensi(
    private val jalur: Jalur,
    private val pertanyaan: List<Pertanyaan>,
    aturan: List<AturanPakar>,
    kondisi: List<Kondisi>,
) {
    private val aturanJalur = aturan.filter { jalur.id in it.jalurId }
    private val kondisiById = kondisi.associateBy { it.id }

    /** Dipanggil setiap ada jawaban baru. Tidak null berarti kuesioner harus berhenti. */
    fun periksaBahaya(jawaban: Fakta): Kondisi? {
        val fakta = lengkapi(jawaban)
        return aturanJalur.filterIsInstance<AturanBahaya>()
            .firstOrNull { it.hitungCf(fakta) >= 1.0 }
            ?.let { kondisiById.getValue(it.kondisiId) }
    }

    fun simpulkan(jawaban: Fakta, usia: KelompokUsia): HasilCek {
        periksaBahaya(jawaban)?.let { return HasilCek.Darurat(it) }

        val fakta = lengkapi(jawaban)
        val terdeteksi = aturanJalur.filterIsInstance<AturanDiagnosis>()
            .filter { it.hitungCf(fakta) > 0.0 }
            .groupBy { it.kondisiId }
            .map { (kondisiId, aturan) -> gabungkan(kondisiId, aturan, fakta, usia) }
            .filter { it.cf >= BATAS_CF }
            .sortedWith(
                compareByDescending<KondisiTerdeteksi> { it.tingkat }.thenByDescending { it.cf }
            )

        return when {
            terdeteksi.isNotEmpty() -> HasilCek.Terdeteksi(terdeteksi)
            pertanyaan.all { jawaban[it.gejalaId] == Jawaban.TIDAK } -> HasilCek.TidakTerdeteksi
            else -> HasilCek.InformasiKurang
        }
    }

    private fun gabungkan(
        kondisiId: String,
        aturan: List<AturanDiagnosis>,
        fakta: Fakta,
        usia: KelompokUsia,
    ): KondisiTerdeteksi {
        val kondisi = kondisiById.getValue(kondisiId)
        val naik = aturan.any { it.naikTingkat(usia, fakta) }
        return KondisiTerdeteksi(
            kondisi = kondisi,
            tingkat = if (naik) naikkan(kondisi.tingkat) else kondisi.tingkat,
            cf = aturan.map { it.hitungCf(fakta) }.reduce(::gabungkanCf),
            alasan = aturan.flatMap { it.syaratTerpakai(fakta) }
                .distinctBy { it.gejalaId }
                .mapNotNull { alasan(it.gejalaId, fakta) }
        )
    }

    private fun alasan(gejalaId: String, fakta: Fakta): Alasan? {
        val utama = jalur.gejalaUtama
        if (utama?.gejalaId == gejalaId) return Alasan(utama.ringkas)
        val asal = pertanyaan.firstOrNull { it.gejalaId == gejalaId } ?: return null
        return Alasan(asal.ringkas, fakta[gejalaId])
    }

    private fun lengkapi(jawaban: Fakta): Fakta =
        jalur.gejalaUtama?.let { jawaban + (it.gejalaId to Jawaban.YA) } ?: jawaban

    // Darurat hanya berasal dari tanda bahaya, jadi penyesuaian berhenti di Tinggi
    private fun naikkan(tingkat: TingkatRisiko): TingkatRisiko = when (tingkat) {
        TingkatRisiko.RENDAH -> TingkatRisiko.SEDANG
        TingkatRisiko.SEDANG, TingkatRisiko.TINGGI -> TingkatRisiko.TINGGI
        TingkatRisiko.DARURAT -> TingkatRisiko.DARURAT
    }

    companion object {
        // Toleransi kecil supaya pembulatan Double tidak menggugurkan nilai tepat 0,5
        const val BATAS_CF = 0.5 - 1e-9
    }
}
