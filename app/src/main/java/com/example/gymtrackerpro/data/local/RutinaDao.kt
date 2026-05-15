package com.example.gymtrackerpro.data.local
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.gymtrackerpro.data.model.Rutina
import kotlinx.coroutines.flow.Flow
@Dao
interface RutinaDao {
    @Query("SELECT * FROM rutinas WHERE usuarioId = :usuarioId")
    fun obtenerRutinasPorUsuario(usuarioId: Int): Flow<List<Rutina>>

    @Query("SELECT * FROM rutinas WHERE id = :id")
    suspend fun obtenerRutinaPorId(id: Int): Rutina?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarRutina(rutina: Rutina)

    @Update
    suspend fun actualizarRutina(rutina: Rutina)

    @Delete
    suspend fun eliminarRutina(rutina: Rutina)
}
