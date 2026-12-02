package com.example.interfazmaquinacafe

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class MyViewModel : ViewModel() {
    val saldo: MutableStateFlow<Int> = MutableStateFlow(0)

    fun actualizarSaldo(moneda: Int) {
        saldo.value = saldo.value + moneda
        Log.d("actualiza", saldo.value.toString())
    }
}

