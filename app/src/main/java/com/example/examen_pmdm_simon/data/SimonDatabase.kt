package com.example.examen_pmdm_simon.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class SimonDatabase(context: Context) : SQLiteOpenHelper(context, "Simon.db", null, 1) {

    companion object {
        const val tabla = "records"
        const val id = "id"
        const val ronda = "ronda"
        const val fecha = "fecha"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("create table $tabla ($id integer primary key autoincrement, $ronda integer, $fecha text)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("drop table if exists $tabla")
        onCreate(db)
    }



    fun procesarRecord(puntos: Int, datoFecha: String): Boolean {
        val db = this.writableDatabase

        val cursorCount = db.rawQuery("select count(*) from $tabla", null)
        cursorCount.moveToFirst()
        val cantidad = cursorCount.getInt(0)
        cursorCount.close()

        if (cantidad < 10) {
            insertar(db, puntos, datoFecha)
            db.close()
            return true
        }

        val cursorMin = db.rawQuery("select $id, $ronda from $tabla order by $ronda asc limit 1", null)

        if (cursorMin.moveToFirst()) {
            val idPeor = cursorMin.getInt(0)
            val rondaPeor = cursorMin.getInt(1)

            if (puntos > rondaPeor) {
                db.delete(tabla, "$id=?", arrayOf(idPeor.toString()))
                insertar(db, puntos, datoFecha)
                cursorMin.close()
                db.close()
                return true
            }
        }

        cursorMin.close()
        db.close()
        return false
    }

    private fun insertar(db: SQLiteDatabase, puntos: Int, datoFecha: String) {
        val values = ContentValues()
        values.put(ronda, puntos)
        values.put(fecha, datoFecha)
        db.insert(tabla, null, values)
    }

    fun leerMaximo(): Int {
        val db = this.readableDatabase
        val cursor = db.rawQuery("select max($ronda) from $tabla", null)
        var max = 0
        if (cursor.moveToFirst()) {
            max = cursor.getInt(0)
        }
        cursor.close()
        db.close()
        return max
    }
}