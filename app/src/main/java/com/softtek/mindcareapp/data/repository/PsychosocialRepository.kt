package com.softtek.mindcareapp.data.repository

import com.softtek.mindcareapp.data.local.PsychosocialDao
import com.softtek.mindcareapp.data.model.PsychosocialAnswer
import com.softtek.mindcareapp.data.remote.ApiClient
import com.softtek.mindcareapp.data.remote.AnswerBody
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PsychosocialRepository @Inject constructor(
    private val psychosocialDao: PsychosocialDao
) {
    fun getAllAnswers(): Flow<List<PsychosocialAnswer>> = psychosocialDao.getAllAnswers()

    suspend fun insertAnswer(answer: PsychosocialAnswer) {
        // 1) salva local
        psychosocialDao.insertAnswer(answer)

        // 2) tenta enviar para API
        withContext(Dispatchers.IO) {
            try {
                ApiClient.instance.postAnswer(
                    AnswerBody(
                        anonId = "local",                 // TODO: trocar por AnonId real
                        questionId = "Q1",                // TODO: mapear do seu PsychosocialAnswer
                        answer = "1",                     // TODO: mapear do seu PsychosocialAnswer
                        timestamp = System.currentTimeMillis()
                    )
                )
            } catch (_: Exception) { }
        }
    }

    suspend fun insertAllAnswers(answers: List<PsychosocialAnswer>) {
        // 1) salva local
        psychosocialDao.insertAll(answers)

        // 2) envia em lote
        withContext(Dispatchers.IO) {
            try {
                val bodies = answers.map {
                    AnswerBody(
                        anonId = "local",                 // TODO: mapear
                        questionId = "Q1",                // TODO: mapear
                        answer = "1",                     // TODO: mapear
                        timestamp = System.currentTimeMillis()
                    )
                }
                ApiClient.instance.postAnswers(bodies)
            } catch (_: Exception) { }
        }
    }

    /**
     * Não há endpoint GET de psychosocial no backend atual.
     * Mantemos o método para futura expansão (no-op por enquanto).
     */
    suspend fun syncAnswers() {
        // no-op por enquanto
    }

    suspend fun clearAnswers() = psychosocialDao.clearAnswers()
}
