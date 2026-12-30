# Sambungan ke backend

Backend sudah online sejak 30 Desember 2026. Yang sudah tersedia: **daftar, masuk, dan keluar**. Dokumen ini untuk mengganti `FakeAkunRepository` dengan server sungguhan di Android Studio.

Alamat dasar: `https://rona.uiiruang.my.id/api/v1/`

Garis miring di akhir wajib ada, dan path di `AkunApi` tidak boleh diawali garis miring. Kalau tidak, Retrofit membuang `/api/v1`.

## Endpoint

| Fitur | Method dan path | Status |
|---|---|---|
| Daftar | `POST auth/daftar` | Sudah ada |
| Masuk | `POST auth/masuk` | Sudah ada |
| Keluar | `POST auth/keluar`, butuh token | Sudah ada |
| Lihat dan ubah profil | `GET` dan `PATCH profil` | Belum, pakai data tiruan |
| Lupa kata sandi | `POST auth/lupa-sandi` | Belum, pakai data tiruan |
| Hapus akun | `DELETE profil` | Belum |
| Konten edukasi | `GET konten` | Belum, pakai data di dalam aplikasi |

Path dan metodenya sudah dicek ke server pada 31 Desember 2026. Bentuk permintaan dan jawabannya mengikuti `openapi.yaml` di dokumen backend, tetapi belum dicocokkan dengan jawaban server yang sebenarnya.

## 1. Pasang library

Tambahkan ke `gradle/libs.versions.toml` lewat PR terpisah, karena file itu dipakai semua orang:

| Library | Dipakai untuk |
|---|---|
| `com.squareup.retrofit2:retrofit` | Memanggil API |
| `com.squareup.retrofit2:converter-kotlinx-serialization` | Mengubah JSON menjadi data class. Versinya sama dengan Retrofit |
| `org.jetbrains.kotlinx:kotlinx-serialization-json` | JSON |
| Plugin `org.jetbrains.kotlin.plugin.serialization` | Membaca `@Serializable`. Versinya sama dengan Kotlin |

Kode di bawah sudah dicoba dengan Retrofit 3.0.0 dan kotlinx-serialization 1.9.0, tetapi belum di dalam proyek Android rona.

## 2. Izin dan alamat

Di `AndroidManifest.xml`:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

Di `app/build.gradle.kts`:

```kotlin
android {
    defaultConfig {
        buildConfigField("String", "API_BASE_URL", "\"https://rona.uiiruang.my.id/api/v1/\"")
    }
    buildFeatures {
        buildConfig = true
    }
}
```

Setelah **Sync Now** dan sekali build, alamatnya dibaca lewat `BuildConfig.API_BASE_URL`. Karena sudah HTTPS, `usesCleartextTraffic` tidak perlu dinyalakan. Emulator dan HP sungguhan memakai alamat yang sama.

## 3. Kode di `data/remote`

**`AkunApi.kt`**

```kotlin
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

@Serializable
data class DaftarRequest(
    @SerialName("nama_panggilan") val namaPanggilan: String,
    val email: String,
    val password: String,
)

@Serializable
data class MasukRequest(val email: String, val password: String)

@Serializable
data class SesiResponse(val token: String, val user: UserResponse)

@Serializable
data class UserResponse(
    val id: Long,
    @SerialName("nama_panggilan") val namaPanggilan: String,
    val email: String,
)

@Serializable
data class KesalahanResponse(
    val message: String = "",
    val errors: Map<String, List<String>> = emptyMap(),
)

interface AkunApi {
    @POST("auth/daftar")
    suspend fun daftar(@Body body: DaftarRequest): SesiResponse

    @POST("auth/masuk")
    suspend fun masuk(@Body body: MasukRequest): SesiResponse

    @POST("auth/keluar")
    suspend fun keluar(): Response<Unit>
}
```

**`KlienApi.kt`**

```kotlin
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

val jsonApi = Json { ignoreUnknownKeys = true }

/** [ambilToken] membaca token yang sudah dimuat ke memori, bukan langsung dari DataStore. */
fun buatRetrofit(baseUrl: String, ambilToken: () -> String?): Retrofit {
    val klien = OkHttpClient.Builder()
        .addInterceptor { rantai ->
            val permintaan = rantai.request().newBuilder()
                .header("Accept", "application/json")
            ambilToken()?.let { permintaan.header("Authorization", "Bearer $it") }
            rantai.proceed(permintaan.build())
        }
        .build()

    return Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(klien)
        .addConverterFactory(jsonApi.asConverterFactory("application/json".toMediaType()))
        .build()
}
```

**`HasilApi.kt`**

```kotlin
import kotlin.coroutines.cancellation.CancellationException
import retrofit2.HttpException
import java.io.IOException

sealed interface HasilApi<out T> {
    data class Berhasil<T>(val data: T) : HasilApi<T>
    data class IsianSalah(val pesan: Map<String, String>) : HasilApi<Nothing>
    data class Gagal(val pesan: String) : HasilApi<Nothing>
}

suspend fun <T> panggilApi(blok: suspend () -> T): HasilApi<T> = try {
    HasilApi.Berhasil(blok())
} catch (e: CancellationException) {
    throw e
} catch (e: HttpException) {
    val isi = runCatching {
        jsonApi.decodeFromString<KesalahanResponse>(e.response()?.errorBody()?.string().orEmpty())
    }.getOrDefault(KesalahanResponse())
    when (e.code()) {
        422 -> HasilApi.IsianSalah(isi.errors.mapValues { it.value.first() })
        401 -> HasilApi.Gagal(isi.message.ifBlank { "Email atau kata sandi salah." })
        429 -> HasilApi.Gagal("Terlalu banyak percobaan. Tunggu sebentar, lalu coba lagi.")
        else -> HasilApi.Gagal("Server sedang bermasalah. Coba lagi nanti.")
    }
} catch (e: IOException) {
    HasilApi.Gagal("Tidak bisa terhubung. Periksa internetmu, lalu coba lagi.")
}
```

Tambahkan baris `package` sesuai nama package proyek.

## 4. Repository

`ApiAkunRepository` memakai interface `AkunRepository` yang sama dengan data tiruan, jadi layar dan ViewModel tidak berubah:

- **Daftar dan masuk:** kalau berhasil, simpan `token`, `namaPanggilan`, dan `email` di DataStore, lalu buka Beranda. Daftar langsung dianggap masuk.
- **Keluar:** kirim `auth/keluar`, lalu **selalu** hapus sesi di HP, walaupun internet mati atau server menjawab 401.
- **Aplikasi dibuka:** kalau token ada, langsung ke Beranda.
- **Permintaan bertoken menjawab 401:** hapus sesi dan kembali ke Masuk.
- Fungsi yang endpoint-nya belum ada tetap memakai data tiruan.

Token harus tersimpan terenkripsi, dan `allowBackup` diubah ke `false` sebelum aplikasi memakai akun sungguhan.

## 5. Pesan di layar

| Jawaban server | Yang tampil |
|---|---|
| `IsianSalah` (422) | Pesan di bawah kolomnya. Kuncinya `nama_panggilan`, `email`, dan `password` |
| `Gagal` | Satu pesan umum di atas tombol |
| Sedang memuat | Tombol dinonaktifkan supaya tidak terkirim dua kali |

Periksa isian di HP dulu: nama maksimal 50 karakter, format email benar, dan kata sandi 8–72 karakter.

## 6. Coba di Android Studio

- [ ] Daftar dengan email contoh `@example.com`, lalu Beranda menyapa dengan nama yang benar
- [ ] Daftar lagi dengan email yang sama, lalu pesan muncul di bawah kolom email
- [ ] Masuk dengan kata sandi salah, lalu muncul satu pesan umum
- [ ] Tutup dan buka lagi aplikasinya, lalu Beranda langsung tampil
- [ ] Keluar, lalu layar Masuk tampil dan sesi terhapus
- [ ] Nyalakan mode pesawat, lalu muncul pesan tidak bisa terhubung

Server ini dipakai bersama. Jangan memakai kata sandi asli, dan jangan mencoba kata sandi salah berkali-kali karena ada batas percobaan.

## Jangan dikirim ke server

Usia, jenis kelamin, jawaban, hasil cek risiko, pengingat, skor kuis, dan artikel yang dibaca. Semua tetap di HP. Jangan memasang pencatat isi permintaan (`HttpLoggingInterceptor` level `BODY`), karena kata sandi dan token ikut tercatat di Logcat.
