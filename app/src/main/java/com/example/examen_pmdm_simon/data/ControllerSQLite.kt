package com.example.examen_pmdm_simon.data

import android.content.Context
import android.util.Log

class SQLiteController(context: Context) : InterfaceSqlite {

    private val db = SimonDatabase(context)

    override fun guardarRecord(puntos: Int, fecha: String) {
        val top10 = db.procesarRecord(puntos, fecha)
        if (top10) {
            Log.i("LOGCAT", "TU RECORD ESTÁ EN EEEL TOP 10! PUNTOS: $puntos")
        } else {
            Log.d("LOGCAT", "JUEGA MEJOR, NO LLEGAS NI AL TOP 10.")
        }
    }

    override fun leerMaximoRecord(): Int {
        return db.leerMaximo()
    }
}