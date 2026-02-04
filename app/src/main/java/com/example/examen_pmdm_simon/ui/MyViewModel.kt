package com.example.examen_pmdm_simon.ui

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen_pmdm_simon.data.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MyViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = BaseDatos.getDatabase(application).simonDao()

    val nombre = "Saulito"
    var record_nombre by mutableStateOf("Nadie")
    var record_puntos by mutableStateOf(0)

    var ronda by mutableStateOf(0)
    var recordEnMemoria by mutableStateOf(0)
    var estadoActual by mutableStateOf(EstadoJuego.INICIO)
    var colorIluminado by mutableStateOf<Colores?>(null)

    private val secuenciaSimon = mutableListOf<Colores>()
    private var indiceUsuario = 0

    init {
        leerRecordBD()
    }

    fun iniciarJuego() {
        secuenciaSimon.clear()
        ronda = 0
        siguienteRonda()
    }

    private fun siguienteRonda() {
        indiceUsuario = 0
        ronda++
        secuenciaSimon.add(Colores.values().random())
        reproducirSecuencia()
    }


    private fun reproducirSecuencia() {
        viewModelScope.launch {
            estadoActual = EstadoJuego.REPRODUCIENDO
            delay(500)
            for (color in secuenciaSimon) {
                colorIluminado = color
                delay(Constantes.VELOCIDAD_MUESTRA)
                colorIluminado = null
                delay(Constantes.PAUSA_ENTRE_COLORES)
            }
            estadoActual = EstadoJuego.ESPERANDO
        }
    }

    fun respuestaUsuario(colorPulsado: Colores) {
        if (estadoActual != EstadoJuego.ESPERANDO) return

        if (colorPulsado == secuenciaSimon[indiceUsuario]) {
            indiceUsuario++
            if (indiceUsuario == secuenciaSimon.size) {
                if (ronda > recordEnMemoria) {
                    recordEnMemoria = ronda
                }
                siguienteRonda()
            }
        } else {
            guardarPartida()
            estadoActual = EstadoJuego.GAME_OVER
        }
    }

    private fun guardarPartida() {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        val fecha_actual = sdf.format(Date())

        viewModelScope.launch {
            val nueva = Entidad(
                ronda = ronda,
                fecha = fecha_actual,
                nombre = nombre
            )
            dao.guardar(nueva)

            leerRecordBD()
        }
    }

    private fun leerRecordBD() {
        viewModelScope.launch {
            val mejor = dao.obtenerMaxRecord()
            if (mejor != null) {
                record_puntos = mejor.ronda
                record_nombre = mejor.nombre
            }
        }
    }
}