package com.tuapp.huellaspaseador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.tuapp.huellaspaseador.domain.repository.PaseadorRepository
import com.tuapp.huellaspaseador.presentation.navigation.AppNavigation // <--- Importante
import com.tuapp.huellaspaseador.ui.theme.HuellasPaseadorTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var repository: PaseadorRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Verificamos si hay token para decidir pantalla de inicio
        val startDestination = if (repository.getToken() != null) "home" else "login"

        setContent {
            HuellasPaseadorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Llamamos a la navegación externa
                    AppNavigation(
                        startDestination = startDestination,
                        repository = repository
                    )
                }
            }
        }
    }
}
// ¡Borra la función AppNavigation de aquí abajo si todavía la tienes!