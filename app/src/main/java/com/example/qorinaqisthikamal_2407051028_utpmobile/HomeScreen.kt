package com.example.qorinaqisthikamal_2407051028_utpmobile

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.qorinaqisthikamal_2407051028_utpmobile.model.Tugas
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp


@Composable
fun HomeScreen(navController: NavController) {
    val tugasList = listOf(
        Tugas("Pemrograman Web", "Mendesain UI/UX web dan menghubungkan backend dengan database", R.drawable.web),
        Tugas("Logika", "Memahami gerbang logika, tabel kebenaran, dan algoritma dasar", R.drawable.logic),
        Tugas("Teknologi Aplikasi Mobile", "Mempelajari Jetpack Compose dan navigasi antar layar", R.drawable.mobile),
        Tugas("Dasar-dasar Pemrograman C++", "Memahami konsep pointer, array dan struktur memori", R.drawable.ddp)
    )


    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE91E63)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Daftar Tugas Kuliah", color = Color.White)
                    Text("6 tugas belum selesai", color = Color.White)

                }
            }
        }

        items(tugasList) { tugas ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            )
            {
                Column(modifier = Modifier.padding(16.dp)) {
                    Image(
                        painter = painterResource(id = tugas.image),
                        contentDescription = tugas.judul,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                    )
                    Text(tugas.judul, fontWeight = FontWeight.Bold)
                    Text(tugas.deskripsi, fontSize = 12.sp)

                    Button(
                        onClick = {
                            navController.navigate("detail")
                        },
                        colors = ButtonDefaults.buttonColors(Color(0xFFE91E63))
                    ) {
                        Text("Tandai Sudah Selesai")
                    }
                }
            }
        }
    }
}