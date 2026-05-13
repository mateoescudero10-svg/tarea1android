package com.example.tarea1

/**
 * Modelo de datos para un Estudiante.
 */
data class Estudiante(
    val id: Int,
    val nombre: String,
    val calificacion: Double,
    val observaciones: String? = null,
)

/**
 * Singleton para configuraciones globales del sistema.
 */
object ConfiguracionSistema {
    const val NOMBRE_INSTITUCION = "Universidad de Kotlin"
    const val NOTA_MINIMA_APROBACION = 7.0
}

/**
 * Función que categoriza la nota utilizando una expresión 'when'.
 */
fun obtenerEstadoAcademico(nota: Double): String {
    return when (nota) {
        in 0.0..<ConfiguracionSistema.NOTA_MINIMA_APROBACION -> "Reprobado"
        in ConfiguracionSistema.NOTA_MINIMA_APROBACION..8.9 -> "Bueno"
        in 9.0..10.0 -> "Excelente"
        else -> "Nota fuera de rango"
    }
}

/**
 * Procesa una lista de estudiantes y genera un reporte.
 * Implementa el uso de bucles for, Null Safety (?. y ?:).
 */
fun procesarRendimiento(estudiantes: List<Estudiante>): List<String> {
    val reporte = mutableListOf<String>()
    
    for (estudiante in estudiantes) {
        val estado = obtenerEstadoAcademico(estudiante.calificacion)
        
        // Uso de Null Safety: Safe call (?.) y Operador Elvis (?:)
        // Aunque observaciones no se use mucho aquí, cumplimos con el requerimiento de acceder a él.
        val obs = estudiante.observaciones?.trim() ?: "Sin observaciones"
        
        val info = "ID: ${estudiante.id} | ${estudiante.nombre} | Nota: ${estudiante.calificacion} | Estado: $estado | Obs: $obs"
        reporte.add(info)
    }
    
    return reporte
}

/**
 * Función con parámetros por defecto.
 */
fun calcularPromedio(notas: List<Double>, precision: Int = 2): Double {
    if (notas.isEmpty()) return 0.0
    val promedio = notas.average()
    return "%.${precision}f".format(promedio).toDouble()
}
