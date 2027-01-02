package com.example.rona.ui.profil

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.R
import com.example.rona.data.repository.AkunRepository
import com.example.rona.di.PenyediaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UbahProfilUiState(
    val nama: String = "",
    val email: String = "",
    @StringRes val salahNama: Int? = null,
    val memuat: Boolean = false,
    val tersimpan: Boolean = false,
)

class UbahProfilViewModel(private val akunRepository: AkunRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(
        UbahProfilUiState(
            nama = akunRepository.sesi.value?.namaPanggilan.orEmpty(),
            email = akunRepository.sesi.value?.email.orEmpty()
        )
    )
    val uiState: StateFlow<UbahProfilUiState> = _uiState.asStateFlow()

    fun ubahNama(nama: String) = _uiState.update { it.copy(nama = nama, salahNama = null) }

    fun simpan() {
        val isian = _uiState.value
        if (isian.memuat || isian.tersimpan) return

        val nama = isian.nama.trim()
        val salahNama = periksaNama(nama)
        if (salahNama != null) {
            _uiState.update { it.copy(salahNama = salahNama) }
            return
        }

        _uiState.update { it.copy(memuat = true) }
        viewModelScope.launch {
            akunRepository.ubahNama(nama)
            _uiState.update { it.copy(memuat = false, tersimpan = true) }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { UbahProfilViewModel(PenyediaRepository.akun) }
        }
    }
}

// Batas 50 karakter mengikuti server, sama dengan layar Daftar
private const val PANJANG_NAMA = 50

@StringRes
internal fun periksaNama(nama: String): Int? = when {
    nama.isBlank() -> R.string.profil_nama_kosong
    nama.length > PANJANG_NAMA -> R.string.profil_nama_panjang
    else -> null
}
