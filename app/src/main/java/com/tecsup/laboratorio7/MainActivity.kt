package com.tecsup.laboratorio7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.tecsup.laboratorio7.config.AppDatabase
import com.tecsup.laboratorio7.ui.theme.Laboratorio7Theme
import com.tecsup.laboratorio7.navigation.AppNavHost

class MainActivity : ComponentActivity() {

    lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "gym_db"
        ).build()

        setContent {
            Laboratorio7Theme {
                App(db)
            }
        }
    }
}

@Composable
fun App(db: AppDatabase) {
    val navController = rememberNavController()

    AppNavHost(navController = navController, db = db)
}