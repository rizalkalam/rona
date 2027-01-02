package com.example.rona.ui.belajar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.model.Istilah
import com.example.rona.data.repository.BelajarRepository
import com.example.rona.di.PenyediaRepository
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Dipakai daftar istilah dan detailnya. */
data class KamusUiState(
    val kata: String = "",
    val semua: List<Istilah> = emptyList(),
    val memuat: Boolean = true,
    val gagal: Boolean = false,
) {
    /** Berurutan menurut abjad. Yang dicari nama dan penjelasannya. */
    val daftar: List<Istilah>
        get() {
            val dicari = kata.trim()
            return semua.filter {
                it.nama.contains(dicari, ignoreCase = true) ||
                    it.penjelasan.contains(dicari, ignoreCase = true)
            }.sortedBy { it.nama.lowercase() }
        }

    fun istilah(id: String): Istilah? = semua.find { it.id == id }
}

class KamusViewModel(private val belajarRepository: BelajarRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(KamusUiState())
    val uiState: StateFlow<KamusUiState> = _uiState.asStateFlow()

    init {
        muat()
    }

    fun cari(kata: String) = _uiState.update { it.copy(kata = kata) }

    fun muat() {
        _uiState.update { it.copy(memuat = true, gagal = false) }
        viewModelScope.launch {
            try {
                val semua = belajarRepository.ambilIstilah()
                _uiState.update { it.copy(semua = semua, memuat = false) }
            } catch (_: IOException) {
                _uiState.update { it.copy(memuat = false, gagal = true) }
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { KamusViewModel(PenyediaRepository.belajar) }
        }
    }
}
