package com.example.gymtrackerpro.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gymtrackerpro.data.model.Usuario
import com.example.gymtrackerpro.data.repository.UsuarioRepository
import kotlinx.coroutines.launch

class RegistroViewModel(private val repository: UsuarioRepository) : ViewModel() {

    // Estados para los campos del formulario
    var nombre by mutableStateOf("")
    var email by mutableStateOf("")
    var contrasena by mutableStateOf("")

    // Estado para manejar mensajes de éxito o error
    var mensajeError by mutableStateOf<String?>(null)

    fun registrarUsuario(onSuccess: () -> Unit) {
        // Validación básica
        if (nombre.isBlank() || email.isBlank() || contrasena.isBlank()) {
            mensajeError = "Por favor, completa todos los campos"
            return
        }
        viewModelScope.launch {
            try {
                val nuevoUsuario = Usuario(
                    nombre = nombre,
                    email = email,
                    contrasena = contrasena
                )
                repository.registrarUsuario(nuevoUsuario)
                onSuccess() // Navegamos hacia atrás o al login
            } catch (e: Exception) {
                mensajeError = "Error al registrar: ${e.message}"
            }
        }
    }
}
