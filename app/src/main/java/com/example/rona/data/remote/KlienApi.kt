package com.example.rona.data.remote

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
