package com.example.rona.ui.edukasi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.model.Artikel
import com.example.rona.data.repository.ArtikelRepository
import com.example.rona.di.PenyediaRepository
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DetailArtikelUiState {
    data object Memuat : DetailArtikelUiState
    data class Berhasil(val artikel: Artikel) : DetailArtikelUiState
    data object TidakAda : DetailArtikelUiState
    data object Gagal : DetailArtikelUiState
}

class DetailArtikelViewModel(
    private val artikelId: String,
    private val artikelRepository: ArtikelRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailArtikelUiState>(DetailArtikelUiState.Memuat)
    val uiState: StateFlow<DetailArtikelUiState> = _uiState.asStateFlow()

    init {
        muat()
    }

    fun muat() {
        _uiState.value = DetailArtikelUiState.Memuat
        viewModelScope.launch {
            _uiState.value = try {
                artikelRepository.ambilById(artikelId)?.let(DetailArtikelUiState::Berhasil)
                    ?: DetailArtikelUiState.TidakAda
            } catch (_: IOException) {
                DetailArtikelUiState.Gagal
            }
        }
    }

    companion object {
        fun factory(artikelId: String) = viewModelFactory {
            initializer { DetailArtikelViewModel(artikelId, PenyediaRepository.artikel) }
        }
    }
}
