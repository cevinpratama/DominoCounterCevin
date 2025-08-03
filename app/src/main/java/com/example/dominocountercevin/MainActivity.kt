package com.example.dominocountercevin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dominocountercevin.ui.theme.DominoCounterCevinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DominoCounterCevinTheme {
                DominoCounterCevinApp()
            }
        }
    }
}

@Composable
fun DominoCounterCevinApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "masuk_screen"
    ) {
        composable("masuk_screen") {
            MasukScreen(navController = navController)
        }
        composable("halaman_utama") {
            HalamanUtamaScreen()
        }
    }
}



