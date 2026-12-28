package com.example.rona.data.repository

import com.example.rona.data.model.Sesi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Data tiruan sampai backend siap. Sesi hilang saat aplikasi ditutup. */
class FakeAkunRepository : AkunRepository {
    private class Akun(val email: String, val sandi: String, val namaPanggilan: String)

    // Diubah jadi mutableListOf supaya akun baru bisa ditambahkan
    private val akunTerdaftar = mutableListOf(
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

    override suspend fun daftar(namaPanggilan: String, email: String, sandi: String): Sesi {
        if (akunTerdaftar.any { it.email.equals(email, ignoreCase = true) }) {
            throw IllegalStateException("Email sudah terdaftar")
        }
        val akunBaru = Akun(email = email, sandi = sandi, namaPanggilan = namaPanggilan)
        akunTerdaftar.add(akunBaru)

        val sesiBaru = Sesi(token = "token-tiruan", namaPanggilan = namaPanggilan)
        _sesi.value = sesiBaru
        return sesiBaru
    }
}