package com.example.interfazmaquinacafe

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class MyViewModel : ViewModel() {
    val saldo: MutableStateFlow<Int> = MutableStateFlow(0)

    //impide que exista saldo negativo
    fun reducirSaldo(moneda: Int) {
        if (saldo.value > 0) {
            saldo.value = saldo.value - moneda
            Log.d("actualiza", saldo.value.toString())
        }
    }

    //el maximo que puedes añadir al saldo son 10 euros.
    fun actualizarSaldo(moneda: Int) {
        if (saldo.value < 10) {
            saldo.value = saldo.value + moneda
            Log.d("actualiza", saldo.value.toString())
        }
    }
}

