package com.example.rona.ui.belajar

import com.example.rona.data.repository.ArtikelEdukasiContoh
import com.example.rona.data.repository.contoh.soalKuisContoh
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class KuisUiStateTest {
    private val awal = KuisUiState(daftar = soalKuisContoh, memuat = false)

    private fun KuisUiState.jawab(benar: Boolean) =
        pilih(soal?.pilihan?.first { it.benar == benar }?.id.orEmpty())

    @Test
    fun setiapSoalPunyaSatuJawabanBenar() =
        assertTrue(soalKuisContoh.all { soal -> soal.pilihan.count { it.benar } == 1 })

    @Test
    fun jawabanSesuaiTabelJurnal() = assertEquals(
        listOf(
            "Membilas bagian dalam vagina",
            "Ke IGD atau telepon 119",
            "Minum lebih banyak air",
            "Nyeri yang makin berat dan lama",
            "Lewat tes HIV",
        ),
        soalKuisContoh.map { it.jawaban?.teks }
    )

    @Test
    fun skorDihitungDariJawabanBenar() {
        var state = awal
        listOf(true, false, true, true, false).forEach { state = state.jawab(it).lanjut() }
        assertTrue(state.selesai)
        assertEquals(3, state.skor)
    }

    @Test
    fun jawabanKeduaTidakDihitung() {
        assertEquals(1, awal.jawab(true).jawab(true).skor)
        assertEquals(0, awal.jawab(false).jawab(true).skor)
    }

    @Test
    fun tidakBisaLanjutSebelumMenjawab() = assertEquals(0, awal.lanjut().indeks)

    @Test
    fun pilihanTidakDikenalDiabaikan() = assertEquals(awal, awal.pilih("z"))

    @Test
    fun mengulangMenghapusSkor() = assertEquals(awal, awal.jawab(true).lanjut().ulangi())

    @Test
    fun daftarKosongBukanSelesai() = assertFalse(KuisUiState(memuat = false).selesai)

    @Test
    fun setiapArtikelAdaDanSumberHttps() {
        val artikel = ArtikelEdukasiContoh.map { it.id }
        assertTrue(soalKuisContoh.all { it.artikelId in artikel })
        assertTrue(soalKuisContoh.all { it.sumber.url.startsWith("https://") })
    }
}
