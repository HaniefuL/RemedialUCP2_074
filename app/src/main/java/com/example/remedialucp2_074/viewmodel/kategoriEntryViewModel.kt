package com.example.remedialucp2_074.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.remedialucp2_074.repositori.RepositoriKategori

class KategoriEntryViewModel(private val repositoriKategori: RepositoriKategori): ViewModel() {
    var uiStateKategori by mutableStateOf(UIStateKategori())
        private set

    private fun validasiInput(uiState: DetailKategori = uiStateKategori.detailKategori): Boolean{
        return with(uiState) {
            namaKategori.isNotBlank()
        }
    }

    fun updateUiState(detailKategori: DetailKategori){
        uiState =
            UIStateKategori(detailKategori = detailKategori, isEntryValid = validasiInput(detailKategori))
    }

    suspend fun saveKategori() {
        if(validasiInput()) {
            repositoriKategori.insertKategori(uiStateKategori.detailKategori.toKategori())
        }
    }
}

data class UIStateKategori(
    val detailKategori: DetailKategori = DetailKategori(),
    val isEntryValid: Boolean = false
)

data class DetailProgramStudi(
    val id: Int = 0,
    val namaProgramStudi: String = ""
)

fun DetailProgramStudi.toProgramStudi(): ProgramStudi = ProgramStudi(
    id = id,
    namaProgramStudi = namaProgramStudi
)

fun ProgramStudi.toUiStateProgramStudi(isEntryValid: Boolean = false): UIStateProgramStudi = UIStateProgramStudi(
    detailProgramStudi = this.toDetailProgramStudi(),
    isEntryValid =  isEntryValid
)

fun ProgramStudi.toDetailProgramStudi(): DetailProgramStudi = DetailProgramStudi(
    id = id,
    namaProgramStudi = namaProgramStudi
)