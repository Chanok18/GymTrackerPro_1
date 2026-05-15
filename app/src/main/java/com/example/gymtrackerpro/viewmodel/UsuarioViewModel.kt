package com.example.gymtrackerpro.viewmodel

import androidx.lifecycle.ViewModel
import com.example.gymtrackerpro.data.model.Usuario
import com.example.gymtrackerpro.data.repository.UsuarioRepository
import kotlinx.coroutines.flow.Flow

class UsuarioViewModel(private val repository: UsuarioRepository) : ViewModel() {

    fun obtenerUsuario(id: Int): Flow<Usuario?> {
        return repository.obtenerUsuario(id)
    }
}
