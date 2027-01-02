package com.example.rona.data.repository

import com.example.rona.data.model.Sesi
import com.example.rona.data.remote.HasilApi
import kotlinx.coroutines.flow.StateFlow

interface AkunRepository {
    /** Null berarti belum masuk. */
    val sesi: StateFlow<Sesi?>

    /** False selama sesi tersimpan belum selesai dibaca. */
    val siap: StateFlow<Boolean>

    suspend fun masuk(email: String, sandi: String): HasilApi<Sesi>

    /** Mendaftarkan akun baru dan langsung membuat sesi. */
    suspend fun daftar(namaPanggilan: String, email: String, sandi: String): HasilApi<Sesi>

    /** Mengubah nama panggilan di sesi yang aktif. */
    suspend fun ubahNama(namaPanggilan: String)

    /** Sesi di HP selalu dihapus, walaupun server tidak bisa dihubungi. */
    suspend fun keluar()
}
