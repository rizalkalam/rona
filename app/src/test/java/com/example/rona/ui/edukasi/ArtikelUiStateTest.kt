package com.example.rona.ui.edukasi

import com.example.rona.data.model.TargetPembaca
import com.example.rona.data.model.TopikArtikel
import com.example.rona.data.repository.ArtikelEdukasiContoh
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ArtikelUiStateTest {
    private val awal = ArtikelUiState(artikel = ArtikelEdukasiContoh, memuat = false)

    private fun ArtikelUiState.id() = bacaan.map { it.id }

    @Test
    fun awalnyaMenampilkanKartuUtamaDanDaftarPendek() {
        assertEquals("pubertas", awal.utama?.id)
        assertEquals(listOf("mimpi-basah", "menstruasi-pertama", "organ-reproduksi"), awal.id())
    }

    @Test
    fun saringanLakiLakiTetapMemuatArtikelUntukSemua() {
        val state = awal.copy(target = TargetPembaca.LAKI_LAKI)
        assertNull(state.utama)
        assertEquals(
            listOf("mimpi-basah", "balanitis", "nyeri-buah-zakar", "organ-reproduksi"),
            state.id()
        )
    }

    @Test
    fun saringanPerempuanTidakMemuatArtikelLakiLaki() {
        val state = awal.copy(target = TargetPembaca.PEREMPUAN)
        assertEquals(5, state.bacaan.size)
        assertTrue(state.bacaan.none { it.target == TargetPembaca.LAKI_LAKI })
    }

    @Test
    fun pencarianTidakMembedakanHurufBesarDanSpasi() {
        val state = awal.copy(kata = "  NYERI   haid ")
        assertNull(state.utama)
        assertTrue("nyeri-haid" in state.id())
    }

    @Test
    fun pencarianMengikutiSaringan() {
        val state = awal.copy(kata = "gonore", target = TargetPembaca.LAKI_LAKI)
        assertTrue("gonore-klamidia" in state.id())
        assertTrue("keputihan" !in state.id())
    }

    @Test
    fun pencarianTanpaHasilKosong() {
        val state = awal.copy(kata = "xyz")
        assertTrue(state.bacaan.isEmpty())
        assertTrue(state.perTopik.isEmpty())
    }

    @Test
    fun spasiSajaTidakDianggapMencari() = assertEquals(awal.id(), awal.copy(kata = "  ").id())

    @Test
    fun semuaTopikBerurutanSepertiFigma() {
        assertEquals(TopikArtikel.entries, awal.perTopik.keys.toList())
        assertEquals(ArtikelEdukasiContoh.size, awal.perTopik.values.sumOf { it.size })
    }
}
