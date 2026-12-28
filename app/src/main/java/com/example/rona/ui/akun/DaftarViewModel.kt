package com.example.rona.ui.akun

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.model.Sesi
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
    val pesanKesalahan: String? = null,
    val sedangMemuat: Boolean = false,
    val sesiBerhasil: Sesi? = null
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
                email = "nara@email.com",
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
        val nama = state.namaPanggilan.trim()
        val email = state.email.trim()
        val sandi = state.kataSandi

        val errorNama = if (nama.isEmpty()) "Nama panggilan belum diisi" else null
        val errorEmail = when {
            email.isEmpty() -> "Email belum diisi"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                "Format email belum benar, contoh: nama@email.com"
            else -> null
        }
        val errorSandi = when {
            sandi.isEmpty() -> "Kata sandi belum diisi"
            sandi.length < 6 -> "Kata sandi minimal 6 karakter"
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

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMemuat = true, pesanKesalahan = null) }
            try {
                val hasil = akunRepository.daftar(nama, email, sandi)
                _uiState.update {
                    it.copy(
                        sedangMemuat = false,
                        sesiBerhasil = hasil
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        sedangMemuat = false,
                        pesanKesalahan = e.message ?: "Gagal membuat akun, silakan coba lagi"
                    )
                }
            }
        }
    }

    fun selesaiNavigasi() {
        // Isian dikosongkan supaya kata sandi tidak tertinggal di memori
        _uiState.value = DaftarUiState()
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