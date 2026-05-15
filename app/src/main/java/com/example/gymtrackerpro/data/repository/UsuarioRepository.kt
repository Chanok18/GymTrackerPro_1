package com.example.gymtrackerpro.data.repository

import com.example.gymtrackerpro.data.local.UsuarioDao
import com.example.gymtrackerpro.data.model.Usuario
import kotlinx.coroutines.flow.Flow

class UsuarioRepository(private val usuarioDao: UsuarioDao) {

    suspend fun registrarUsuario(usuario: Usuario) {
        usuarioDao.insertarUsuario(usuario)
    }

    suspend fun login(email: String, contrasena: String): Usuario? {
        return usuarioDao.login(email, contrasena)
    }

    fun obtenerUsuario(id: Int): Flow<Usuario?> {
        return usuarioDao.obtenerUsuarioPorId(id)
    }
}
