package com.example.rona.data.repository

import com.example.rona.R
import com.example.rona.data.model.Sesi
import com.example.rona.data.remote.HasilApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Data tiruan untuk test. Sesi hilang saat aplikasi ditutup. */
class FakeAkunRepository : AkunRepository {
    private class Akun(val email: String, val sandi: String, val namaPanggilan: String)

    private val akunTerdaftar = mutableListOf(
        Akun(email = "contoh@rona.test", sandi = "contoh123", namaPanggilan = "Ais")
    )

    private val _sesi = MutableStateFlow<Sesi?>(null)
    override val sesi: StateFlow<Sesi?> = _sesi.asStateFlow()
    override val siap: StateFlow<Boolean> = MutableStateFlow(true)

    override suspend fun masuk(email: String, sandi: String): HasilApi<Sesi> {
        val akun = akunTerdaftar.find {
            it.email.equals(email, ignoreCase = true) && it.sandi == sandi
        } ?: return HasilApi.Gagal(R.string.masuk_salah)
        return buatSesi(akun)
    }

    override suspend fun daftar(
        namaPanggilan: String,
        email: String,
        sandi: String,
    ): HasilApi<Sesi> {
        if (akunTerdaftar.any { it.email.equals(email, ignoreCase = true) }) {
            return HasilApi.IsianSalah(mapOf("email" to "Email sudah terdaftar"))
        }
        val akunBaru = Akun(email = email, sandi = sandi, namaPanggilan = namaPanggilan)
        akunTerdaftar.add(akunBaru)
        return buatSesi(akunBaru)
    }

    override suspend fun ubahNama(namaPanggilan: String) {
        _sesi.value = _sesi.value?.copy(namaPanggilan = namaPanggilan)
    }

    override suspend fun keluar() {
        _sesi.value = null
    }

    private fun buatSesi(akun: Akun): HasilApi<Sesi> {
        val baru = Sesi("token-tiruan", akun.namaPanggilan, akun.email)
        _sesi.value = baru
        return HasilApi.Berhasil(baru)
    }
}
