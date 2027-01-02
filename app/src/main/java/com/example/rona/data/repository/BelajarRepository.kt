package com.example.rona.data.repository

import com.example.rona.data.model.Istilah
import com.example.rona.data.model.KartuMitos
import com.example.rona.data.model.SoalKuis

/** Semua fungsi melempar IOException kalau data tidak bisa dibaca. */
interface BelajarRepository {
    suspend fun ambilKartuMitos(): List<KartuMitos>
    suspend fun ambilSoalKuis(): List<SoalKuis>
    suspend fun ambilIstilah(): List<Istilah>
}
