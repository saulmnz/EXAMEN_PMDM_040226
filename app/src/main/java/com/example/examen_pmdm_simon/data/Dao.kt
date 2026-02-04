package com.example.examen_pmdm_simon.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface SimonDao {

    @Insert
    suspend fun guardar(partida: Entidad)

    @Query("select * from tabla_records order by ronda desc limit 1")
    suspend fun obtenerMaxRecord(): Entidad?
}