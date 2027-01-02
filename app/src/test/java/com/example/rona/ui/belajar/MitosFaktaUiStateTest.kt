package com.example.rona.ui.belajar

import com.example.rona.data.repository.ArtikelEdukasiContoh
import com.example.rona.data.repository.contoh.kartuMitosContoh
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MitosFaktaUiStateTest {
    private val awal = MitosFaktaUiState(daftar = kartuMitosContoh, memuat = false)

    @Test
    fun jawabanSesuaiTabelJurnal() =
        assertEquals(listOf(false, false, true, false, true), kartuMitosContoh.map { it.fakta })

    @Test
    fun tebakanDibandingkanDenganJawaban() {
        assertTrue(awal.tebak(false).tepat)
        assertFalse(awal.tebak(true).tepat)
        assertFalse(awal.tepat)
    }

    @Test
    fun tebakanTidakBisaDiganti() = assertEquals(true, awal.tebak(true).tebak(false).tebakan)

    @Test
    fun tidakBisaLanjutSebelumMenebak() = assertEquals(0, awal.lanjut().indeks)

    @Test
    fun selesaiSetelahKartuTerakhirLaluBisaDiulang() {
        var state = awal
        repeat(kartuMitosContoh.size) {
            assertFalse(state.selesai)
            state = state.tebak(true).lanjut()
        }
        assertTrue(state.selesai)
        assertNull(state.kartu)
        assertEquals(awal, state.ulangi())
    }

    @Test
    fun daftarKosongBukanSelesai() = assertFalse(MitosFaktaUiState(memuat = false).selesai)

    @Test
    fun setiapArtikelAda() {
        val artikel = ArtikelEdukasiContoh.map { it.id }
        assertTrue(kartuMitosContoh.all { it.artikelId in artikel })
    }

    @Test
    fun setiapKartuPunyaSumberHttps() =
        assertTrue(kartuMitosContoh.all { it.sumber.url.startsWith("https://") })
}
