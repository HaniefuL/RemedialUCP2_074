package com.example.remedialucp2_074.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2_074.view.route.DestinasiEditKategori
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class KategoriEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriKategori: RepositoriKategori
): ViewModel(){
    var uiStateKategori by mutableStateOf(UIStateKategori())
        private set

    private val idKategori: Int = checkNotNull(savedStateHandle[DestinasiEditKategori.itemIdArg])
    init {
        viewModelScope.launch{
            uiStateKategori = repositoriKategori.getOneKategoriStream(idKategori)
                .filterNotNull()
                .first()
                .toUiStateKategori(true)
        }
    }

    fun updateUiState(detailKategori: DetailKategori){
        uiStateKategori =
            UIStateKategori(detailKategori = detailKategori, isEntryValid = validasiInput(detailKategori))
    }

    suspend fun deleteKategori(){
        repositoriKategori.deleteKategori(uiStateKategori.detailKategori.toKategori())
    }

    private fun validasiInput(uiState: DetailKategori = uiStateKategori.detailKategori): Boolean {
        return with(uiState){
            namaKategori.isNotBlank()
        }
    }

    suspend fun updateKategori(){
        if(validasiInput(uiStateKategori.detailKategori)) {
            repositoriKategori.updateKategori(uiStateKategori.detailKategori.toKategori())
        }
    }
}