package com.example.tugaspertemuan07muhammadrifkysubagio.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun Home(
    counter: Int,
    onTambah: () -> Unit,
    navController: NavController
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(text = "Home, Counter = $counter")

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { onTambah() }) {
                Text("Tambah Counter")
            }
        }
    }
}