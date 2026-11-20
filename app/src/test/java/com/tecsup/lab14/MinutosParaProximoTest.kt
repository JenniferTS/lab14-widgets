package com.tecsup.lab14

import java.time.LocalTime
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MinutosParaProximoTest {
    private val rutaA = rutasArequipa.first { it.id == "A" }

    @Test
    fun antesDelPrimerMicroFaltaLoQueQueda() {
        assertEquals(30, minutosParaProximo(rutaA, LocalTime.of(5, 0)))
    }

    @Test
    fun entreMicrosCuentaHastaElSiguienteMultiploDeLaFrecuencia() {
        // salidas 5:30, 5:38, 5:46... y a las 5:40 el siguiente es el de 5:46
        assertEquals(6, minutosParaProximo(rutaA, LocalTime.of(5, 40)))
    }

    @Test
    fun siSaleJustoAhoraDaCero() {
        assertEquals(0, minutosParaProximo(rutaA, LocalTime.of(5, 38)))
    }

    @Test
    fun despuesDelUltimoMicroNoHayServicio() {
        assertNull(minutosParaProximo(rutaA, LocalTime.of(23, 15)))
    }
}
