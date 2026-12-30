package com.example.rona.data.remote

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
