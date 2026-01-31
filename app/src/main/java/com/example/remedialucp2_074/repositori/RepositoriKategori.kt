package com.example.remedialucp2_074.repositori

interface RepositoriKategori{
    fun getAllKategoriStream(): Flow<List<Kategori>>
    suspend fun insertKategori(Kategori: Kategori)
    fun getOneKategoriStream(id: Int): Flow<Kategori?>
    suspend fun updateKategori(Kategori: Kategori)
    suspend fun deleteKategori(Kategori: Kategori)
    fun getKategoriWithBukuStream(idKategori: Int): Flow<KategoriWithBuku>
}

class OfflineRepositoriKategori(
    private val KategoriDao: KategoriDao
): RepositoriKategori {
    override fun getAllKategoriStream(): Flow<List<Kategori>> = KategoriDao.getAllKategori()
    override suspend fun insertKategori(Kategori: Kategori) = KategoriDao.insertKategori(Kategori)
    override fun getOneKategoriStream(id: Int): Flow<Kategori?> = KategoriDao.getOneKategori(id)
    override suspend fun updateKategori(Kategori: Kategori) = KategoriDao.updateKategori(Kategori)
    override suspend fun deleteKategori(Kategori: Kategori) = KategoriDao.deleteKategori(Kategori)
    override fun getKategoriWithBukuStream(idKategori: Int): Flow<KategoriWithBuku> = KategoriDao.getKategoriWithBuku(idKategori)
}