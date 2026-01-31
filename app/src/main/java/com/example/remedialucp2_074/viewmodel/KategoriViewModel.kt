package com.example.remedialucp2_074.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2_074.repositori.RepositoriKategori
import com.example.remedialucp2_074.room.Kategori
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class KategoriViewModel(private val repositoriKategori: RepositoriKategori): ViewModel(){
    companion object{
        private const val TIMEOUT_MILLIS = 5_000L
    }

    val KategoriUiState: StateFlow<KategoriUiState> = repositoriKategori.getAllKategoriStream()
        .filterNotNull()
        .map{ KategoriUiState(listKategori = it.toList()) }
        .stateIn(scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = KategoriUiState())

    data class KategoriUiState(
        val listKategori: List<Kategori> = listOf()
    )
}
