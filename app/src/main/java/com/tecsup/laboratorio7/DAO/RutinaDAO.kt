package com.tecsup.laboratorio7.DAO

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.tecsup.laboratorio7.model.Rutina

@Dao
interface RutinaDAO {

    @Insert
    suspend fun insertar(rutina: Rutina)

    @Query("SELECT * FROM Rutina WHERE usuario_id = :usuarioId")
    suspend fun listarPorUsuario(usuarioId: Int): List<Rutina>

    @Query("SELECT * FROM Rutina WHERE id = :id")
    suspend fun buscarPorId(id: Int): Rutina?

    @Update
    suspend fun actualizar(rutina: Rutina)

    @Delete
    suspend fun eliminar(rutina: Rutina)

    @Query("SELECT COUNT(*) FROM Rutina WHERE usuario_id = :userId")
    suspend fun totalRutinas(userId: Int): Int

    @Query("SELECT SUM(peso_kg * series * repeticiones) FROM Rutina WHERE usuario_id = :id")
    suspend fun volumenTotal(id: Int): Double?
}