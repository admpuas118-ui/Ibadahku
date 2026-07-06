package com.example.data

data class Doa(
    val title: String,
    val arabic: String,
    val latin: String,
    val translation: String
)

object DoaRepository {
    val doaHarian = listOf(
        Doa("Doa Sebelum Tidur", "بِسْمِكَ اللّٰهُمَّ اَحْيَا وَاَمُوْتُ", "Bismikallaahumma ahyaa wa amuutu", "Dengan nama-Mu ya Allah aku hidup dan mati."),
        Doa("Doa Bangun Tidur", "اَلْحَمْدُ لِلّٰهِ الَّذِىْ اَحْيَانَا بَعْدَ مَا اَمَاتَنَا وَاِلَيْهِ النُّشُوْرُ", "Alhamdu lillaahil ladzii ahyaanaa ba'da maa amaatanaa wa ilaihin nusyuur", "Segala puji bagi Allah yang menghidupkan kami kembali setelah mematikan kami."),
        Doa("Doa Sebelum Makan", "اَللّٰهُمَّ بَارِكْ لَنَا فِيْمَا رَزَقْتَنَا وَقِنَا عَذَابَ النَّارِ", "Allaahumma baarik lanaa fiimaa razaqtanaa waqinaa 'adzaaban naar", "Ya Allah, berkahilah kami dalam rezeki yang telah Engkau berikan kepada kami dan peliharalah kami dari siksa api neraka."),
        Doa("Doa Sesudah Makan", "اَلْحَمْدُ لِلّٰهِ الَّذِىْ اَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِيْنَ", "Alhamdu lillaahil ladzii ath'amanaa wa saqaanaa wa ja'alanaa muslimiin", "Segala puji bagi Allah yang telah memberi makan dan minum kepada kami dan menjadikan kami orang-orang muslim.")
    )
    
    val tahlil = listOf(
        Doa("1. Pengantar Tawasul", "اِلَى حَضْرَةِ النَّبِيِّ الْمُصْطَفَى صَلَّى اللّٰهُ عَلَيْهِ وَسَلَّمَ...", "Ilaa hadhratin nabiyyil mushtha-faa shalallahu 'alaihi wasallam...", "Dengan menyebut nama Allah Yang Maha Pengasih lagi Maha Penyayang. Kepada yang terhormat Nabi Muhammad SAW..."),
        Doa("2. Membaca Surat Al-Ikhlas (3x)", "قُلْ هُوَ اللّٰهُ اَحَدٌ...", "Qul huwallahu ahad...", "Katakanlah: Dialah Allah, Yang Maha Esa..."),
        Doa("3. Membaca Surat Al-Falaq", "قُلْ اَعُوْذُ بِرَبِّ الْفَلَقِ...", "Qul a'uudzu birabbil falaq...", "Katakanlah: Aku berlindung kepada Tuhan Yang Menguasai subuh..."),
        Doa("4. Membaca Surat An-Nas", "قُلْ اَعُوْذُ بِرَبِّ النَّاسِ...", "Qul a'uudzu birabbin naas...", "Katakanlah: Aku berlindung kepada Tuhan (yang memelihara dan menguasai) manusia..."),
        Doa("5. Kalimat Tahlil (33x / 100x)", "لَااِلٰهَ اِلَّا اللّٰهُ", "Laa ilaaha illallaah", "Tiada Tuhan selain Allah")
    )
}
