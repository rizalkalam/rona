package com.example.rona.ui.cek

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rona.data.model.HasilCek
import com.example.rona.data.model.Jalur
import com.example.rona.data.model.Jawaban
import com.example.rona.data.model.KelompokUsia
import com.example.rona.data.model.Pertanyaan
import com.example.rona.data.model.UntukSiapa
import com.example.rona.data.pakar.MesinInferensi
import com.example.rona.data.repository.BasisPengetahuanRepository
import com.example.rona.di.PenyediaRepository
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CekRisikoUiState(
    val usia: KelompokUsia? = null,
    val untuk: UntukSiapa? = null,
    val daftarJalur: List<Jalur> = emptyList(),
    val jalur: Jalur? = null,
    val daftarPertanyaan: List<Pertanyaan> = emptyList(),
    val indeks: Int = 0,
    val hasil: HasilCek? = null,
    /** Ada keluhan lain yang sebaiknya dicek setelah hasil ini (S2-Q4). */
    val sarankanCekKeluhan: Boolean = false,
    val memuat: Boolean = false,
    val gagal: Boolean = false,
) {
    val pertanyaan: Pertanyaan? get() = daftarPertanyaan.getOrNull(indeks)
}

/** Dipakai bersama oleh semua layar cek. Jawaban hanya ada di memori dan tidak ditulis ke log. */
class CekRisikoViewModel(private val repository: BasisPengetahuanRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(CekRisikoUiState())
    val uiState: StateFlow<CekRisikoUiState> = _uiState.asStateFlow()

    private val jawaban = mutableMapOf<String, Jawaban>()
    private var mesin: MesinInferensi? = null
    private var pemuatan: Job? = null

    fun pilihUsia(usia: KelompokUsia) {
        hapusJawaban()
        _uiState.value = CekRisikoUiState(usia = usia)
    }

    /** Usia di luar rentang, atau pengguna tidak ingin memilih jalur. */
    fun lewatiCek() {
        hapusJawaban()
        _uiState.update { CekRisikoUiState(usia = it.usia, hasil = HasilCek.InformasiKurang) }
    }

    fun muatKeluhan(untuk: UntukSiapa) = muat {
        _uiState.update { if (it.untuk == untuk) it else it.copy(untuk = untuk, daftarJalur = emptyList()) }
        val daftar = repository.ambilJalur(untuk)
        _uiState.update { it.copy(daftarJalur = daftar) }
    }

    fun pilihKeluhan(jalur: Jalur) {
        hapusJawaban()
        _uiState.update {
            it.copy(
                jalur = jalur, daftarPertanyaan = emptyList(), indeks = 0,
                hasil = null, sarankanCekKeluhan = false
            )
        }
        muatPertanyaan()
    }

    fun muatPertanyaan() {
        val jalur = _uiState.value.jalur ?: return
        muat {
            val pertanyaan = repository.ambilPertanyaan(jalur.id)
            mesin = MesinInferensi(
                jalur, pertanyaan, repository.ambilAturan(), repository.ambilKondisi()
            )
            _uiState.update { it.copy(daftarPertanyaan = pertanyaan) }
        }
    }

    fun jawab(pertanyaan: Pertanyaan, pilihan: Jawaban) {
        val state = _uiState.value
        val mesin = mesin ?: return
        val usia = state.usia ?: return
        // Ketukan ganda saat layar berganti tidak boleh menjawab pertanyaan berikutnya
        if (state.hasil != null || state.pertanyaan?.id != pertanyaan.id) return

        jawaban[pertanyaan.gejalaId] = pilihan
        val bahaya = mesin.periksaBahaya(jawaban)
        when {
            bahaya != null -> _uiState.update { it.copy(hasil = HasilCek.Darurat(bahaya)) }
            state.indeks < state.daftarPertanyaan.lastIndex ->
                _uiState.update { it.copy(indeks = it.indeks + 1) }
            else -> _uiState.update {
                it.copy(
                    hasil = mesin.simpulkan(jawaban, usia),
                    sarankanCekKeluhan = jawaban[GEJALA_KELUHAN_IMS] == Jawaban.YA
                )
            }
        }
    }

    /** Mengembalikan false kalau sudah di pertanyaan pertama. */
    fun kembali(): Boolean {
        val state = _uiState.value
        if (state.indeks == 0) return false
        val sebelumnya = state.daftarPertanyaan[state.indeks - 1]
        jawaban.remove(sebelumnya.gejalaId)
        _uiState.update { it.copy(indeks = it.indeks - 1) }
        return true
    }

    override fun onCleared() = hapusJawaban()

    private fun hapusJawaban() = jawaban.clear()

    private fun muat(aksi: suspend () -> Unit) {
        pemuatan?.cancel()
        _uiState.update { it.copy(memuat = true, gagal = false) }
        pemuatan = viewModelScope.launch {
            try {
                aksi()
                _uiState.update { it.copy(memuat = false) }
            } catch (_: IOException) {
                _uiState.update { it.copy(memuat = false, gagal = true) }
            }
        }
    }

    companion object {
        private const val GEJALA_KELUHAN_IMS = "keluhan_ims"

        val Factory = viewModelFactory {
            initializer { CekRisikoViewModel(PenyediaRepository.basisPengetahuan) }
        }
    }
}
