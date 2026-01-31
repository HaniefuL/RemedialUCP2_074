package com.example.remedialucp2_074.room

import androidx.room.Embedded
import androidx.room.Relation

data class KategoriWithBuku(
    @Embedded val Kategori: Kategori,
    @Relation(
        parentColumn = "id",
        entityColumn = "kategori_buku"
    )
    val daftarBuku: List<Buku>
)
