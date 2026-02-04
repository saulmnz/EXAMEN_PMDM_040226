package com.example.examen_pmdm_simon.data

interface InterfaceSqlite {
        fun guardarRecord(puntos: Int, fecha: String)
        fun leerMaximoRecord(): Int
    }
