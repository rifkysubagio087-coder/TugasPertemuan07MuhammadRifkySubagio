package com.example.tugaspertemuan07muhammadrifkysubagio.uiapps

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.tugaspertemuan07muhammadrifkysubagio.navigation.Destination

@Composable
fun AppScreen() {
    val navController = rememberNavController()

    // counter disimpan di sini agar bisa dipakai di HomeScreen & CounterScreen
    var counter by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            BottomNav(
                navController = navController,
                items = Destination.toList()
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            AppNavigation(
                navController = navController,
                counter = counter,
                onTambah = { counter++ }
            )
        }
    }
}