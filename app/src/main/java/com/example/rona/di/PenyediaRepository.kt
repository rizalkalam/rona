package com.example.rona.di

import android.content.Context
import com.example.rona.BuildConfig
import com.example.rona.data.local.DataStoreSesi
import com.example.rona.data.remote.AkunApi
import com.example.rona.data.remote.buatRetrofit
import com.example.rona.data.repository.AkunRepository
import com.example.rona.data.repository.ApiAkunRepository
import com.example.rona.data.repository.ArtikelRepository
import com.example.rona.data.repository.BasisPengetahuanRepository
import com.example.rona.data.repository.BelajarRepository
import com.example.rona.data.repository.FakeArtikelRepository
import com.example.rona.data.repository.FakeBasisPengetahuanRepository
import com.example.rona.data.repository.FakeBelajarRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

/** Satu tempat untuk memilih repository tiruan atau asli. */
object PenyediaRepository {
    lateinit var akun: AkunRepository
        private set
    val artikel: ArtikelRepository = FakeArtikelRepository()
    val belajar: BelajarRepository = FakeBelajarRepository()
    val basisPengetahuan: BasisPengetahuanRepository = FakeBasisPengetahuanRepository()

    fun pasang(context: Context) {
        val api = buatRetrofit(BuildConfig.API_BASE_URL) { akun.sesi.value?.token }
            .create(AkunApi::class.java)
        akun = ApiAkunRepository(
            api,
            DataStoreSesi(context.applicationContext),
            CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
        )
    }
}
