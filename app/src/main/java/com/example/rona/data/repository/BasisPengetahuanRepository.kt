package com.example.rona.data.repository

import com.example.rona.data.model.Jalur
import com.example.rona.data.model.Kondisi
import com.example.rona.data.model.Pertanyaan
import com.example.rona.data.model.UntukSiapa
import com.example.rona.data.pakar.AturanPakar

interface BasisPengetahuanRepository {
    suspend fun ambilJalur(untuk: UntukSiapa): List<Jalur>
    suspend fun ambilPertanyaan(jalurId: String): List<Pertanyaan>
    suspend fun ambilAturan(): List<AturanPakar>
    suspend fun ambilKondisi(): List<Kondisi>
}
