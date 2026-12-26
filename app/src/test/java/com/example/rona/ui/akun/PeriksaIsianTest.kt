package com.example.rona.ui.akun

import com.example.rona.R
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PeriksaIsianTest {
    @Test
    fun emailKosongDitolak() = assertEquals(R.string.akun_email_kosong, periksaEmail(""))

    @Test
    fun formatEmailSalahDitolak() {
        listOf("nama", "nama@", "nama@email", "@email.com", "na ma@email.com", "nama@email.").forEach {
            assertEquals(it, R.string.akun_email_salah, periksaEmail(it))
        }
    }

    @Test
    fun emailBenarDiterima() {
        listOf("nama@email.com", "nama.kedua@kampus.ac.id").forEach { assertNull(it, periksaEmail(it)) }
    }

    @Test
    fun kataSandiKosongDitolak() {
        assertEquals(R.string.akun_kata_sandi_kosong, periksaKataSandi(""))
        assertNull(periksaKataSandi("rahasia"))
    }
}
