package com.example.interfazmaquinacafe

import androidx.compose.material3.Button
import androidx.compose.material3.Text

enum class TipoCafe(val nombre: String, val precio: Int) {
    ESPRESSO("Espresso", 1),
    AMERICANO("Americano", 1),
    CAPUCHINO("Cappuccino", 1)
}

sealed class EstadoMaquina {
    object Idle : EstadoMaquina()
    object Monedero : EstadoMaquina()
    object SeleccionAzucar : EstadoMaquina()
    object OpcionesCafe : EstadoMaquina()
    data class SeleccionCafe(val cafe: TipoCafe) : EstadoMaquina()
    object Preparacion : EstadoMaquina()
    object Entrega : EstadoMaquina()
    data class Error(val mensaje: String) : EstadoMaquina()
}


