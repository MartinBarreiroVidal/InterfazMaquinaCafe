package com.example.interfazmaquinacafe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IU(model: MyViewModel) {
    val nuevoSaldo = model.saldo.collectAsState().value
    val estadoActual = model.estado.collectAsState().value
    val conAzucar = model.conAzucar.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 48.dp, bottom = 24.dp, start = 16.dp, end = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //Bienvenida
        Text(
            text = "Bienvenido a la Máquina de Café",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Saldo: $nuevoSaldo €",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BotonEngadir(model)
            BotonBorrar(model)
        }

        Spacer(modifier = Modifier.height(20.dp))
        Spacer(modifier = Modifier.height(20.dp))

        //Seleccion azucar
        Text(
            text = "Azúcar: ${if (conAzucar) "Con azúcar" else "Sin azúcar"}",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = { model.seleccionarAzucar(true) }) {
                Text(text = "Con azúcar")
            }
            Button(onClick = { model.seleccionarAzucar(false) }) {
                Text(text = "Sin azúcar")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Spacer(modifier = Modifier.height(20.dp))

        //Opciones cafe
        Text(
            text = "Selecciona el café que quieras:",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(12.dp))
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp))
        {
            TipoCafe.entries.forEach{ cafe ->
                Button(onClick = { model.seleccionarCafe(cafe) }) {
                    Text(text = "${cafe.nombre}, ${cafe.precio}€")

                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        //Estado maquina
        Text(
            text = "Estado de la máquina",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(8.dp))

        val textoEstado = when (estadoActual) {
            is EstadoMaquina.Idle, is EstadoMaquina.Monedero,
            is EstadoMaquina.SeleccionAzucar, is EstadoMaquina.OpcionesCafe -> "Esperando selección..."
            is EstadoMaquina.SeleccionCafe -> "Pedido: ${estadoActual.cafe.nombre} (${if (conAzucar) "con azúcar" else "sin azúcar"})"
            is EstadoMaquina.Preparacion -> "Preparando tu café..."
            is EstadoMaquina.Entrega -> "Café listo! Preparado para recoger."
            is EstadoMaquina.Error -> estadoActual.mensaje
        }

        Text(
            text = textoEstado,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = if (estadoActual is EstadoMaquina.Error) Color.Red else Color.Unspecified
        )

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
fun BotonEngadir(model: MyViewModel) {
    Button(onClick = { model.actualizarSaldo(1) }) {
        Text(text = "Añade 1 €")
    }
}

@Composable
fun BotonBorrar(model: MyViewModel) {
    Button(onClick = { model.reducirSaldo(1) }) {
        Text(text = "Retira 1 €")
    }
}
