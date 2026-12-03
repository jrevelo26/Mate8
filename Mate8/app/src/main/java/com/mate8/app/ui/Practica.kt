package com.mate8.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.mate8.app.data.Contenido
import com.mate8.app.data.Ejercicios
import com.mate8.app.data.Progreso
import com.mate8.app.data.TipoPractica

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticaScreen(nav: NavHostController, uid: String, tid: String) {
    val context = LocalContext.current
    val progreso = remember { Progreso(context) }
    val tema = Contenido.buscarTema(uid, tid)

    if (tema == null || tema.tipo == TipoPractica.SOLO_TEORIA) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Este tema no tiene práctica interactiva.")
            TextButton(onClick = { nav.popBackStack() }) { Text("Volver") }
        }
        return
    }

    var ejercicios by remember {
        mutableStateOf(Ejercicios.generar(tema.tipo, 5))
    }
    var indice by remember { mutableStateOf(0) }
    var respuesta by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf<Boolean?>(null) }
    var correctas by remember { mutableStateOf(0) }
    var terminado by remember { mutableStateOf(false) }
    var guardado by remember { mutableStateOf(false) }

    val pct = correctas * 100 / ejercicios.size
    val estrellas = when {
        pct >= 80 -> 3
        pct >= 60 -> 2
        pct >= 40 -> 1
        else -> 0
    }
    val puntosGanados = correctas * 10 + estrellas * 15

    // Guardar progreso una sola vez al terminar
    LaunchedEffect(terminado) {
        if (terminado && !guardado) {
            progreso.guardarEstrellas(tema.id, estrellas)
            progreso.sumarPuntos(puntosGanados)
            guardado = true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(tema.titulo, maxLines = 1, overflow = TextOverflow.Ellipsis)
                },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            if (!terminado) {
                val ej = ejercicios[indice]

                LinearProgressIndicator(
                    progress = indice.toFloat() / ejercicios.size,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    "Pregunta ${indice + 1} de ${ejercicios.size}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        ej.pregunta,
                        style = MaterialTheme.typography.titleMedium,
                        lineHeight = 28.sp,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                OutlinedTextField(
                    value = respuesta,
                    onValueChange = {
                        respuesta = it
                        resultado = null
                    },
                    label = { Text("Tu respuesta") },
                    singleLine = true,
                    enabled = resultado == null,
                    modifier = Modifier.fillMaxWidth()
                )

                resultado?.let { ok ->
                    Surface(
                        color = if (ok) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(
                                if (ok) "¡Correcto!" else "Incorrecto",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (ok) Color(0xFF2E7D32) else Color(0xFFC62828)
                            )
                            if (!ok) {
                                Text(
                                    "Solución: ${ej.solucion}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            Text(
                                ej.ayuda,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (resultado == null) {
                        Button(
                            onClick = {
                                resultado = ej.esCorrecto(respuesta)
                                if (resultado == true) correctas++
                            },
                            enabled = respuesta.isNotBlank(),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Comprobar")
                        }
                    } else {
                        Button(
                            onClick = {
                                if (indice < ejercicios.size - 1) {
                                    indice++
                                    respuesta = ""
                                    resultado = null
                                } else {
                                    terminado = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (indice < ejercicios.size - 1) "Siguiente" else "Ver resultado")
                        }
                    }
                }
            } else {
                // ---------- RESULTADO ----------
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Resultado", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "$correctas de ${ejercicios.size} correctas ($pct%)",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Row {
                            repeat(3) { i ->
                                Icon(
                                    Icons.Default.Star,
                                    contentDescription = null,
                                    tint = if (i < estrellas) Color(0xFFFFB300)
                                    else MaterialTheme.colorScheme.outlineVariant,
                                    modifier = Modifier
                                        .height(40.dp)
                                        .padding(2.dp)
                                )
                            }
                        }
                        Text(
                            if (estrellas == 3) "¡Excelente! Dominas este tema."
                            else if (estrellas == 2) "¡Muy bien! Un poco más para la perfección."
                            else if (estrellas == 1) "Vas por buen camino, sigue practicando."
                            else "No te rindas: repasa la lección e inténtalo de nuevo.",
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            "+$puntosGanados puntos",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF2E7D32)
                        )
                    }
                }

                Button(
                    onClick = {
                        ejercicios = Ejercicios.generar(tema.tipo, 5)
                        indice = 0
                        respuesta = ""
                        resultado = null
                        correctas = 0
                        terminado = false
                        guardado = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Repetir práctica")
                }

                TextButton(
                    onClick = {
                        nav.navigate("unidad/$uid") {
                            popUpTo("unidad/$uid") { inclusive = true }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Volver a la unidad")
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}
