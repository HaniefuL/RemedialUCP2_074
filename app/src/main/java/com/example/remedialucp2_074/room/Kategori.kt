package com.example.remedialucp2_074.room

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "tblKategori", indices = [Index(value = ["namaKategori"], unique = true)])
data class Kategori (
    @PrimaryKey(autoGenerate = true)
    val id : Int = 0,
    val namaKategori : String,
)