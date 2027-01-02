package com.example.rona.ui.profil

import com.example.rona.R
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ProfilTest {
    @Test
    fun namaKosongAtauTerlaluPanjangDitolak() {
        assertEquals(R.string.profil_nama_kosong, periksaNama("  "))
        assertEquals(R.string.profil_nama_panjang, periksaNama("a".repeat(51)))
        assertNull(periksaNama("a".repeat(50)))
    }

    @Test
    fun inisialMemakaiHurufPertama() {
        assertEquals("A", inisial(" ais"))
        assertEquals("😀", inisial("😀 ais"))
        assertEquals("?", inisial(""))
    }
}
