package com.example.rona.di

import com.example.rona.data.repository.AkunRepository
import com.example.rona.data.repository.ArtikelRepository
import com.example.rona.data.repository.BasisPengetahuanRepository
import com.example.rona.data.repository.FakeAkunRepository
import com.example.rona.data.repository.FakeArtikelRepository
import com.example.rona.data.repository.FakeBasisPengetahuanRepository

/** Satu tempat untuk memilih repository tiruan atau asli. */
object PenyediaRepository {
    val akun: AkunRepository = FakeAkunRepository()
    val artikel: ArtikelRepository = FakeArtikelRepository()
    val basisPengetahuan: BasisPengetahuanRepository = FakeBasisPengetahuanRepository()
}
