package com.example.remedialucp2_074.repositori

import android.app.Application
import android.content.Context
import com.example.remedialucp2_074.room.DatabaseKategori

interface ContainerApp{
    val repositoriKategori: RepositoriKategori
    val repositoriBuku: RepositoriBuku
}

class ContainerDataApp(private val context: Context): ContainerApp{
    override val repositoriKategori: RepositoriKategori by lazy{
        OfflineRepositoriKategori(
            DatabaseKategori.getDatabase(context).KategoriDao()
        )
    }

    override val repositoriBuku: RepositoriBuku by lazy{
        OfflineRepositoriBuku(
            DatabaseKategori.getDatabase(context).BukuDao()
        )
    }
}

class AplikasiProdi : Application(){
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataApp(this)
    }
}
