package com.example.rona.data.repository

import com.example.rona.data.model.KartuMitos
import com.example.rona.data.repository.contoh.kartuMitosContoh

/** Isi contoh untuk presentasi, belum disahkan dokter atau bidan. */
class FakeBelajarRepository : BelajarRepository {
    override suspend fun ambilKartuMitos(): List<KartuMitos> = kartuMitosContoh
}
