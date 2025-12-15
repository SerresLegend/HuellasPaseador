package com.tuapp.huellaspaseador.presentation.screens.walks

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PendingRequestsScreen(
    viewModel: WalksViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val state = viewModel.state
    val context = LocalContext.current

    LaunchedEffect(state.error) {
        state.error?.let { Toast.makeText(context, it, Toast.LENGTH_LONG).show() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Solicitudes Pendientes") },
                navigationIcon = {
                    Button(onClick = onNavigateBack) { Text("Volver") }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (state.pendingWalks.isEmpty()) {
                Text(
                    text = "No tienes solicitudes pendientes.",
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.pendingWalks) { walk ->
                        WalkRequestItem(
                            walk = walk,
                            onAccept = { viewModel.acceptWalk(walk.id) },
                            onReject = { viewModel.rejectWalk(walk.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WalkRequestItem(
    walk: WalkResponseDto,
    onAccept: () -> Unit,
    onReject: () -> Unit
) {
    Card(
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Mascota: ${walk.pet.name} (${walk.pet.type})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(text = "Fecha: ${walk.scheduledAt}")
            Text(text = "Duración: ${walk.durationMinutes} min")
            if (!walk.notes.isNullOrEmpty()) {
                Text(text = "Nota: ${walk.notes}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                OutlinedButton(onClick = onReject, colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red)) {
                    Text("Rechazar")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = onAccept) {
                    Text("Aceptar")
                }
            }
        }
    }
}