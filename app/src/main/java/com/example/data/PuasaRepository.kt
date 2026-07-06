package com.example.data

data class Puasa(
    val title: String,
    val dateInfo: String,
    val description: String
)

object PuasaRepository {
    val puasaSunnah = listOf(
        Puasa("Puasa Senin-Kamis", "Setiap hari Senin dan Kamis", "Puasa sunnah yang rutin dilakukan Rasulullah SAW karena pada hari tersebut amal ibadah diangkat."),
        Puasa("Puasa Ayyamul Bidh", "13, 14, 15 setiap bulan Hijriah", "Puasa pertengahan bulan yang pahalanya seperti berpuasa sepanjang tahun."),
        Puasa("Puasa Asyura", "10 Muharram", "Menghapus dosa setahun yang lalu."),
        Puasa("Puasa Tasu'a", "9 Muharram", "Puasa sehari sebelum Asyura untuk menyelisihi kebiasaan Yahudi."),
        Puasa("Puasa Arafah", "9 Dzulhijjah", "Bagi yang tidak menunaikan ibadah haji, dapat menghapus dosa dua tahun (yang lalu dan akan datang)."),
        Puasa("Puasa Syawal", "6 hari di bulan Syawal", "Barangsiapa berpuasa Ramadhan lalu mengiringinya dengan puasa 6 hari di bulan Syawal, maka pahalanya seperti berpuasa setahun penuh."),
        Puasa("Puasa Daud", "Sehari puasa, sehari tidak", "Puasa yang paling dicintai Allah, dipraktikkan oleh Nabi Daud AS.")
    )
}
