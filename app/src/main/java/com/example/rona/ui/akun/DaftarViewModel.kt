package com.example.rona.ui.akun

import android.util.Patterns
import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.remote.HasilApi
import com.example.rona.data.repository.AkunRepository
import com.example.rona.di.PenyediaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DaftarUiState(
    val namaPanggilan: String = "",
    val email: String = "",
    val kataSandi: String = "",
    val kesalahanNama: String? = null,
    val kesalahanEmail: String? = null,
    val kesalahanKataSandi: String? = null,
    @StringRes val pesanKesalahan: Int? = null,
    val sedangMemuat: Boolean = false,
)

class DaftarViewModel(
    private val akunRepository: AkunRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DaftarUiState())
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    fun ubahNamaPanggilan(nilai: String) {
        _uiState.update {
            it.copy(
                namaPanggilan = nilai,
                kesalahanNama = null,
                pesanKesalahan = null
            )
        }
    }

    fun ubahEmail(nilai: String) {
        _uiState.update {
            it.copy(
                email = nilai,
                kesalahanEmail = null,
                pesanKesalahan = null
            )
        }
    }

    fun ubahKataSandi(nilai: String) {
        _uiState.update {
            it.copy(
                kataSandi = nilai,
                kesalahanKataSandi = null,
                pesanKesalahan = null
            )
        }
    }

    fun isiDataContoh() {
        _uiState.update {
            it.copy(
                namaPanggilan = "Nara",
                // Server dipakai bersama, jadi email contoh dibuat berbeda setiap kali
                email = "nara${(1000..999999).random()}@example.com",
                kataSandi = "Rahasia123",
                kesalahanNama = null,
                kesalahanEmail = null,
                kesalahanKataSandi = null,
                pesanKesalahan = null
            )
        }
    }

    fun daftar() {
        val state = _uiState.value
        if (state.sedangMemuat) return
        val nama = state.namaPanggilan.trim()
        val email = state.email.trim()
        val sandi = state.kataSandi

        val errorNama = when {
            nama.isEmpty() -> "Nama panggilan belum diisi"
            nama.length > 50 -> "Nama panggilan maksimal 50 karakter"
            else -> null
        }
        val errorEmail = when {
            email.isEmpty() -> "Email belum diisi"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                "Format email belum benar, contoh: nama@email.com"
            else -> null
        }
        val errorSandi = when {
            sandi.isEmpty() -> "Kata sandi belum diisi"
            sandi.length < 8 -> "Kata sandi minimal 8 karakter"
            sandi.length > 72 -> "Kata sandi maksimal 72 karakter"
            else -> null
        }

        if (errorNama != null || errorEmail != null || errorSandi != null) {
            _uiState.update {
                it.copy(
                    kesalahanNama = errorNama,
                    kesalahanEmail = errorEmail,
                    kesalahanKataSandi = errorSandi
                )
            }
            return
        }

        _uiState.update { it.copy(sedangMemuat = true, pesanKesalahan = null) }
        viewModelScope.launch {
            val hasil = akunRepository.daftar(nama, email, sandi)
            _uiState.update {
                when (hasil) {
                    // Isian dikosongkan supaya kata sandi tidak tertinggal di memori
                    is HasilApi.Berhasil -> DaftarUiState()
                    is HasilApi.Gagal -> it.copy(sedangMemuat = false, pesanKesalahan = hasil.pesan)
                    is HasilApi.IsianSalah -> it.copy(
                        sedangMemuat = false,
                        kesalahanNama = hasil.pesan["nama_panggilan"],
                        kesalahanEmail = hasil.pesan["email"],
                        kesalahanKataSandi = hasil.pesan["password"]
                    )
                }
            }
        }
    }

    companion object {
        @Suppress("unused")
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                DaftarViewModel(
                    akunRepository = PenyediaRepository.akun
                )
            }
        }
    }
}