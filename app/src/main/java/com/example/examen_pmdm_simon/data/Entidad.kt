package com.example.examen_pmdm_simon.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_records")
data class Entidad(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val ronda: Int,
    val fecha: String,
    val nombre: String
)