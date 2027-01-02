package com.example.rona.data.repository

import com.example.rona.data.model.KartuMitos

/** Melempar IOException kalau data tidak bisa dibaca. */
interface BelajarRepository {
    suspend fun ambilKartuMitos(): List<KartuMitos>
}
