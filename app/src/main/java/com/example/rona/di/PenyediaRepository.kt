package com.example.rona.di

import com.example.rona.data.repository.AkunRepository
import com.example.rona.data.repository.FakeAkunRepository

/** Satu tempat untuk memilih repository tiruan atau asli. */
object PenyediaRepository {
    val akun: AkunRepository = FakeAkunRepository()
}
