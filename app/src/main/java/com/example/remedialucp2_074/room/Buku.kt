package com.example.remedialucp2_074.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblBuku")
data class Buku(
    @PrimaryKey(autoGenerate = true)
    val id_buku: Int = 0,
    val nama_buku: String,
    val kategori_buku: String,
    val jumlah: String
)
