package com.example.examen_pmdm_simon.data

import androidx.compose.ui.graphics.Color

enum class Colores(val colorReal: Color) {
    VERDE(Color.Green),
    ROJO(Color.Red),
    AMARILLO(Color.Yellow),
    AZUL(Color.Blue)
}

enum class EstadoJuego {
    INICIO,
    GENERANDO,
    REPRODUCIENDO,
    ESPERANDO,
    GAME_OVER
}


object Constantes {
    const val VELOCIDAD_MUESTRA = 600L
    const val PAUSA_ENTRE_COLORES = 200L
}