package com.dosismed.data

import com.dosismed.db.DosisMedDatabase

/** Carga datos de ejemplo la primera vez que se abre la app (para la demo). */
object SeedData {

    fun poblarSiVacio(db: DosisMedDatabase) {
        val medCount = db.medicamentoQueries.count().executeAsOne()
        if (medCount == 0L) {
            val m = db.medicamentoQueries
            m.insert("Acetaminofén jarabe", "ANTIPIRETICO", "JARABE", "PEDIATRICO",
                150.0, 5.0, 10.0, 15.0, 4L, 6L, 5L,
                "Antipirético y analgésico. Administrar con jeringa dosificadora. No combinar con otros productos que contengan acetaminofén.")
            m.insert("Ibuprofeno suspensión", "ANTIINFLAMATORIO", "SUSPENSION", "PEDIATRICO",
                100.0, 5.0, 5.0, 10.0, 6L, 8L, 4L,
                "Administrar con alimentos para reducir molestias gástricas. Evitar en deshidratación o problemas renales.")
            m.insert("Amoxicilina suspensión", "ANTIBIOTICO", "SUSPENSION", "PEDIATRICO",
                250.0, 5.0, 12.5, 25.0, 8L, 12L, 3L,
                "Antibiótico. Completar el tratamiento aunque mejoren los síntomas. Agitar antes de usar y refrigerar.")
            m.insert("Loratadina jarabe", "ANTIHISTAMINICO", "JARABE", "AMBOS",
                5.0, 5.0, 0.1, 0.2, 24L, 24L, 1L,
                "Antialérgico de una toma diaria. Puede causar somnolencia leve.")
        }

        val formCount = db.formulaQueries.count().executeAsOne()
        if (formCount == 0L) {
            val f = db.formulaQueries
            f.insert("Fiebre", "Temperatura mayor a 38°C, malestar general",
                "Acetaminofén jarabe; Ibuprofeno suspensión",
                "Manejo antitérmico según peso. Hidratación abundante. Acudir a urgencias si la fiebre supera 39.5°C o dura más de 3 días.")
            f.insert("Gripe común", "Congestión nasal, tos, dolor de garganta, fiebre leve",
                "Acetaminofén jarabe; Loratadina jarabe",
                "Tratamiento sintomático. Reposo e hidratación. Los antibióticos no están indicados salvo sobreinfección bacteriana.")
            f.insert("Otitis media aguda", "Dolor de oído, fiebre, irritabilidad",
                "Amoxicilina suspensión; Acetaminofén jarabe",
                "Antibioticoterapia y manejo del dolor. Reevaluar a las 48-72 horas si no hay mejoría.")
        }
    }
}
