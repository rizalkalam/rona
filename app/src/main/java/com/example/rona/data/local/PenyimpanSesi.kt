package com.example.rona.data.local

import com.example.rona.data.model.Sesi

interface PenyimpanSesi {
    suspend fun baca(): Sesi?
    suspend fun simpan(sesi: Sesi)
    suspend fun hapus()
}
