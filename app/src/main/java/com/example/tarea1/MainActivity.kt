package com.example.tarea1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tarea1.ui.theme.Tarea1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Uso de val para lista inmutable de estudiantes
        val estudiantes = listOf(
            Estudiante(1, "Juan Pérez", 9.5, "Excelente participación"),
            Estudiante(2, "María García", 7.2), // Observación nula para probar el operador Elvis
            Estudiante(3, "Carlos López", 5.8, "Debe reforzar matemáticas"),
            Estudiante(4, "Ana Belén", 8.9),
            Estudiante(5, "Roberto Gómez", 6.5, " Casi aprueba "), // Probamos trim() con ?.
        )
        
        // Procesamos los datos usando el módulo de lógica
        val reporte = procesarRendimiento(estudiantes)
        
        // Ejemplo de uso de función con parámetro por defecto
        val promedioGeneral = calcularPromedio(estudiantes.map { it.calificacion })

        setContent {
            Tarea1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DashboardRendimiento(
                        institucion = ConfiguracionSistema.NOMBRE_INSTITUCION,
                        reporte = reporte,
                        promedio = promedioGeneral,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun DashboardRendimiento(
    institucion: String, 
    reporte: List<String>, 
    promedio: Double,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        // Uso del Singleton para obtener el nombre de la institución
        Text(
            text = institucion,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Text(
            text = "Promedio General: $promedio",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Text(
            text = "Reporte Detallado:",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(reporte) { linea ->
                Text(
                    text = linea,
                    modifier = Modifier.padding(vertical = 8.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
                HorizontalDivider()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    Tarea1Theme {
        DashboardRendimiento(
            institucion = "Universidad de Kotlin",
            reporte = listOf(
                "ID: 1 | Juan Pérez | Nota: 9.5 | Estado: Excelente | Obs: Excelente participación",
                "ID: 2 | María García | Nota: 7.2 | Estado: Bueno | Obs: Sin observaciones"
            ),
            promedio = 8.35
        )
    }
}
