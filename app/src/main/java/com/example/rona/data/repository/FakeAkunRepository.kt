package com.example.rona.data.repository

import com.example.rona.data.model.Sesi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Data tiruan sampai backend siap. Sesi hilang saat aplikasi ditutup. */
class FakeAkunRepository : AkunRepository {
    private class Akun(val email: String, val sandi: String, val namaPanggilan: String)

    private val akunTerdaftar = listOf(
        Akun(email = "contoh@rona.test", sandi = "contoh123", namaPanggilan = "Ais")
    )

    private val _sesi = MutableStateFlow<Sesi?>(null)
    override val sesi: StateFlow<Sesi?> = _sesi.asStateFlow()

    override suspend fun masuk(email: String, sandi: String): Boolean {
        val akun = akunTerdaftar.find {
            it.email.equals(email, ignoreCase = true) && it.sandi == sandi
        } ?: return false
        _sesi.value = Sesi(token = "token-tiruan", namaPanggilan = akun.namaPanggilan)
        return true
    }
}
