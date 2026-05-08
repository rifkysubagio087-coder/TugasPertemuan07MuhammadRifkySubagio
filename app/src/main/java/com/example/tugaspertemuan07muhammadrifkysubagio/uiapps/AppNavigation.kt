package com.example.tugaspertemuan07muhammadrifkysubagio.uiapps

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.tugaspertemuan07muhammadrifkysubagio.navigation.Destination
import com.example.tugaspertemuan07muhammadrifkysubagio.screens.Home
import com.example.tugaspertemuan07muhammadrifkysubagio.screens.Khs
import com.example.tugaspertemuan07muhammadrifkysubagio.screens.Krs
import com.example.tugaspertemuan07muhammadrifkysubagio.screens.Profil
import com.example.tugaspertemuan07muhammadrifkysubagio.screens.Transkrip


@Composable
fun AppNavigation(
    navController: NavHostController,
    counter: Int,
    onTambah: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Destination.Home.route
    ) {
        composable(Destination.Home.route) {
            Home(
                counter = counter,
                onTambah = onTambah,
                navController = navController
            )
        }
        composable(Destination.KHS.route)       { Khs() }
        composable(Destination.KRS.route)       { Krs() }
        composable(Destination.Transkrip.route) { Transkrip() }
        composable(Destination.Profil.route)    { Profil() }
    }
}