package com.tuapp.huellaspaseador.presentation.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tuapp.huellaspaseador.data.remote.dto.WalkResponseDto
import com.tuapp.huellaspaseador.domain.repository.PaseadorRepository
import com.tuapp.huellaspaseador.presentation.screens.active.ActiveWalkScreen
import com.tuapp.huellaspaseador.presentation.screens.agenda.AgendaScreen
import com.tuapp.huellaspaseador.presentation.screens.auth.LoginScreen
import com.tuapp.huellaspaseador.presentation.screens.auth.RegisterScreen
import com.tuapp.huellaspaseador.presentation.screens.home.HomeScreen
import com.tuapp.huellaspaseador.presentation.screens.profile.ProfileScreen
import com.tuapp.huellaspaseador.presentation.screens.walks.PendingRequestsScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    startDestination: String,
    repository: PaseadorRepository
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {

        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("home") { popUpTo("login") { inclusive = true } }
                },
                onNavigateToRegister = { navController.navigate("register") }
            )
        }

        composable("register") {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate("home") { popUpTo("login") { inclusive = true } }
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }

        composable("home") {
            HomeScreen(
                onNavigateToSolicitudes = { navController.navigate("requests") },
                onNavigateToAgenda = { navController.navigate("agenda") },
                onNavigateToReviews = { navController.navigate("reviews") },
                onNavigateToHistory = { navController.navigate("history") },
                onNavigateToProfile = { navController.navigate("profile") },
                onLogout = {
                    repository.logout()
                    navController.navigate("login") { popUpTo(0) { inclusive = true } }
                }
            )
        }

        composable("profile") {
            ProfileScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable("requests") {
            PendingRequestsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable("agenda") {
            AgendaScreen(
                onNavigateBack = { navController.popBackStack() },
                onWalkStarted = { walkId -> navController.navigate("active_walk/$walkId") }
            )
        }

        composable("active_walk/{walkId}") { backStackEntry ->
            val walkIdStr = backStackEntry.arguments?.getString("walkId")
            val walkId = walkIdStr?.toIntOrNull() ?: 0
            ActiveWalkScreen(
                walkId = walkId,
                onWalkFinished = {
                    navController.navigate("home") { popUpTo("home") { inclusive = true } }
                }
            )
        }

        composable("history") {
            var history by remember { mutableStateOf<List<WalkResponseDto>>(emptyList()) }

            LaunchedEffect(Unit) {
                val result = repository.getWalkHistory()
                if (result.isSuccess) {
                    history = result.getOrNull() ?: emptyList()
                }
            }

            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Historial") },
                        navigationIcon = { Button(onClick = { navController.popBackStack() }) { Text("Volver") } }
                    )
                }
            ) { p ->
                LazyColumn(contentPadding = p) {
                    items(history) { walk ->
                        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                            Text(text = "Paseo con ${walk.pet.name}", style = MaterialTheme.typography.titleMedium)
                            Text(text = "Fecha: ${walk.scheduledAt}", style = MaterialTheme.typography.bodyMedium)
                            Text(text = "Estado: ${walk.status}", style = MaterialTheme.typography.bodySmall)
                        }
                        Divider()
                    }
                }
            }
        }

        composable("reviews") { Text("Pantalla Reviews (Próximamente)") }
    }
}