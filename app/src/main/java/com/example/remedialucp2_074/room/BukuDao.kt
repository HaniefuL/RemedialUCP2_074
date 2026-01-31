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
interface BukuDao {
    @Query("SELECT * FROM tblBuku ORDER BY nama_buku ASC")
    fun getAllBuku() : Flow<List<Buku>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBuku(buku: Buku) // Parameter diubah

    @Query("SELECT * FROM tblBuku WHERE id_buku = :id")
    fun getOneBuku(id: Int) : Flow<Buku>

    @Update
    suspend fun updateBuku(buku: Buku) // Parameter diubah

    @Delete
    suspend fun deleteBuku(buku: Buku) // Parameter diubah

    @Transaction
    @Query("SELECT * FROM tblBuku WHERE kategori_buku = :idKategori")
    fun getBukuByKategori(idKategori: Int) : Flow<List<Buku>>

    @Query("""
        SELECT 
            b.id_buku, 
            b.nama_buku, 
            b.kategori_buku, 
            b.jumlah, 
            k.namaKategori AS nama_kategori 
        FROM tblBuku b
        LEFT JOIN tblKategori k ON b.kategori_buku = k.id
    """)
    fun getAllBukuWithKategori(): Flow<List<BukuDetail>>
}
