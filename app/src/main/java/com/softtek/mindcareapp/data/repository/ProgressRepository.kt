package com.softtek.mindcareapp.data.repository

import com.softtek.mindcareapp.data.local.ProgressDao
import com.softtek.mindcareapp.data.model.ProgressEntry
import com.softtek.mindcareapp.data.prefs.AnonIdStore
import com.softtek.mindcareapp.data.remote.ApiClient
import com.softtek.mindcareapp.data.remote.ProgressBody
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProgressRepository @Inject constructor(
    private val progressDao: ProgressDao,
    private val anonIdStore: AnonIdStore
) {
    fun getAllProgress(): Flow<List<ProgressEntry>> = progressDao.getAll()

    suspend fun insertProgress(entry: ProgressEntry) {
        // 1) salva local (offline-first)
        progressDao.insert(entry)

        // 2) envia remoto com anonId real
        withContext(Dispatchers.IO) {
            try {
                val anonId = anonIdStore.getOrCreate()
                val resp = ApiClient.instance.postProgress(
                    ProgressBody(
                        anonId = anonId,
                        score = entry.score,          // agora usando o campo real do modelo
                        timestamp = entry.timestamp   // Long não nulo
                    )
                )
                if (resp.isSuccessful) {
                    android.util.Log.d("PROGRESS_REPO", "POST /progress OK (HTTP ${resp.code()})")
                } else {
                    android.util.Log.e("PROGRESS_REPO", "POST /progress falhou (HTTP ${resp.code()})")
                }
            } catch (e: Exception) {
                android.util.Log.e("PROGRESS_REPO", "Erro ao enviar progress: ${e.message}", e)
            }
        }
    }

    suspend fun syncProgress() {
        withContext(Dispatchers.IO) {
            try {
                val remote = ApiClient.instance.getProgress()
                // Se quiser espelhar no Room, descomente as linhas abaixo e ajuste o mapping conforme seu DTO:
                // val mapped = remote.map { r ->
                //     ProgressEntry(
                //         score = r.score,
                //         timestamp = r.timestamp,
                //         description = null
                //     )
                // }
                // progressDao.replaceAllFromRemote(mapped)
                android.util.Log.d("PROGRESS_REPO", "SYNC ok: ${remote.size} itens")
            } catch (e: Exception) {
                android.util.Log.e("PROGRESS_REPO", "SYNC erro: ${e.message}", e)
            }
        }
    }

    suspend fun deleteProgress(entry: ProgressEntry) = progressDao.delete(entry)
    suspend fun clearAllProgress() = progressDao.clearAll()
}
