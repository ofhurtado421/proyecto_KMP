package com.dosismed.domain.usecase

import com.dosismed.domain.model.Medicamento
import com.dosismed.domain.model.Poblacion
import com.dosismed.domain.model.ResultadoDosis
import kotlin.math.round

/**
 * Motor de cálculo de dosificación.
 *
 * Método clínico (dosificación por peso):
 *   dosis_mg   = peso_kg * mg_por_kg
 *   volumen_mL = dosis_mg / (concentracion_mg / volumen_referencia_mL)
 *
 * Ejemplo (Acetaminofén jarabe 150 mg/5 mL, 10 mg/kg, niño de 10 kg):
 *   dosis = 10 * 10 = 100 mg ; concentración = 30 mg/mL ; volumen = 3.3 mL
 * Reproduce la tabla pediátrica de referencia para cualquier peso.
 */
object DosisCalculator {

    fun calcular(medicamento: Medicamento, pesoKg: Double, edadAnios: Double): ResultadoDosis {
        val advertencias = mutableListOf<String>()

        val mgPorMl = medicamento.mgPorMl
        val dosisMgMin = pesoKg * medicamento.dosisMgPorKgMin
        val dosisMgMax = pesoKg * medicamento.dosisMgPorKgMax
        val volMin = if (mgPorMl > 0) dosisMgMin / mgPorMl else 0.0
        val volMax = if (mgPorMl > 0) dosisMgMax / mgPorMl else 0.0
        val volMaxDia = volMax * medicamento.maxDosisDia

        if (pesoKg <= 0.0) advertencias += "Ingrese un peso válido mayor a 0 kg."
        if (edadAnios <= 0.0) advertencias += "Ingrese una edad válida."
        if (medicamento.poblacion == Poblacion.PEDIATRICO && edadAnios > 12) {
            advertencias += "Este medicamento está marcado como pediátrico; verifique su uso en mayores de 12 años."
        }
        if (medicamento.poblacion == Poblacion.ADULTO && edadAnios < 12) {
            advertencias += "Este medicamento está marcado para adultos; verifique su uso en menores de 12 años."
        }
        advertencias += "Dosis orientativa. Verifique la concentración exacta del frasco (${medicamento.concentracionLabel})."
        advertencias += "No exceder ${medicamento.maxDosisDia} dosis en 24 horas."

        return ResultadoDosis(
            medicamento = medicamento.nombre,
            volumenMlMin = redondear(volMin),
            volumenMlMax = redondear(volMax),
            dosisMgMin = redondear(dosisMgMin),
            dosisMgMax = redondear(dosisMgMax),
            frecuencia = medicamento.frecuenciaLabel,
            maxDosisDia = medicamento.maxDosisDia,
            volumenMaxDiaMl = redondear(volMaxDia),
            recomendaciones = medicamento.recomendaciones,
            advertencias = advertencias,
        )
    }

    private fun redondear(v: Double): Double = round(v * 10.0) / 10.0
}
