package com.example.remedialucp2_074.repositori

import com.example.remedialucp2_074.room.Buku
import com.example.remedialucp2_074.room.BukuDao
import com.example.remedialucp2_074.room.BukuDetail
import kotlinx.coroutines.flow.Flow


interface RepositoriBuku {
    fun getAllBukuStream(): Flow<List<Buku>>
    suspend fun insertBuku(buku: Buku)
    fun getOneBukuStream(id: Int): Flow<Buku?>
    suspend fun updateBuku(buku: Buku)
    suspend fun deleteBuku(buku: Buku)
    fun getBukuByKategoriStream(idKategori: Int): Flow<List<Buku>>
    fun getAllBukuWithKategori(): Flow<List<BukuDetail>>
}

class OfflineRepositoriBuku(
    private val bukuDao: BukuDao
): RepositoriBuku {
    override fun getAllBukuStream(): Flow<List<Buku>> = bukuDao.getAllBuku()
    override suspend fun insertBuku(buku: Buku) = bukuDao.insertBuku(buku)
    override fun getOneBukuStream(id: Int): Flow<Buku?> = bukuDao.getOneBuku(id)
    override suspend fun updateBuku(buku: Buku) = bukuDao.updateBuku(buku)
    override suspend fun deleteBuku(buku: Buku) = bukuDao.deleteBuku(buku)
    override fun getBukuByKategoriStream(idKategori: Int): Flow<List<Buku>> = bukuDao.getBukuByKategori(idKategori)
    override fun getAllBukuWithKategori(): Flow<List<BukuDetail>> = bukuDao.getAllBukuWithKategori()
}
