package com.tecsup.lab14

import java.time.LocalTime

data class Ruta(
    val id: String,
    val nombre: String,
    val origen: String,
    val destino: String,
    val frecuenciaMin: Int,
    val primerMicroMin: Int = 5 * 60 + 30
)

// Rutas de ejemplo tomadas del GTFS de Arequipa que usa GoWayki
val rutasArequipa = listOf(
    Ruta("A", "Custer A", "San Luis", "Ormeño", 8, 5 * 60 + 30),
    Ruta("C", "Custer C", "Señor de los Milagros", "Ormeño", 10, 5 * 60 + 33),
    Ruta("B", "Custer B", "La Campiña II", "Parque Selva Alegre", 12, 5 * 60 + 36),
    Ruta("CETTAR", "Cettar", "Ciudad Municipal", "Terminal Terrestre", 15, 5 * 60 + 40),
)

const val ULTIMO_MICRO_MIN = 22 * 60 + 30

/** Minutos que faltan para el siguiente micro, o null si ya terminó el servicio. */
fun minutosParaProximo(ruta: Ruta, ahora: LocalTime): Int? {
    val minutoActual = ahora.hour * 60 + ahora.minute
    if (minutoActual > ULTIMO_MICRO_MIN) return null
    if (minutoActual <= ruta.primerMicroMin) return ruta.primerMicroMin - minutoActual
    val resto = (minutoActual - ruta.primerMicroMin) % ruta.frecuenciaMin
    return if (resto == 0) 0 else ruta.frecuenciaMin - resto
}
