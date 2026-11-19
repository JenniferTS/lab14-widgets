package com.tecsup.lab14

data class Ruta(
    val id: String,
    val nombre: String,
    val origen: String,
    val destino: String,
    val frecuenciaMin: Int
)

// Rutas de ejemplo tomadas del GTFS de Arequipa que usa GoWayki
val rutasArequipa = listOf(
    Ruta("A", "Custer A", "San Luis", "Ormeño", 8),
    Ruta("C", "Custer C", "Señor de los Milagros", "Ormeño", 10),
    Ruta("B", "Custer B", "La Campiña II", "Parque Selva Alegre", 12),
    Ruta("CETTAR", "Cettar", "Ciudad Municipal", "Terminal Terrestre", 15),
)
