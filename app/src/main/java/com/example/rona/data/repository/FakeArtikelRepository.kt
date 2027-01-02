package com.example.rona.data.repository

import com.example.rona.data.model.Artikel
import com.example.rona.data.model.KategoriArtikel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/** Data tiruan. Isinya disalin dari Figma dan belum disahkan dokter atau bidan. */
class FakeArtikelRepository(
    private val artikel: List<Artikel> = ArtikelEdukasiContoh + PanduanRawatDiriContoh,
) : ArtikelRepository {
    override fun amatiSemua(kategori: KategoriArtikel): Flow<List<Artikel>> =
        flowOf(artikel.filter { it.kategori == kategori })

    override suspend fun ambilById(id: String): Artikel? = artikel.find { it.id == id }
}
