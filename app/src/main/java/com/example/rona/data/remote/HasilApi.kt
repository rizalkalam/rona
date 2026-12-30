package com.example.rona.data.remote

import androidx.annotation.StringRes
import com.example.rona.R
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.serialization.SerializationException
import retrofit2.HttpException

sealed interface HasilApi<out T> {
    data class Berhasil<T>(val data: T) : HasilApi<T>

    /** Kuncinya nama kolom di server: nama_panggilan, email, password. */
    data class IsianSalah(val pesan: Map<String, String>) : HasilApi<Nothing>
    data class Gagal(@StringRes val pesan: Int) : HasilApi<Nothing>
}

suspend fun <T> panggilApi(blok: suspend () -> T): HasilApi<T> = try {
    HasilApi.Berhasil(blok())
} catch (e: CancellationException) {
    throw e
} catch (e: HttpException) {
    when (e.code()) {
        401 -> HasilApi.Gagal(R.string.masuk_salah)
        422 -> {
            val isi = runCatching {
                jsonApi.decodeFromString<KesalahanResponse>(
                    e.response()?.errorBody()?.string().orEmpty()
                )
            }.getOrDefault(KesalahanResponse())
            val pesan = isi.errors.mapNotNull { (kolom, daftar) ->
                daftar.firstOrNull()?.let { kolom to it }
            }.toMap()
            if (pesan.isEmpty()) HasilApi.Gagal(R.string.akun_server_bermasalah)
            else HasilApi.IsianSalah(pesan)
        }
        429 -> HasilApi.Gagal(R.string.akun_terlalu_sering)
        else -> HasilApi.Gagal(R.string.akun_server_bermasalah)
    }
} catch (_: IOException) {
    HasilApi.Gagal(R.string.masuk_gagal)
} catch (_: SerializationException) {
    HasilApi.Gagal(R.string.akun_server_bermasalah)
}
