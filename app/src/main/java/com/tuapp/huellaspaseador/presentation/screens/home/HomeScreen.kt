package com.tuapp.huellaspaseador.presentation.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToSolicitudes: () -> Unit,
    onNavigateToAgenda: () -> Unit,
    onNavigateToReviews: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onLogout: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Panel de Paseador") },
                actions = {
                    IconButton(onClick = onNavigateToProfile) {
                        Icon(Icons.Default.Person, contentDescription = "Perfil")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (viewModel.isAvailable) Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(text = if (viewModel.isAvailable) "¡Estás Disponible!" else "No disponible")
                        Text(text = "Recibir solicitudes", style = MaterialTheme.typography.bodySmall)
                    }
                    Switch(
                        checked = viewModel.isAvailable,
                        onCheckedChange = { viewModel.toggleAvailability(it) },
                        enabled = !viewModel.isLoading
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onNavigateToSolicitudes,
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Ver Solicitudes Pendientes")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onNavigateToAgenda,
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Agenda y Paseos Activos")
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onNavigateToHistory,
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Historial de Paseos")
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onNavigateToReviews,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mis Reseñas")
            }

            Spacer(modifier = Modifier.weight(1f))

            TextButton(onClick = onLogout) {
                Text("Cerrar Sesión", color = Color.Red)
            }
        }
    }
}