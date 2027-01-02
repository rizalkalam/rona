package com.example.rona.ui.rawatdiri

import com.example.rona.data.model.TargetPembaca
import com.example.rona.data.repository.ArtikelEdukasiContoh
import com.example.rona.data.repository.PanduanRawatDiriContoh
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RawatDiriUiStateTest {
    private val awal = RawatDiriUiState(
        semuaPanduan = PanduanRawatDiriContoh,
        semuaArtikel = ArtikelEdukasiContoh,
        memuat = false
    )

    @Test
    fun semuaMenampilkanTigaPanduanTanpaBacaan() {
        assertEquals(3, awal.panduan.size)
        assertTrue(awal.bacaan.isEmpty())
    }

    @Test
    fun saringanLakiLaki() {
        val state = awal.copy(target = TargetPembaca.LAKI_LAKI)
        assertEquals(listOf("panduan-penis"), state.panduan.map { it.id })
        assertEquals(listOf("balanitis", "nyeri-buah-zakar"), state.bacaan.map { it.id })
    }

    @Test
    fun saringanPerempuan() {
        val state = awal.copy(target = TargetPembaca.PEREMPUAN)
        assertEquals(listOf("panduan-vulva", "panduan-menstruasi"), state.panduan.map { it.id })
        assertEquals(listOf("menstruasi-pertama", "keputihan"), state.bacaan.map { it.id })
    }

    @Test
    fun setiapPanduanPunyaEmpatLangkah() =
        assertTrue(PanduanRawatDiriContoh.all { it.jumlahLangkah == 4 })

    @Test
    fun panduanDanArtikelSalingMenautkan() {
        val semua = (PanduanRawatDiriContoh + ArtikelEdukasiContoh).associateBy { it.id }
        val berpasangan = semua.values.filter { it.terkaitId != null }
        assertEquals(6, berpasangan.size)
        berpasangan.forEach { assertEquals(it.id, semua[it.terkaitId]?.terkaitId) }
    }

    // Tombol "Lihat panduannya" hanya tampil kalau pasangannya ada
    @Test
    fun artikelBertombolPanduanPunyaPasangan() =
        assertTrue(
            ArtikelEdukasiContoh.filter { a -> a.bagian.any { it.adaPanduan } }
                .all { it.terkaitId != null }
        )
}
