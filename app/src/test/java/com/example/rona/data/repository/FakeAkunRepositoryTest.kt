package com.example.rona.data.repository

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FakeAkunRepositoryTest {
    private val repository = FakeAkunRepository()

    @Test
    fun akunTerdaftarBisaMasuk() = runBlocking {
        assertTrue(repository.masuk("contoh@rona.test", "contoh123"))
        assertEquals("Ais", repository.sesi.value?.namaPanggilan)
    }

    @Test
    fun akunTidakTerdaftarDitolak() = runBlocking {
        assertFalse(repository.masuk("lain@rona.test", "contoh123"))
        assertNull(repository.sesi.value)
    }

    @Test
    fun kataSandiSalahDitolak() = runBlocking {
        assertFalse(repository.masuk("contoh@rona.test", "salah"))
        assertNull(repository.sesi.value)
    }
}
