package com.example.remedialucp2_074.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface KategoriDao {
    @Query("SELECT * FROM tblKategori ORDER BY namaKategori ASC")
    fun getAllKategori() : Flow<List<Kategori>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertKategori(Kategori: Kategori)

    @Query("SELECT * FROM tblKategori WHERE id = :id")
    fun getOneKategori(id: Int) : Flow<Kategori>

    @Update
    suspend fun updateKategori(Kategori: Kategori)

    @Delete
    suspend fun deleteKategori(Kategori: Kategori)

    @Transaction
    @Query("SELECT * FROM tblKategori WHERE id = :idKategori")
    fun getKategoriWithBuku(idKategori: Int): Flow<KategoriWithBuku>
}