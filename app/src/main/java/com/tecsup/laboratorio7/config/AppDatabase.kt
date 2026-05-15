package com.tecsup.laboratorio7.config

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.tecsup.laboratorio7.DAO.RutinaDAO
import com.tecsup.laboratorio7.DAO.UsuarioDAO
import com.tecsup.laboratorio7.model.Rutina
import com.tecsup.laboratorio7.model.Usuario

@Database(entities = [Usuario::class, Rutina::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDAO
    abstract fun rutinaDao(): RutinaDAO

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gym_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}