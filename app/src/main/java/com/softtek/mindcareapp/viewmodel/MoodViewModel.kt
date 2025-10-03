package com.softtek.mindcareapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.softtek.mindcareapp.data.repository.MoodRepository
import com.softtek.mindcareapp.data.model.MoodEntry
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
import android.util.Log

// + opcional: ping do backend
import com.softtek.mindcareapp.data.remote.ApiClient

@HiltViewModel
class MoodViewModel @Inject constructor(
    private val moodRepository: MoodRepository
) : ViewModel() {

    val moodList = moodRepository.getAllMoods()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    /**
     * ✅ Método seguro para adicionar mood sem crash.
     * Mantive exatamente a mesma assinatura que você já usa.
     */
    fun addMoodSafely(mood: String, notes: String?) {
        viewModelScope.launch {
            try {
                // Se o seu MoodEntry tiver mais campos (anonId/timestamp),
                // o repository pode preencher. Mantive como estava no seu código.
                moodRepository.insertMood(MoodEntry(mood = mood, notes = notes))
            } catch (e: Exception) {
                Log.e("MoodViewModel", "Erro ao inserir mood: ${e.message}", e)
            }
        }
    }

    /**
     * ⚠️ Método antigo — pode manter ou excluir
     */
    fun addMood(mood: String, notes: String?) {
        viewModelScope.launch {
            moodRepository.insertMood(MoodEntry(mood = mood, notes = notes))
        }
    }

    /**
     * ✅ Método de sincronização com API remota.
     */
    fun sync() {
        viewModelScope.launch {
            try {
                moodRepository.syncMoods()
            } catch (e: Exception) {
                Log.e("MoodViewModel", "Erro ao sincronizar moods: ${e.message}", e)
            }
        }
    }

    /**
     * 🧪 Teste rápido de conectividade com o backend (GET /)
     * Olhe o Logcat com o filtro "API_TEST".
     */
    fun pingBackend() {
        viewModelScope.launch {
            try {
                val resp = ApiClient.instance.ping()
                Log.d("API_TEST", "Ping OK: $resp")
            } catch (e: Exception) {
                Log.e("API_TEST", "Erro no ping: ${e.message}", e)
            }
        }
    }
}
