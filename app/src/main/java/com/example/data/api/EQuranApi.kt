package com.example.data.api

import com.squareup.moshi.JsonClass
import retrofit2.http.GET
import retrofit2.http.Path

@JsonClass(generateAdapter = true)
data class SurahListResponse(
    val code: Int,
    val data: List<Surah>
)

@JsonClass(generateAdapter = true)
data class Surah(
    val nomor: Int,
    val nama: String,
    val namaLatin: String,
    val jumlahAyat: Int,
    val tempatTurun: String,
    val arti: String
)

@JsonClass(generateAdapter = true)
data class SurahDetailResponse(
    val code: Int,
    val data: SurahDetail
)

@JsonClass(generateAdapter = true)
data class SurahDetail(
    val nomor: Int,
    val nama: String,
    val namaLatin: String,
    val jumlahAyat: Int,
    val ayat: List<Ayat>
)

@JsonClass(generateAdapter = true)
data class Ayat(
    val nomorAyat: Int,
    val teksArab: String,
    val teksLatin: String,
    val teksIndonesia: String
)

interface EQuranApi {
    @GET("surat")
    suspend fun getSurahs(): SurahListResponse
    
    @GET("surat/{nomor}")
    suspend fun getSurahDetail(@Path("nomor") nomor: Int): SurahDetailResponse
}
