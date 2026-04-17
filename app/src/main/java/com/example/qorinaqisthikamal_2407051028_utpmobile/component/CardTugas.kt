package com.example.qorinaqisthikamal_2407051028_utpmobile.ui.component


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.qorinaqisthikamal_2407051028_utpmobile.model.Tugas


@Composable
fun CardTugas(tugas: Tugas, navController: NavController) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable {
                navController.navigate("detail/${tugas.judul}")
            },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(modifier = Modifier.padding(12.dp)) {

            Image(
                painter = painterResource(id = tugas.image),
                contentDescription = tugas.judul,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(tugas.judul, fontWeight = FontWeight.Bold)
            Text(tugas.deskripsi, fontSize = 12.sp)

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(Color(0xFFE91E63)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Tandai Sudah Selesai")
            }
        }
    }
}