package com.example.rona.ui.belajar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.model.KartuMitos
import com.example.rona.data.repository.BelajarRepository
import com.example.rona.di.PenyediaRepository
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Tebakan hanya ada di memori dan hilang saat layar ditutup. */
data class MitosFaktaUiState(
    val daftar: List<KartuMitos> = emptyList(),
    val indeks: Int = 0,
    /** True berarti menebak fakta. Null berarti belum menebak. */
    val tebakan: Boolean? = null,
    val memuat: Boolean = true,
    val gagal: Boolean = false,
) {
    val kartu: KartuMitos? get() = daftar.getOrNull(indeks)
    val terakhir: Boolean get() = indeks == daftar.lastIndex
    val selesai: Boolean get() = daftar.isNotEmpty() && indeks >= daftar.size
    val tepat: Boolean get() = tebakan != null && tebakan == kartu?.fakta

    /** Tebakan pertama yang dipakai, jadi tidak bisa diganti setelah jawabannya terlihat. */
    fun tebak(fakta: Boolean): MitosFaktaUiState =
        if (kartu == null || tebakan != null) this else copy(tebakan = fakta)

    fun lanjut(): MitosFaktaUiState =
        if (tebakan == null) this else copy(indeks = indeks + 1, tebakan = null)

    fun ulangi(): MitosFaktaUiState = copy(indeks = 0, tebakan = null)
}

class MitosFaktaViewModel(private val belajarRepository: BelajarRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(MitosFaktaUiState())
    val uiState: StateFlow<MitosFaktaUiState> = _uiState.asStateFlow()

    init {
        muat()
    }

    fun tebak(fakta: Boolean) = _uiState.update { it.tebak(fakta) }

    fun lanjut() = _uiState.update { it.lanjut() }

    fun ulangi() = _uiState.update { it.ulangi() }

    fun muat() {
        _uiState.value = MitosFaktaUiState()
        viewModelScope.launch {
            _uiState.value = try {
                MitosFaktaUiState(daftar = belajarRepository.ambilKartuMitos(), memuat = false)
            } catch (_: IOException) {
                MitosFaktaUiState(memuat = false, gagal = true)
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { MitosFaktaViewModel(PenyediaRepository.belajar) }
        }
    }
}
