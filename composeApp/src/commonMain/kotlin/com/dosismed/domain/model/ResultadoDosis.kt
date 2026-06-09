package com.dosismed.domain.model

/** Resultado del cálculo de dosificación para un paciente concreto. */
data class ResultadoDosis(
    val medicamento: String,
    val volumenMlMin: Double,
    val volumenMlMax: Double,
    val dosisMgMin: Double,
    val dosisMgMax: Double,
    val frecuencia: String,
    val maxDosisDia: Int,
    val volumenMaxDiaMl: Double,
    val recomendaciones: String,
    val advertencias: List<String>,
) {
    val volumenLabel: String
        get() = if (volumenMlMin == volumenMlMax) "${volumenMlMin.limpio()} mL"
        else "${volumenMlMin.limpio()} – ${volumenMlMax.limpio()} mL"

    val dosisMgLabel: String
        get() = if (dosisMgMin == dosisMgMax) "${dosisMgMin.limpio()} mg"
        else "${dosisMgMin.limpio()} – ${dosisMgMax.limpio()} mg"
}
