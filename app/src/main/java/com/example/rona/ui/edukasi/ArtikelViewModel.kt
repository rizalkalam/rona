package com.example.rona.ui.edukasi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.model.Artikel
import com.example.rona.data.model.KategoriArtikel
import com.example.rona.data.model.TargetPembaca
import com.example.rona.data.model.TopikArtikel
import com.example.rona.data.repository.ArtikelRepository
import com.example.rona.di.PenyediaRepository
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ArtikelUiState(
    val target: TargetPembaca = TargetPembaca.SEMUA,
    val kata: String = "",
    val artikel: List<Artikel> = emptyList(),
    val memuat: Boolean = true,
    val gagal: Boolean = false,
) {
    val mencari: Boolean get() = kata.isNotBlank()

    /** Kartu besar. Disembunyikan saat mencari atau menyaring, seperti di Figma 27 dan 28. */
    val utama: Artikel?
        get() = if (mencari || target != TargetPembaca.SEMUA) null else artikel.find { it.utama }

    /** Daftar di halaman Edukasi: hasil pencarian, atau daftar pendek kalau tidak mencari. */
    val bacaan: List<Artikel>
        get() = when {
            mencari -> artikel.filter { it.untuk(target) && it.cocok(kata) }
            target == TargetPembaca.SEMUA -> artikel.filter { it.pilihan }.khususDulu()
            else -> artikel.filter { it.target == target || (it.untuk(target) && it.pilihan) }
                .khususDulu()
        }

    /** Daftar di halaman Semua topik. */
    val perTopik: Map<TopikArtikel, List<Artikel>>
        get() = artikel.filter { !mencari || it.cocok(kata) }.groupBy { it.topik }
}

/** Artikel untuk semua orang tetap muncul di setiap saringan. */
private fun Artikel.untuk(target: TargetPembaca) =
    target == TargetPembaca.SEMUA || this.target == TargetPembaca.SEMUA || this.target == target

/** Setiap kata yang diketik harus ada di judul, ringkasan, atau isi artikel. */
private fun Artikel.cocok(kata: String): Boolean {
    val teks = buildString {
        appendLine(judul)
        appendLine(ringkasan)
        bagian.forEach { bagian ->
            appendLine(bagian.judul)
            bagian.isi?.let(::appendLine)
            bagian.butir.forEach(::appendLine)
        }
    }
    return kata.trim().split(Regex("\\s+")).all { teks.contains(it, ignoreCase = true) }
}

private fun List<Artikel>.khususDulu() = sortedBy { it.target == TargetPembaca.SEMUA }

class ArtikelViewModel(private val artikelRepository: ArtikelRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(ArtikelUiState())
    val uiState: StateFlow<ArtikelUiState> = _uiState.asStateFlow()

    private var pemuatan: Job? = null

    init {
        muat()
    }

    fun pilihTarget(target: TargetPembaca) = _uiState.update { it.copy(target = target) }

    fun cari(kata: String) = _uiState.update { it.copy(kata = kata) }

    fun muat() {
        pemuatan?.cancel()
        _uiState.update { it.copy(memuat = true, gagal = false) }
        pemuatan = viewModelScope.launch {
            artikelRepository.amatiSemua(KategoriArtikel.EDUKASI)
                .catch { kesalahan ->
                    if (kesalahan !is IOException) throw kesalahan
                    _uiState.update { it.copy(memuat = false, gagal = true) }
                }
                .collect { artikel ->
                    _uiState.update { it.copy(artikel = artikel, memuat = false) }
                }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { ArtikelViewModel(PenyediaRepository.artikel) }
        }
    }
}
