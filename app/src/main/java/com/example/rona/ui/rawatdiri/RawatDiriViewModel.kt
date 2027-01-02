package com.example.rona.ui.rawatdiri

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.model.Artikel
import com.example.rona.data.model.KategoriArtikel
import com.example.rona.data.model.TargetPembaca
import com.example.rona.data.repository.ArtikelRepository
import com.example.rona.di.PenyediaRepository
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RawatDiriUiState(
    val target: TargetPembaca = TargetPembaca.SEMUA,
    val semuaPanduan: List<Artikel> = emptyList(),
    val semuaArtikel: List<Artikel> = emptyList(),
    val memuat: Boolean = true,
    val gagal: Boolean = false,
) {
    /** Panduan untuk semua orang tetap muncul di setiap saringan. */
    val panduan: List<Artikel>
        get() = semuaPanduan.filter {
            target == TargetPembaca.SEMUA || it.target == TargetPembaca.SEMUA || it.target == target
        }

    /** Hanya ada setelah memilih Laki-laki atau Perempuan (Figma 25 dan 26). */
    val bacaan: List<Artikel>
        get() = if (target == TargetPembaca.SEMUA) emptyList()
        else semuaArtikel.filter { it.bacaanRawatDiri && it.target == target }
}

class RawatDiriViewModel(private val artikelRepository: ArtikelRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(RawatDiriUiState())
    val uiState: StateFlow<RawatDiriUiState> = _uiState.asStateFlow()

    private var pemuatan: Job? = null

    init {
        muat()
    }

    fun pilihTarget(target: TargetPembaca) = _uiState.update { it.copy(target = target) }

    fun muat() {
        pemuatan?.cancel()
        _uiState.update { it.copy(memuat = true, gagal = false) }
        pemuatan = viewModelScope.launch {
            combine(
                artikelRepository.amatiSemua(KategoriArtikel.RAWAT_DIRI),
                artikelRepository.amatiSemua(KategoriArtikel.EDUKASI)
            ) { panduan, artikel -> panduan to artikel }
                .catch { kesalahan ->
                    if (kesalahan !is IOException) throw kesalahan
                    _uiState.update { it.copy(memuat = false, gagal = true) }
                }
                .collect { (panduan, artikel) ->
                    _uiState.update {
                        it.copy(semuaPanduan = panduan, semuaArtikel = artikel, memuat = false)
                    }
                }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { RawatDiriViewModel(PenyediaRepository.artikel) }
        }
    }
}
