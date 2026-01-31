package com.example.remedialucp2_074.view.route

object DestinasiEditKategori: DestinasiNavigasi {
    override val route = "edit_kategori"
    override val tittleRes = "Edit Kategori"
    const val itemIdArg = "idKategori"
    val routeWithArgs = "$route/{$itemIdArg}"
}