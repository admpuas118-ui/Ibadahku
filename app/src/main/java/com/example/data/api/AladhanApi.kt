package com.example.data.api

import com.squareup.moshi.JsonClass
import retrofit2.http.GET
import retrofit2.http.Query

@JsonClass(generateAdapter = true)
data class AladhanResponse(
    val code: Int,
    val data: AladhanData
)

@JsonClass(generateAdapter = true)
data class AladhanData(
    val timings: Timings
)

@JsonClass(generateAdapter = true)
data class Timings(
    val Fajr: String,
    val Sunrise: String,
    val Dhuhr: String,
    val Asr: String,
    val Maghrib: String,
    val Isha: String
)

interface AladhanApi {
    @GET("timingsByCity")
    suspend fun getTimings(
        @Query("city") city: String = "Jakarta",
        @Query("country") country: String = "Indonesia",
        @Query("method") method: Int = 11 // 11 is Majlis Ugama Islam Singapura, often used in SEA or 20 for Kemenag
    ): AladhanResponse
}
