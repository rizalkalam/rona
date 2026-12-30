package com.example.rona.data.repository

import com.example.rona.data.model.KategoriArtikel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FakeArtikelRepositoryTest {
    private val repository = FakeArtikelRepository()

    @Test
    fun edukasiBerisiEmpatBelasArtikelDenganIdUnik() = runBlocking {
        val artikel = repository.amatiSemua(KategoriArtikel.EDUKASI).first()
        assertEquals(14, artikel.size)
        assertEquals(14, artikel.map { it.id }.toSet().size)
    }

    @Test
    fun artikelDiambilBerdasarkanId() = runBlocking {
        assertEquals("Menstruasi pertama", repository.ambilById("menstruasi-pertama")?.judul)
    }

    @Test
    fun idYangSalahMenghasilkanNull() = runBlocking { assertNull(repository.ambilById("tidak-ada")) }

    // Isi contoh tidak boleh tampil seolah sudah disahkan
    @Test
    fun semuaArtikelContohBelumDitinjau() =
        assertTrue(ArtikelEdukasiContoh.all { it.ditinjauOleh == null })
}
