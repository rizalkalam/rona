package com.example.rona.data.repository

import com.example.rona.data.model.Artikel
import com.example.rona.data.model.KategoriArtikel
import kotlinx.coroutines.flow.Flow

/** Kedua fungsi melempar IOException kalau data tidak bisa dibaca. */
interface ArtikelRepository {
    fun amatiSemua(kategori: KategoriArtikel): Flow<List<Artikel>>

    /** Null kalau artikel tidak ada. */
    suspend fun ambilById(id: String): Artikel?
}
