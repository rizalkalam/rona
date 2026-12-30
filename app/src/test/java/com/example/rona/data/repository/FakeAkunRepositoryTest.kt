package com.example.rona.data.repository

import com.example.rona.R
import com.example.rona.data.remote.HasilApi
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FakeAkunRepositoryTest {
    private val repository = FakeAkunRepository()

    @Test
    fun akunTerdaftarBisaMasuk() = runBlocking {
        repository.masuk("contoh@rona.test", "contoh123")
        assertEquals("Ais", repository.sesi.value?.namaPanggilan)
    }

    @Test
    fun akunTidakTerdaftarDitolak() = runBlocking {
        assertEquals(
            HasilApi.Gagal(R.string.masuk_salah),
            repository.masuk("lain@rona.test", "contoh123")
        )
        assertNull(repository.sesi.value)
    }

    @Test
    fun kataSandiSalahDitolak() = runBlocking {
        repository.masuk("contoh@rona.test", "salah")
        assertNull(repository.sesi.value)
    }
}
