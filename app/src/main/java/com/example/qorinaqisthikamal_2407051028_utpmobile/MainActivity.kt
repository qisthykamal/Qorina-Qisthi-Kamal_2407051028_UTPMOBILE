package com.example.qorinaqisthikamal_2407051028_utpmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.qorinaqisthikamal_2407051028_utpmobile.ui.theme.QORINAQISTHIKAMAL_2407051028_UTPMOBILETheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QORINAQISTHIKAMAL_2407051028_UTPMOBILETheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "loading") {

                    composable("loading") {
                        LoadingScreen(navController)
                    }

                    composable("home") {
                        HomeScreen(navController)
                    }

                    composable("detail") {
                        DetailScreen(navController)
                    }
                }
            }
        }
    }
}





@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    QORINAQISTHIKAMAL_2407051028_UTPMOBILETheme {

    }
}