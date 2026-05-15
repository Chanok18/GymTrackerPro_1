package com.example.gymtrackerpro.data.repository

import com.example.gymtrackerpro.data.local.RutinaDao
import com.example.gymtrackerpro.data.model.Rutina
import kotlinx.coroutines.flow.Flow

class RutinaRepository(private val rutinaDao: RutinaDao) {

    fun obtenerRutinas(usuarioId: Int): Flow<List<Rutina>> {
        return rutinaDao.obtenerRutinasPorUsuario(usuarioId)
    }

    suspend fun obtenerRutinaPorId(id: Int): Rutina? {
        return rutinaDao.obtenerRutinaPorId(id)
    }

    suspend fun insertarRutina(rutina: Rutina) {
        rutinaDao.insertarRutina(rutina)
    }

    suspend fun actualizarRutina(rutina: Rutina) {
        rutinaDao.actualizarRutina(rutina)
    }

    suspend fun eliminarRutina(rutina: Rutina) {
        rutinaDao.eliminarRutina(rutina)
    }
}
