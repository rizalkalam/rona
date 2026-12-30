package com.example.rona.data.pakar

import com.example.rona.data.model.HasilCek
import com.example.rona.data.model.Jawaban
import com.example.rona.data.model.Jawaban.LEWATI
import com.example.rona.data.model.Jawaban.RAGU
import com.example.rona.data.model.Jawaban.TIDAK
import com.example.rona.data.model.Jawaban.TIDAK_TAHU
import com.example.rona.data.model.Jawaban.YA
import com.example.rona.data.model.KelompokUsia
import com.example.rona.data.model.KelompokUsia.USIA_13_15
import com.example.rona.data.model.KelompokUsia.USIA_16_19
import com.example.rona.data.model.TingkatRisiko
import com.example.rona.data.model.UntukSiapa
import com.example.rona.data.repository.FakeBasisPengetahuanRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MesinInferensiTest {
    private val repository = FakeBasisPengetahuanRepository()
    private val semuaJalur = runBlocking {
        UntukSiapa.entries.flatMap { repository.ambilJalur(it) }.distinctBy { it.id }
    }

    private fun mesin(jalurId: String): MesinInferensi = runBlocking {
        MesinInferensi(
            semuaJalur.first { it.id == jalurId },
            repository.ambilPertanyaan(jalurId),
            repository.ambilAturan(),
            repository.ambilKondisi()
        )
    }

    /** Jawaban ditulis urut Q1, Q2, dan seterusnya. */
    private fun fakta(jalurId: String, vararg jawaban: Jawaban): Fakta = runBlocking {
        val pertanyaan = repository.ambilPertanyaan(jalurId)
        assertEquals(pertanyaan.size, jawaban.size)
        pertanyaan.map { it.gejalaId }.zip(jawaban.toList()).toMap()
    }

    private fun cek(
        jalurId: String,
        vararg jawaban: Jawaban,
        usia: KelompokUsia = USIA_16_19,
    ): HasilCek = mesin(jalurId).simpulkan(fakta(jalurId, *jawaban), usia)

    private fun HasilCek.daftar() = (this as HasilCek.Terdeteksi).daftar

    @Test
    fun penggabunganCfSesuaiContohFigma() {
        assertEquals(0.82, gabungkanCf(0.70, 0.40), 0.0001)
    }

    @Test
    fun tandaBahayaLangsungMenghentikanKuesioner() {
        assertEquals("darurat_umum", mesin("L1").periksaBahaya(mapOf("bahaya_umum" to YA))?.id)
        assertEquals("torsio_testis", mesin("L3").periksaBahaya(mapOf("zakar_mual" to YA))?.id)
    }

    @Test
    fun raguPadaTandaBahayaTidakMenghentikanKuesioner() {
        assertNull(mesin("L1").periksaBahaya(mapOf("bahaya_umum" to RAGU)))
    }

    @Test
    fun pppButuhPaparanDanKurangDari72Jam() {
        val mesin = mesin("S2")
        assertNull(mesin.periksaBahaya(mapOf("paparan" to YA)))
        assertNull(mesin.periksaBahaya(mapOf("paparan" to TIDAK, "kurang_72_jam" to YA)))
        assertEquals(
            "ppp_hiv",
            mesin.periksaBahaya(mapOf("paparan" to YA, "kurang_72_jam" to YA))?.id
        )
    }

    @Test
    fun paparanLebihDari72JamPerluTes() {
        val hasil = cek("S2", TIDAK, YA, TIDAK, TIDAK, TIDAK).daftar().single()
        assertEquals("perlu_tes_ims", hasil.kondisi.id)
    }

    @Test
    fun iskLakiLakiSelaluTinggi() {
        val hasil = cek("L1", TIDAK, YA, YA, TIDAK, TIDAK, TIDAK, TIDAK).daftar().single()
        assertEquals("isk_laki", hasil.kondisi.id)
        assertEquals(TingkatRisiko.TINGGI, hasil.tingkat)
        assertEquals(0.7, hasil.cf, 0.0001)
        // Keluhan utama, Q2, dan Q3
        assertEquals(3, hasil.alasan.size)
        assertNull(hasil.alasan.first().jawaban)
    }

    @Test
    fun iskPerempuanNaikTingkatKarenaUsiaAtauBerulang() {
        val biasa = arrayOf(TIDAK, YA, YA, TIDAK, TIDAK, TIDAK, TIDAK)
        val berulang = arrayOf(TIDAK, YA, YA, TIDAK, TIDAK, YA, TIDAK)
        assertEquals(TingkatRisiko.SEDANG, cek("P2", *biasa).daftar().single().tingkat)
        assertEquals(
            TingkatRisiko.TINGGI, cek("P2", *biasa, usia = USIA_13_15).daftar().single().tingkat
        )
        assertEquals(TingkatRisiko.TINGGI, cek("P2", *berulang).daftar().single().tingkat)
    }

    @Test
    fun penguatMenaikkanCf() {
        val tanpa = cek("L2", TIDAK, YA, YA, TIDAK, TIDAK, LEWATI).daftar().single()
        val dengan = cek("L2", TIDAK, YA, YA, TIDAK, TIDAK, YA).daftar().single()
        assertEquals("ims_bakteri_laki", tanpa.kondisi.id)
        assertEquals(0.6, tanpa.cf, 0.0001)
        assertEquals(0.76, dengan.cf, 0.0001)
    }

    @Test
    fun beberapaKondisiDiurutkanDariTingkatTertinggi() {
        val hasil = cek("P4", TIDAK, TIDAK, TIDAK, TIDAK, YA, YA, TIDAK, TIDAK).daftar()
        assertEquals(listOf("haid_banyak", "anemia"), hasil.map { it.kondisi.id })
    }

    @Test
    fun hasilNormalTidakMunculKalauAdaJawabanTidakPasti() {
        val pasti = cek("P1", TIDAK, YA, TIDAK, TIDAK, TIDAK, TIDAK, TIDAK).daftar().single()
        assertEquals("keputihan_normal", pasti.kondisi.id)
        assertEquals(
            HasilCek.InformasiKurang,
            cek("P1", TIDAK, YA, TIDAK, TIDAK, TIDAK, TIDAK_TAHU, TIDAK)
        )
    }

    @Test
    fun semuaTidakBerartiTidakTerdeteksi() {
        // Layar 19, bukan "Kemungkinan sifilis" seperti di tautan prototipe Figma
        val tidak = Array(6) { TIDAK }
        assertEquals(HasilCek.TidakTerdeteksi, cek("S1", *tidak))
    }

    @Test
    fun jawabanTidakPastiBerartiInformasiKurang() {
        assertEquals(
            HasilCek.InformasiKurang, cek("S1", TIDAK, TIDAK, TIDAK, TIDAK, TIDAK, LEWATI)
        )
        assertEquals(
            HasilCek.InformasiKurang, cek("S1", RAGU, TIDAK, TIDAK, TIDAK, TIDAK, TIDAK)
        )
    }

    @Test
    fun setiapJalurPunyaPertanyaanDanSetiapAturanPunyaKondisi() = runBlocking {
        val kondisi = repository.ambilKondisi().map { it.id }
        assertEquals(10, semuaJalur.size)
        assertEquals(32, repository.ambilAturan().size)
        assertEquals(kondisi.size, kondisi.toSet().size)
        repository.ambilAturan().forEach { aturan ->
            assertTrue(aturan.id, aturan.kondisiId in kondisi)
            aturan.jalurId.forEach { id -> assertNotNull(semuaJalur.find { it.id == id }) }
        }
        semuaJalur.forEach { assertTrue(it.id, repository.ambilPertanyaan(it.id).size >= 5) }
    }

    @Test
    fun setiapAturanBisaTercapaiDiJalurnya() = runBlocking {
        repository.ambilAturan().forEach { aturan ->
            aturan.jalurId.forEach { id ->
                val jalur = semuaJalur.first { it.id == id }
                val gejala = repository.ambilPertanyaan(id).map { it.gejalaId } +
                    listOfNotNull(jalur.gejalaUtama?.gejalaId)
                aturan.premis.forEach { grup ->
                    assertTrue(
                        "${aturan.id} di $id", grup.syarat.any { it.gejalaId in gejala }
                    )
                }
            }
        }
    }
}
