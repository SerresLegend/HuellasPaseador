package com.tuapp.huellaspaseador.presentation.screens.agenda

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tuapp.huellaspaseador.data.remote.dto.WalkResponseDto
import com.tuapp.huellaspaseador.presentation.screens.walks.WalksViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgendaScreen(
    viewModel: WalksViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onWalkStarted: (Int) -> Unit
) {
    val state = viewModel.state
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadAcceptedWalks()
    }

    LaunchedEffect(state.error) {
        state.error?.let { Toast.makeText(context, it, Toast.LENGTH_LONG).show() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Agenda") },
                navigationIcon = {
                    Button(onClick = onNavigateBack) { Text("Volver") }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (state.acceptedWalks.isEmpty()) {
                Text(
                    text = "No tienes paseos programados.",
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.acceptedWalks) { walk ->
                        val isStarted = walk.status.equals("in_progress", ignoreCase = true) ||
                                walk.status.equals("active", ignoreCase = true) ||
                                walk.status.equals("walking", ignoreCase = true) ||
                                walk.status.equals("en curso", ignoreCase = true)

                        AgendaItem(
                            walk = walk,
                            isStarted = isStarted,
                            onAction = {
                                if (isStarted) {
                                    onWalkStarted(walk.id)
                                } else {
                                    viewModel.startWalk(walk.id) {
                                        onWalkStarted(walk.id)
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AgendaItem(
    walk: WalkResponseDto,
    isStarted: Boolean,
    onAction: () -> Unit
) {
    Card(
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = walk.scheduledAt, style = MaterialTheme.typography.labelLarge, color = Color.Blue)
                Spacer(modifier = Modifier.weight(1f))
                Badge(containerColor = if(isStarted) Color(0xFFFF9800) else Color(0xFF4CAF50)) {
                    Text(if(isStarted) "EN CURSO" else walk.status, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Mascota: ${walk.pet.name}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(text = "Dirección ID: ${walk.userAddressId ?: "Sin dirección"}")

            if (!walk.notes.isNullOrEmpty()) {
                Text(text = "Notas: ${walk.notes}", style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onAction,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isStarted) Color(0xFFFF9800) else Color(0xFF4CAF50)
                )
            ) {
                Text(if (isStarted) "RETOMAR PASEO" else "INICIAR PASEO")
            }
        }
    }
}