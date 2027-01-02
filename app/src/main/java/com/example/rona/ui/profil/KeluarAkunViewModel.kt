package com.example.rona.ui.profil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.repository.AkunRepository
import com.example.rona.di.PenyediaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class KeluarAkunViewModel(private val akunRepository: AkunRepository) : ViewModel() {
    private val _memuat = MutableStateFlow(false)
    val memuat: StateFlow<Boolean> = _memuat.asStateFlow()

    // Setelah sesi kosong, AppNavigasi berpindah sendiri ke layar Masuk
    fun keluar() {
        if (_memuat.value) return
        _memuat.value = true
        viewModelScope.launch { akunRepository.keluar() }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { KeluarAkunViewModel(PenyediaRepository.akun) }
        }
    }
}
