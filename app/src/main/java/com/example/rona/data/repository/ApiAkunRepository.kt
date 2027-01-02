package com.example.rona.data.repository

import com.example.rona.data.local.PenyimpanSesi
import com.example.rona.data.model.Sesi
import com.example.rona.data.remote.AkunApi
import com.example.rona.data.remote.DaftarRequest
import com.example.rona.data.remote.HasilApi
import com.example.rona.data.remote.MasukRequest
import com.example.rona.data.remote.SesiResponse
import com.example.rona.data.remote.panggilApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ApiAkunRepository(
    private val api: AkunApi,
    private val penyimpan: PenyimpanSesi,
    scope: CoroutineScope,
) : AkunRepository {
    private val _sesi = MutableStateFlow<Sesi?>(null)
    override val sesi: StateFlow<Sesi?> = _sesi.asStateFlow()

    private val _siap = MutableStateFlow(false)
    override val siap: StateFlow<Boolean> = _siap.asStateFlow()

    init {
        scope.launch {
            _sesi.value = penyimpan.baca()
            _siap.value = true
        }
    }

    override suspend fun masuk(email: String, sandi: String) =
        buatSesi { api.masuk(MasukRequest(email, sandi)) }

    override suspend fun daftar(namaPanggilan: String, email: String, sandi: String) =
        buatSesi { api.daftar(DaftarRequest(namaPanggilan, email, sandi)) }

    // Server belum punya endpoint profil, jadi nama baru hanya tersimpan di HP.
    // Saat masuk lagi, nama kembali mengikuti server
    override suspend fun ubahNama(namaPanggilan: String) {
        val baru = _sesi.value?.copy(namaPanggilan = namaPanggilan) ?: return
        penyimpan.simpan(baru)
        _sesi.value = baru
    }

    override suspend fun keluar() {
        // Hasilnya diabaikan. Token dikirim lebih dulu, baru sesi dihapus
        panggilApi { api.keluar() }
        penyimpan.hapus()
        _sesi.value = null
    }

    private suspend fun buatSesi(minta: suspend () -> SesiResponse): HasilApi<Sesi> {
        val hasil = panggilApi {
            val jawaban = minta()
            Sesi(jawaban.token, jawaban.user.namaPanggilan, jawaban.user.email)
        }
        if (hasil is HasilApi.Berhasil) {
            penyimpan.simpan(hasil.data)
            _sesi.value = hasil.data
        }
        return hasil
    }
}
