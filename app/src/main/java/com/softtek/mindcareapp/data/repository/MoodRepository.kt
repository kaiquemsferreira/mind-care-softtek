package com.softtek.mindcareapp.data.repository

import com.softtek.mindcareapp.data.local.MoodDao
import com.softtek.mindcareapp.data.model.MoodEntry
import com.softtek.mindcareapp.data.prefs.AnonIdStore
import com.softtek.mindcareapp.data.remote.ApiClient
import com.softtek.mindcareapp.data.remote.MoodBody
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MoodRepository @Inject constructor(
    private val dao: MoodDao,
    private val anonIdStore: AnonIdStore
) {
    fun getAllMoods(): Flow<List<MoodEntry>> = dao.getAll()

    suspend fun insertMood(entry: MoodEntry) {
        // 1) salva local (offline-first)
        dao.insert(entry)

        // 2) envia para API com anonId persistente
        withContext(Dispatchers.IO) {
            try {
                val anonId = anonIdStore.getOrCreate()
                val resp = ApiClient.instance.postMood(
                    MoodBody(
                        anonId = anonId,
                        mood = entry.mood,
                        timestamp = entry.timestamp ?: System.currentTimeMillis(),
                        notes = entry.notes
                    )
                )
                if (resp.isSuccessful) {
                    android.util.Log.d("MOOD_REPO", "POST /moods OK (HTTP ${resp.code()})")
                } else {
                    android.util.Log.e("MOOD_REPO", "POST /moods falhou (HTTP ${resp.code()})")
                }
            } catch (e: Exception) {
                android.util.Log.e("MOOD_REPO", "Erro ao chamar POST /moods: ${e.message}", e)
            }
        }
    }

    /**
     * Sincroniza do backend para o Room:
     * - Busca GET /moods (List<MoodBody>)
     * - Mapeia para MoodEntry
     * - Substitui todo o conteúdo local por esse snapshot remoto (replaceAllFromRemote)
     */
    suspend fun syncMoods() {
        withContext(Dispatchers.IO) {
            try {
                val remote: List<MoodBody> = ApiClient.instance.getMoods()

                val mapped: List<MoodEntry> = remote.map { r ->
                    MoodEntry(
                        mood = r.mood,
                        notes = r.notes,
                        timestamp = r.timestamp
                    )
                }

                dao.replaceAllFromRemote(mapped)
                android.util.Log.d("MOOD_REPO", "SYNC ok: ${mapped.size} itens aplicados ao Room")
            } catch (e: Exception) {
                android.util.Log.e("MOOD_REPO", "SYNC erro: ${e.message}", e)
            }
        }
    }
}
