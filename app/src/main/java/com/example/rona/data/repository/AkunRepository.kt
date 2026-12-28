package com.example.rona.data.repository

import com.example.rona.data.model.Sesi
import kotlinx.coroutines.flow.StateFlow

interface AkunRepository {
    /** Null berarti belum masuk. */
    val sesi: StateFlow<Sesi?>

    /**
     * - Mengembalikan false kalau email atau kata sandi tidak cocok.
     * - Melempar IOException kalau server tidak bisa dihubungi.
     */
    suspend fun masuk(email: String, sandi: String): Boolean

    /**
     * Mendaftarkan akun baru dan langsung membuat sesi.
     * Melempar IllegalStateException kalau email sudah terdaftar.
     */
    suspend fun daftar(namaPanggilan: String, email: String, sandi: String): Sesi
}