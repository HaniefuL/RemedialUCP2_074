package com.example.remedialucp2_074.view.route

object DestinasiEditBuku: DestinasiNavigasi {
    override val route = "edit_buku"
    override val tittleRes = "Edit Buku"
    const val itemIdArg = "idBuku"
    val routeWithArgs = "$route/{$itemIdArg}"
}