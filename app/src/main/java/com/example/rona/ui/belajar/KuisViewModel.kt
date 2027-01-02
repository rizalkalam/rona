package com.example.rona.ui.belajar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.model.PilihanKuis
import com.example.rona.data.model.SoalKuis
import com.example.rona.data.repository.BelajarRepository
import com.example.rona.di.PenyediaRepository
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Jawaban dan skor hanya ada di memori, dan tidak memengaruhi cek risiko. */
data class KuisUiState(
    val daftar: List<SoalKuis> = emptyList(),
    val indeks: Int = 0,
    /** Null berarti soal ini belum dijawab. */
    val terpilih: PilihanKuis? = null,
    val skor: Int = 0,
    val memuat: Boolean = true,
    val gagal: Boolean = false,
) {
    val soal: SoalKuis? get() = daftar.getOrNull(indeks)
    val terakhir: Boolean get() = indeks == daftar.lastIndex
    val selesai: Boolean get() = daftar.isNotEmpty() && indeks >= daftar.size

    /** Jawaban pertama yang dihitung, supaya skornya tidak bertambah dua kali. */
    fun pilih(pilihanId: String): KuisUiState {
        if (terpilih != null) return this
        val pilihan = soal?.pilihan?.find { it.id == pilihanId } ?: return this
        return copy(terpilih = pilihan, skor = if (pilihan.benar) skor + 1 else skor)
    }

    fun lanjut(): KuisUiState =
        if (terpilih == null) this else copy(indeks = indeks + 1, terpilih = null)

    fun ulangi(): KuisUiState = copy(indeks = 0, terpilih = null, skor = 0)
}

class KuisViewModel(private val belajarRepository: BelajarRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(KuisUiState())
    val uiState: StateFlow<KuisUiState> = _uiState.asStateFlow()

    init {
        muat()
    }

    fun pilih(pilihanId: String) = _uiState.update { it.pilih(pilihanId) }

    fun lanjut() = _uiState.update { it.lanjut() }

    fun ulangi() = _uiState.update { it.ulangi() }

    fun muat() {
        _uiState.value = KuisUiState()
        viewModelScope.launch {
            _uiState.value = try {
                KuisUiState(daftar = belajarRepository.ambilSoalKuis(), memuat = false)
            } catch (_: IOException) {
                KuisUiState(memuat = false, gagal = true)
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { KuisViewModel(PenyediaRepository.belajar) }
        }
    }
}
