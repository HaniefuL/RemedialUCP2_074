package com.example.remedialucp2_074.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2_074.repositori.RepositoriBuku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class BukuViewModel(private val repositoriBuku: RepositoriBuku): ViewModel(){
    companion object{
        private const val TIMEOUT_MILLIS = 5_000L
    }

    val BukuUiState: StateFlow<BukuUiState> = repositoriBuku.getAllBukuWithNamaKategori()
        .filterNotNull()
        .map{ BukuUiState(listBuku = it.toList()) }
        .stateIn(scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = BukuUiState())

    data class BukuUiState(
        val listBuku: List<BukuDetail> = listOf()
    )
}