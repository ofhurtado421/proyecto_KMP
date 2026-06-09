package com.dosismed.domain.model

/**
 * Modelo de dominio de un medicamento del vademécum.
 *
 * La dosificación se expresa en mg/kg (estándar clínico). A partir de la
 * concentración del producto (ej. 150 mg / 5 mL) la app calcula el volumen
 * exacto para cualquier peso, sin necesidad de cargar una tabla por edad.
 */
data class Medicamento(
    val id: Long = 0L,
    val nombre: String,
    val tipo: TipoMedicamento,
    val forma: FormaFarmaceutica,
    val poblacion: Poblacion,
    val concentracionMg: Double,
    val volumenReferenciaMl: Double,
    val dosisMgPorKgMin: Double,
    val dosisMgPorKgMax: Double,
    val frecuenciaHorasMin: Int,
    val frecuenciaHorasMax: Int,
    val maxDosisDia: Int,
    val recomendaciones: String,
) {
    /** Concentración en mg por cada mL. */
    val mgPorMl: Double
        get() = if (volumenReferenciaMl > 0.0) concentracionMg / volumenReferenciaMl else 0.0

    /** Etiqueta legible de concentración, ej. "150 mg / 5 mL". */
    val concentracionLabel: String
        get() = "${concentracionMg.limpio()} mg / ${volumenReferenciaMl.limpio()} mL"

    val frecuenciaLabel: String
        get() = if (frecuenciaHorasMin == frecuenciaHorasMax) "Cada $frecuenciaHorasMin horas"
        else "Cada $frecuenciaHorasMin–$frecuenciaHorasMax horas"
}

/** Formatea un Double quitando ".0" cuando es entero. */
fun Double.limpio(decimales: Int = 1): String {
    val redondeado = kotlin.math.round(this * 10.0) / 10.0
    return if (redondeado % 1.0 == 0.0) redondeado.toLong().toString()
    else {
        val s = ((kotlin.math.round(this * 10.0)) / 10.0).toString()
        s
    }
}
