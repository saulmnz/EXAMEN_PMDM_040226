package com.example.examen_pmdm_simon.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Entidad::class], version = 1)
abstract class BaseDatos : RoomDatabase() {

    abstract fun simonDao(): SimonDao

    companion object {
        @Volatile
        private var INSTANCE: BaseDatos? = null

        fun getDatabase(context: Context): BaseDatos {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BaseDatos::class.java,
                    "room_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}