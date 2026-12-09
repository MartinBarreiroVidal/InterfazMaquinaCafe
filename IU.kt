package com.example.interfazmaquinacafe
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun IU(model: MyViewModel) {

    // Observamos el contenido ('value') de la variable 'saldo' del ViewModel
    val nuevoSaldo = model.saldo.collectAsState().value

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    )
    {
        Text(
            text = "Bienvenido a la Máquina de Café",
            fontWeight = FontWeight.Bold, //editar, no se porque está mal
        )
        // llamamos a las funciones que tienen los objetos de la IU
        ActualizaSaldo(nuevoSaldo)
        BotonEngadir(model)
        BotonBorrar(model)
    }
}

@Composable
fun ActualizaSaldo(saldo: Int) {

    Text(text = "Saldo: $saldo €")
    Log.d("actualiza", "actualizo: $saldo")
}

@Composable
fun BotonEngadir(model: MyViewModel) {
    Button(onClick = { model.actualizarSaldo(1) }) {
        Text(text = "Añade 1 €")
    }
}

@Composable
fun BotonBorrar(model: MyViewModel) {
    Button(onClick = { model.actualizarSaldo(-1) }) {
        Text(text = "Retira 1 €")
    }
}


