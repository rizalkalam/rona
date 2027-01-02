package com.example.rona.ui.belajar

import com.example.rona.data.repository.ArtikelEdukasiContoh
import com.example.rona.data.repository.contoh.istilahContoh
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class KamusUiStateTest {
    private val awal = KamusUiState(semua = istilahContoh, memuat = false)

    @Test
    fun tujuhIstilahBerurutanMenurutAbjad() {
        assertEquals(7, awal.daftar.size)
        assertEquals("Anyang-anyangan", awal.daftar.first().nama)
        assertEquals("Vulva", awal.daftar.last().nama)
    }

    @Test
    fun pencarianMelihatNamaDanPenjelasan() {
        assertEquals(listOf("Buah zakar"), awal.copy(kata = " ZAKAR ").daftar.map { it.nama })
        assertEquals(listOf("Buah zakar"), awal.copy(kata = "testis").daftar.map { it.nama })
    }

    @Test
    fun pencarianTanpaHasilKosong() = assertTrue(awal.copy(kata = "xyz").daftar.isEmpty())

    @Test
    fun detailTidakTerpengaruhPencarian() {
        assertEquals("Rahim", awal.copy(kata = "xyz").istilah("rahim")?.nama)
        assertNull(awal.istilah("tidak-ada"))
    }

    @Test
    fun idUnikDanArtikelnyaAda() {
        val artikel = ArtikelEdukasiContoh.map { it.id }
        assertEquals(7, istilahContoh.map { it.id }.toSet().size)
        assertTrue(istilahContoh.all { it.artikelId in artikel })
    }
}
