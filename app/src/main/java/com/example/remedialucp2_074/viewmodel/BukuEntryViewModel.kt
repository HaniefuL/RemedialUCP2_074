package com.example.remedialucp2_074.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class BukuEntryViewModel(
    private val repositoriBuku: RepositoriBuku,
    private val repositoriKategori: RepositoriKategori): ViewModel() {
    var uiStateMataKuliah by mutableStateOf(UIStateMataKuliah())
        private set

    val dataKategori: StateFlow<List<Kategori>> =
        repositoriKategori.getAllKategoriStream()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = listOf()
            )

    private fun validasiInput(uiState: DetailMataKuliah = uiStateMataKuliah.detailMataKuliah): Boolean {
        return with(uiState) {
            namaMataKuliah.isNotBlank() &&
                    jumlahBuku.isNotBlank() &&
                    jumlahBuku.all { it.isDigit() } &&
                    idKategori.isNotBlank() &&
                    Namapengarang.isNotBlank()
        }
    }

    fun updateUiState(detailMataKuliah: DetailMataKuliah){
        uiStateMataKuliah =
            UIStateMataKuliah(detailMataKuliah = detailMataKuliah, isEntryValid = validasiInput(detailMataKuliah))
    }

    suspend fun saveMataKuliah() {
        if (validasiInput()) {
            val mataKuliahEntity = uiStateMataKuliah.detailMataKuliah.toMataKuliah().copy(
                tanggalUpdate = System.currentTimeMillis()
            )

            repositoriMataKuliah.insertMataKuliah(mataKuliahEntity)
        }
    }
}

data class UIStateMataKuliah(
    val detailMataKuliah: DetailMataKuliah = DetailMataKuliah(),
    val isEntryValid: Boolean = false
)

data class DetailMataKuliah(
    val id: Int = 0,
    val namaBuku: String = "",
    val jumlahBUku: String = "",
    val namapengarang: String = "",
    val idKategori: String = "",
    val tanggalUpdate: Long = 0
)

fun DetailMataKuliah.toMataKuliah(): Buku = Buku(
    id = id,
    namaMataKuliah = namaMataKuliah,
    jumlahSKS = jumlahSKS.toIntOrNull() ?: 0,
    namapengarang = namapengarang,
    idKategori = idKategori.toIntOrNull() ?: 0,
    tanggalUpdate = System.currentTimeMillis()
)

fun Buku.toUiStateMataKuliah(isEntryValid: Boolean = false): UIStateMataKuliah = UIStateMataKuliah(
    detailMataKuliah = this.toDetailMataKuliah(),
    isEntryValid =  isEntryValid
)

fun MataKuliah.toDetailMataKuliah(): DetailMataKuliah = DetailMataKuliah(
    id = id,
    namaBuku = namaMataKuliah,
    jumlahBuku = jumlahSKS.toString(),
    namapengarang = namapengarang,
    idKategori = idKategori.toString(),
    tanggalUpdate = tanggalUpdate
)