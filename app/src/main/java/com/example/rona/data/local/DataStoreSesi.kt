package com.example.rona.data.local

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import android.util.Log
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.rona.data.model.Sesi
import java.io.IOException
import java.security.GeneralSecurityException
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import kotlinx.coroutines.flow.first

private val Context.sesiStore by preferencesDataStore(name = "sesi")

private val KunciToken = stringPreferencesKey("token")
private val KunciNama = stringPreferencesKey("nama_panggilan")
private val KunciEmail = stringPreferencesKey("email")

private const val ALIAS = "rona_sesi"
private const val TRANSFORMASI = "AES/GCM/NoPadding"
private const val PANJANG_IV = 12

/** Token disimpan terenkripsi dengan kunci yang tidak bisa keluar dari Android Keystore. */
class DataStoreSesi(private val context: Context) : PenyimpanSesi {
    override suspend fun baca(): Sesi? = try {
        val isi = context.sesiStore.data.first()
        isi[KunciToken]?.let { token ->
            Sesi(buka(token), isi[KunciNama].orEmpty(), isi[KunciEmail].orEmpty())
        }
    } catch (e: IOException) {
        gagal(e)
    } catch (e: GeneralSecurityException) {
        gagal(e)
    } catch (e: IllegalArgumentException) {
        gagal(e)
    }

    override suspend fun simpan(sesi: Sesi) {
        context.sesiStore.edit {
            it[KunciToken] = kunci(sesi.token)
            it[KunciNama] = sesi.namaPanggilan
            it[KunciEmail] = sesi.email
        }
    }

    override suspend fun hapus() {
        context.sesiStore.edit { it.clear() }
    }

    // Sesi yang tidak terbaca dianggap belum masuk. Isinya tidak ikut ditulis ke log
    private fun gagal(e: Exception): Sesi? {
        Log.w("DataStoreSesi", "Sesi tidak bisa dibaca: ${e.javaClass.simpleName}")
        return null
    }

    private fun kunci(teks: String): String {
        val sandi = Cipher.getInstance(TRANSFORMASI)
        sandi.init(Cipher.ENCRYPT_MODE, ambilKunci())
        return Base64.encodeToString(sandi.iv + sandi.doFinal(teks.toByteArray()), Base64.NO_WRAP)
    }

    private fun buka(teks: String): String {
        val byte = Base64.decode(teks, Base64.NO_WRAP)
        val sandi = Cipher.getInstance(TRANSFORMASI)
        sandi.init(Cipher.DECRYPT_MODE, ambilKunci(), GCMParameterSpec(128, byte, 0, PANJANG_IV))
        return String(sandi.doFinal(byte, PANJANG_IV, byte.size - PANJANG_IV))
    }

    private fun ambilKunci(): SecretKey {
        val gudang = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (gudang.getKey(ALIAS, null) as? SecretKey)?.let { return it }
        val pembuat =
            KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        pembuat.init(
            KeyGenParameterSpec.Builder(
                ALIAS,
                KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
            )
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .build()
        )
        return pembuat.generateKey()
    }
}
