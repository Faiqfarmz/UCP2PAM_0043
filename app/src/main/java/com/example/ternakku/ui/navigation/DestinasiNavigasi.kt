
package com.example.ternakku.ui.navigation

interface DestinasiNavigasi {
    val route: String
    val title: String
}

object Login : DestinasiNavigasi {
    override val route = "login"
    override val title = "Login"
}

object Register : DestinasiNavigasi {
    override val route = "register"
    override val title = "Register"
}

object Home : DestinasiNavigasi {
    override val route = "home"
    override val title = "Beranda"
}

object TambahHewan : DestinasiNavigasi {
    override val route = "tambah_hewan"
    override val title = "Tambah Hewan"
}

object EditHewan : DestinasiNavigasi {
    override val route = "edit_hewan/{id}"
    override val title = "Edit Hewan"

    fun createRoute(id: Int): String {
        return "edit_hewan/$id"
    }
}
