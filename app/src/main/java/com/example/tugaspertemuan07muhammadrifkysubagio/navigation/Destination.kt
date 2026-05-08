package com.example.tugaspertemuan07muhammadrifkysubagio.navigation

import com.example.tugaspertemuan07muhammadrifkysubagio.R

// Semua halaman/rute didefinisikan di sini
sealed class Destination (val route: String, val icon: Int, val title: String){
    object Home : Destination("home", R.drawable.ic_home, "Home")
    object  KHS: Destination("KHS", R.drawable.ic_khs, "KHS")
    object KRS: Destination("KRS", R.drawable.ic_krs, "KRS")
    object Transkrip: Destination("transkrip", R.drawable.ic_transkrip, "Transkrip")
    object Profil: Destination("profil", R.drawable.ic_profil, "Profil")

    companion object {
        fun toList() = listOf(
            Home,
            KHS,
            KRS,
            Transkrip,
            Profil
        )
    }
}