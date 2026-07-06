package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.NetworkClient
import com.example.data.api.Surah
import com.example.data.api.SurahDetail
import com.example.data.api.Timings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

class MainViewModel : ViewModel() {
    private val _surahs = MutableStateFlow<UiState<List<Surah>>>(UiState.Loading)
    val surahs: StateFlow<UiState<List<Surah>>> = _surahs
    
    private val _prayerTimes = MutableStateFlow<UiState<Timings>>(UiState.Loading)
    val prayerTimes: StateFlow<UiState<Timings>> = _prayerTimes

    private val _surahDetail = MutableStateFlow<UiState<SurahDetail>>(UiState.Loading)
    val surahDetail: StateFlow<UiState<SurahDetail>> = _surahDetail

    init {
        fetchData()
    }

    private fun fetchData() {
        viewModelScope.launch {
            try {
                val timingsRes = NetworkClient.aladhanApi.getTimings()
                _prayerTimes.value = UiState.Success(timingsRes.data.timings)
                
                val surahRes = NetworkClient.equranApi.getSurahs()
                _surahs.value = UiState.Success(surahRes.data)
            } catch (e: Exception) {
                _prayerTimes.value = UiState.Error(e.message ?: "Unknown Error")
                _surahs.value = UiState.Error(e.message ?: "Unknown Error")
            }
        }
    }
    
    fun getSurahDetail(nomor: Int) {
        _surahDetail.value = UiState.Loading
        viewModelScope.launch {
            try {
                val res = NetworkClient.equranApi.getSurahDetail(nomor)
                _surahDetail.value = UiState.Success(res.data)
            } catch (e: Exception) {
                _surahDetail.value = UiState.Error(e.message ?: "Unknown Error")
            }
        }
    }
}
