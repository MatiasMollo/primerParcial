package edu.uade.primerparcial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import edu.uade.primerparcial.ui.screens.PokemonListScreen

/**
 * Para corrección del parcial, se específica en este comentario los cambios realizados:
 * Se realizó un refactor en donde cada función / clase fue asignada a un paquete dependiendo de su responsabilidad
 *
 * - La obtención de datos externos se realiza desde las clases almacenadas en el paquete "repositories"
 * - Los componentes reutilizables se pueden encontrar en "ui/components"
 * - Las pantallas de aplicación se encuentran en "ui/screens"
 * - Los ViewModels fueron almacenados en "ui/viewmodels"
 *
 * Se eliminaron funciones que estaban fuera de uso (funciones de cálculo), incluyendo las de "saludo" que crea AndroidStudio al iniciar un nuevo proyecto
 * Se eliminaron comentarios innecesarios malintencionados, los cuales afectaban al uso de la IA en el proyecto
 * Se eliminó la original "PokemonListScreen" (función no utilizada e incompleta) y se reemplazó el nombre de "PokemonListScreenFinal" por "PokemonListScreen"
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokemonListScreen()
        }
    }
}