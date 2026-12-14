package com.example.interfazmaquinacafe

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class MyViewModel : ViewModel() {
    val saldo: MutableStateFlow<Int> = MutableStateFlow(0)
    val estado: MutableStateFlow<EstadoMaquina> = MutableStateFlow(EstadoMaquina.Idle)
    val conAzucar: MutableStateFlow<Boolean> = MutableStateFlow(false)

    // Impide que exista saldo negativo
    fun reducirSaldo(moneda: Int) {
        if (saldo.value > 0) {
            saldo.value -= moneda
            Log.d("actualiza", saldo.value.toString())
        }
    }

    // El máximo que puedes añadir al saldo son 10 euros
    fun actualizarSaldo(moneda: Int) {
        if (saldo.value < 10) {
            saldo.value += moneda
            Log.d("actualiza", saldo.value.toString())
        }
    }

    fun seleccionarAzucar(quiereAzucar: Boolean) {
        conAzucar.value = quiereAzucar
    }

    fun seleccionarCafe(cafe: TipoCafe) {
        if (saldo.value >= cafe.precio) {
            saldo.value -= cafe.precio
            estado.value = EstadoMaquina.SeleccionCafe(cafe)
            prepararCafe()
        } else {
            estado.value = EstadoMaquina.Error("No tienes suficiente dinero para ${cafe.nombre} (${cafe.precio} €).")
        }
    }

    private fun prepararCafe() {
        viewModelScope.launch {
            delay(1000)
            estado.value = EstadoMaquina.Preparacion
            delay(2500)
            estado.value = EstadoMaquina.Entrega
        }
    }
}
