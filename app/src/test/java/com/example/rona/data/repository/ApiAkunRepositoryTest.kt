package com.example.rona.data.repository

import com.example.rona.R
import com.example.rona.data.local.PenyimpanSesi
import com.example.rona.data.model.Sesi
import com.example.rona.data.remote.AkunApi
import com.example.rona.data.remote.DaftarRequest
import com.example.rona.data.remote.HasilApi
import com.example.rona.data.remote.MasukRequest
import com.example.rona.data.remote.SesiResponse
import com.example.rona.data.remote.UserResponse
import java.io.IOException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

class ApiAkunRepositoryTest {
    private class ApiUji(var galat: Exception? = null) : AkunApi {
        private fun jawab(): SesiResponse {
            galat?.let { throw it }
            return SesiResponse("token-uji", UserResponse(1, "Nara", "nara@example.com"))
        }

        override suspend fun daftar(body: DaftarRequest) = jawab()
        override suspend fun masuk(body: MasukRequest) = jawab()
        override suspend fun keluar(): Response<Unit> {
            galat?.let { throw it }
            return Response.success(Unit)
        }
    }

    private class SimpananUji(var isi: Sesi? = null) : PenyimpanSesi {
        override suspend fun baca() = isi
        override suspend fun simpan(sesi: Sesi) {
            isi = sesi
        }

        override suspend fun hapus() {
            isi = null
        }
    }

    private val api = ApiUji()
    private val simpanan = SimpananUji()
    private val sesiUji = Sesi("token-uji", "Nara", "nara@example.com")

    private fun repository() =
        ApiAkunRepository(api, simpanan, CoroutineScope(Dispatchers.Unconfined))

    private fun galatHttp(kode: Int, isi: String = "") =
        HttpException(Response.error<Unit>(kode, isi.toResponseBody()))

    @Test
    fun sesiTersimpanDibacaSaatDibuka() {
        simpanan.isi = sesiUji
        val repository = repository()
        assertEquals(sesiUji, repository.sesi.value)
        assertEquals(true, repository.siap.value)
    }

    @Test
    fun masukBerhasilMenyimpanSesi() = runBlocking {
        val repository = repository()
        repository.masuk("nara@example.com", "Rahasia123")
        assertEquals(sesiUji, repository.sesi.value)
        assertEquals(sesiUji, simpanan.isi)
    }

    @Test
    fun jawaban422MenjadiPesanPerKolom() = runBlocking {
        api.galat = galatHttp(
            422,
            """{"message":"x","errors":{"email":["Email sudah terdaftar."]}}"""
        )
        val repository = repository()
        assertEquals(
            HasilApi.IsianSalah(mapOf("email" to "Email sudah terdaftar.")),
            repository.daftar("Nara", "nara@example.com", "Rahasia123")
        )
        assertNull(repository.sesi.value)
    }

    @Test
    fun kodeKesalahanMenjadiPesanYangSesuai() = runBlocking {
        val repository = repository()
        listOf(
            galatHttp(401) to R.string.masuk_salah,
            galatHttp(429) to R.string.akun_terlalu_sering,
            galatHttp(500) to R.string.akun_server_bermasalah,
            IOException() to R.string.masuk_gagal,
        ).forEach { (galat, pesan) ->
            api.galat = galat
            assertEquals(HasilApi.Gagal(pesan), repository.masuk("nara@example.com", "x"))
        }
    }

    @Test
    fun ubahNamaTersimpanDiHp() = runBlocking {
        simpanan.isi = sesiUji
        val repository = repository()
        repository.ubahNama("Ais")
        assertEquals(sesiUji.copy(namaPanggilan = "Ais"), repository.sesi.value)
        assertEquals(sesiUji.copy(namaPanggilan = "Ais"), simpanan.isi)
    }

    @Test
    fun keluarTetapMenghapusSesiSaatInternetMati() = runBlocking {
        simpanan.isi = sesiUji
        val repository = repository()
        api.galat = IOException()
        repository.keluar()
        assertNull(repository.sesi.value)
        assertNull(simpanan.isi)
    }
}
