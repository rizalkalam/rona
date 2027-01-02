package com.example.rona.data.repository

import com.example.rona.data.model.KartuMitos
import com.example.rona.data.model.SoalKuis
import com.example.rona.data.repository.contoh.kartuMitosContoh
import com.example.rona.data.repository.contoh.soalKuisContoh

/** Isi contoh untuk presentasi, belum disahkan dokter atau bidan. */
class FakeBelajarRepository : BelajarRepository {
    override suspend fun ambilKartuMitos(): List<KartuMitos> = kartuMitosContoh

    override suspend fun ambilSoalKuis(): List<SoalKuis> = soalKuisContoh
}
