package com.example.remedialucp2_074.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2_074.repositori.RepositoriBuku
import com.example.remedialucp2_074.repositori.RepositoriKategori
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BukuEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriBuku: RepositoriBuku,
    private val repositoriKategori: RepositoriKategori
): ViewModel() {

    // 1. Inisialisasi State UI
    var uiStateBuku by mutableStateOf(UIStateBuku())
        private set

    // 2. Aliran data Program Studi untuk Dropdown
    val dataKategori: StateFlow<List<Kategori>> =
        repositoriProgramStudi.getAllKategoriStream()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = listOf()
            )

    // 3. Mengambil ID dari SavedStateHandle (Pastikan key sesuai dengan Navigasi)
    private val idBuku: Int = checkNotNull(savedStateHandle[DestinasiEditBuku.itemIdArg])

    // 4. Mengambil data lama saat halaman dibuka
    init {
        viewModelScope.launch {
            uiStateBuku = repositoriBuku.getOneBukuStream(idBuku)
                .filterNotNull()
                .first()
                .toUiStateBuku(isEntryValid = true)
        }
    }

    // 5. Fungsi Update UI State saat user mengetik
    fun updateUiState(detailBuku: DetailBuku) {
        uiStateBuku = UIStateBuku(
            detailBuku = detailBuku,
            isEntryValid = validasiInput(detailBuku)
        )
    }

    // 6. Fungsi Simpan Perubahan (Update)
    suspend fun updateBuku() {
        if (validasiInput()) {
            val BukuEntity = uiStateBuku.detailBuku.toBuku().copy(
                tanggalUpdate = System.currentTimeMillis()
            )
            repositoriBuku.updateBuku(BukuEntity)
        }
    }

    // 7. Fungsi Hapus
    suspend fun deleteBuku() {
        repositoriBuku.deleteBuku(uiStateBuku.detailBuku.toBuku())
    }

    // 8. Logika Validasi
    private fun validasiInput(uiState: DetailBuku = uiStateBuku.detailBuku): Boolean {
        return with(uiState) {
            judulBuku.isNotBlank() &&
                    jumlahBuku.isNotBlank() &&
                    jumlahBuku.all { it.isDigit() } &&
                    idKategori.isNotBlank() &&
                    idKategori != "0" &&
                    pengarang.isNotBlank()
        }
    }
}