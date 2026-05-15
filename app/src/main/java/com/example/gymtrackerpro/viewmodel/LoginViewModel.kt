package com.example.gymtrackerpro.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gymtrackerpro.data.repository.UsuarioRepository
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: UsuarioRepository) : ViewModel() {

    //estados de la UI
    var email by mutableStateOf("")
    var contrasena by mutableStateOf("")
    
    // estado x si falla
    var loginError by mutableStateOf(false)

    fun onLogin(onSuccess: (Int) -> Unit) {
        viewModelScope.launch {
            val usuario = repository.login(email, contrasena)
            if (usuario != null) {
                loginError = false
                onSuccess(usuario.id) //id usuario al navegar
            } else {
                loginError = true
            }
        }
    }
}
