package com.example.rona.ui.akun

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.R
import com.example.rona.data.remote.HasilApi
import com.example.rona.data.repository.AkunRepository
import com.example.rona.di.PenyediaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MasukUiState(
    val email: String = "",
    val kataSandi: String = "",
    @StringRes val salahEmail: Int? = null,
    @StringRes val salahKataSandi: Int? = null,
    @StringRes val gagalMasuk: Int? = null,
    val memuat: Boolean = false,
)

class MasukViewModel(private val akunRepository: AkunRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(MasukUiState())
    val uiState: StateFlow<MasukUiState> = _uiState.asStateFlow()

    fun ubahEmail(email: String) =
        _uiState.update { it.copy(email = email, salahEmail = null, gagalMasuk = null) }

    fun ubahKataSandi(kataSandi: String) =
        _uiState.update { it.copy(kataSandi = kataSandi, salahKataSandi = null, gagalMasuk = null) }

    fun masuk() {
        val isian = _uiState.value
        if (isian.memuat) return

        val email = isian.email.trim()
        val salahEmail = periksaEmail(email)
        val salahKataSandi = periksaKataSandi(isian.kataSandi)
        _uiState.update {
            it.copy(salahEmail = salahEmail, salahKataSandi = salahKataSandi, gagalMasuk = null)
        }
        if (salahEmail != null || salahKataSandi != null) return

        _uiState.update { it.copy(memuat = true) }
        viewModelScope.launch {
            val gagal = when (val hasil = akunRepository.masuk(email, isian.kataSandi)) {
                is HasilApi.Berhasil -> null
                is HasilApi.Gagal -> hasil.pesan
                // Isian sudah diperiksa di HP, jadi server hanya menolak kalau isinya tidak cocok
                is HasilApi.IsianSalah -> R.string.masuk_salah
            }
            // Setelah berhasil, isian dikosongkan supaya kata sandi tidak tertinggal di memori
            _uiState.update {
                if (gagal == null) MasukUiState()
                else it.copy(memuat = false, gagalMasuk = gagal)
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { MasukViewModel(PenyediaRepository.akun) }
        }
    }
}

private val PolaEmail = Regex("""[^\s@]+@[^\s@.]+(\.[^\s@.]+)+""")

@StringRes
internal fun periksaEmail(email: String): Int? = when {
    email.isBlank() -> R.string.akun_email_kosong
    !PolaEmail.matches(email) -> R.string.akun_email_salah
    else -> null
}

@StringRes
internal fun periksaKataSandi(kataSandi: String): Int? =
    if (kataSandi.isEmpty()) R.string.akun_kata_sandi_kosong else null
