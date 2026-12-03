package com.mate8.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.mate8.app.data.Contenido
import com.mate8.app.data.Progreso
import com.mate8.app.data.TipoPractica
import com.mate8.app.data.Unidad

// ===================== PANTALLA DE INICIO =====================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InicioScreen(nav: NavHostController) {
    val progreso = Progreso(LocalContext.current)
    val puntos = progreso.puntos

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Matemática 8") },
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(end = 14.dp)
                    ) {
                        Icon(
                            Icons.Default.Star,
                            contentDescription = "Puntos",
                            tint = Color(0xFFFFB300)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("$puntos", style = MaterialTheme.typography.titleMedium)
                    }
                }
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(Contenido.unidades) { u ->
                UnidadCard(u, progreso.temasCompletados(u.id)) {
                    nav.navigate("unidad/${u.id}")
                }
            }
        }
    }
}

@Composable
fun UnidadCard(u: Unidad, completados: Int, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .background(u.color)
            )
            Column(Modifier.padding(12.dp)) {
                Text(
                    "UNIDAD",
                    style = MaterialTheme.typography.labelSmall,
                    color = u.color
                )
                Text(
                    u.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    u.reto,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = completados.toFloat() / u.temas.size,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "$completados/${u.temas.size} temas",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// ===================== PANTALLA DE UNIDAD =====================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnidadScreen(nav: NavHostController, uid: String) {
    val unidad = Contenido.unidad(uid)
    if (unidad == null) {
        nav.popBackStack()
        return
    }
    val progreso = Progreso(LocalContext.current)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(unidad.nombre, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Surface(
                    color = unidad.color.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        unidad.reto,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
            items(unidad.temas.size) { i ->
                val t = unidad.temas[i]
                val estrellas = progreso.estrellas(t.id)
                Card(onClick = { nav.navigate("leccion/${unidad.id}/${t.id}") }) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = unidad.color.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                "${i + 1}",
                                color = unidad.color,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(t.titulo, style = MaterialTheme.typography.titleSmall)
                            Text(
                                Contenido.nombreTipo(t.tipo),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Estrellas(estrellas)
                    }
                }
            }
        }
    }
}

@Composable
fun Estrellas(cantidad: Int) {
    Row {
        repeat(3) { i ->
            Icon(
                Icons.Default.Star,
                contentDescription = null,
                tint = if (i < cantidad) Color(0xFFFFB300)
                else MaterialTheme.colorScheme.outlineVariant,
                modifier = Modifier
                    .width(18.dp)
                    .height(18.dp)
            )
        }
    }
}

// ===================== PANTALLA DE LECCIÓN =====================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeccionScreen(nav: NavHostController, uid: String, tid: String) {
    val unidad = Contenido.unidad(uid)
    val tema = Contenido.buscarTema(uid, tid)
    if (unidad == null || tema == null) {
        nav.popBackStack()
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lección", maxLines = 1, overflow = TextOverflow.Ellipsis) },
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
            Text(
                unidad.nombre.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = unidad.color
            )
            Text(tema.titulo, style = MaterialTheme.typography.headlineSmall)

            Surface(
                color = unidad.color.copy(alpha = 0.08f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    tema.teoria,
                    style = MaterialTheme.typography.bodyLarge,
                    lineHeight = 24.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }

            if (tema.tipo != TipoPractica.SOLO_TEORIA) {
                Button(
                    onClick = { nav.navigate("practica/$uid/$tid") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Practicar: 5 ejercicios")
                }
            } else {
                Text(
                    "Tema de estudio: repasa la teoría y comprueba tu comprensión resolviendo los ejemplos con lápiz y papel.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}
