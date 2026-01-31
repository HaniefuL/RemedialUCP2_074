package com.example.remedialucp2_074.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(
    entities = [Kategori::class, Buku::class],
    version = 1,
    exportSchema = false
)
abstract class DatabaseKategori : RoomDatabase() {
    abstract fun KategoriDao(): KategoriDao
    abstract fun BukuDao(): BukuDao

    companion object {
        @Volatile
        private var Instance: DatabaseKategori? = null

        fun getDatabase(context: Context): DatabaseKategori {
            return(Instance?: synchronized(this){
                Room.databaseBuilder(
                    context,
                    DatabaseKategori::class.java,
                    "kategori_database"
                ).build().also { Instance = it }
            })
        }
    }
}
