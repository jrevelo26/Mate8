package com.mate8.app.data

import android.content.Context

/**
 * Guarda el progreso del estudiante en SharedPreferences.
 * - Estrellas por tema (0 a 3).
 * - Puntos acumulados (gamificación).
 */
class Progreso(context: Context) {

    private val prefs = context.getSharedPreferences("mate8_prefs", Context.MODE_PRIVATE)

    fun estrellas(temaId: String): Int = prefs.getInt("estrellas_$temaId", 0)

    fun guardarEstrellas(temaId: String, estrellas: Int) {
        if (estrellas > estrellas(temaId)) {
            prefs.edit().putInt("estrellas_$temaId", estrellas).apply()
        }
    }

    val puntos: Int get() = prefs.getInt("puntos", 0)

    fun sumarPuntos(cantidad: Int) {
        prefs.edit().putInt("puntos", puntos + cantidad).apply()
    }

    fun temasCompletados(unidadId: String): Int {
        val unidad = Contenido.unidad(unidadId) ?: return 0
        return unidad.temas.count { estrellas(it.id) > 0 }
    }
}
