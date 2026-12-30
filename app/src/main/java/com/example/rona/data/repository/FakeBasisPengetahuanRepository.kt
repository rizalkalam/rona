package com.example.rona.data.repository

import com.example.rona.data.model.Jalur
import com.example.rona.data.model.Kondisi
import com.example.rona.data.model.Pertanyaan
import com.example.rona.data.model.UntukSiapa
import com.example.rona.data.pakar.AturanPakar
import com.example.rona.data.repository.contoh.aturanContoh
import com.example.rona.data.repository.contoh.jalurContoh
import com.example.rona.data.repository.contoh.kondisiContoh
import com.example.rona.data.repository.contoh.pertanyaanContoh

/** Isi contoh dari Figma. Semua nilai CF masih ilustrasi dan belum disahkan dokter atau bidan. */
class FakeBasisPengetahuanRepository : BasisPengetahuanRepository {
    override suspend fun ambilJalur(untuk: UntukSiapa): List<Jalur> =
        jalurContoh.filter { untuk in it.untuk }

    override suspend fun ambilPertanyaan(jalurId: String): List<Pertanyaan> =
        pertanyaanContoh[jalurId].orEmpty()

    override suspend fun ambilAturan(): List<AturanPakar> = aturanContoh

    override suspend fun ambilKondisi(): List<Kondisi> = kondisiContoh
}
