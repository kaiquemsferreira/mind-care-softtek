package com.softtek.mindcareapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.softtek.mindcareapp.data.model.PsychosocialAnswer
import com.softtek.mindcareapp.data.model.PsychosocialQuestion
import com.softtek.mindcareapp.data.repository.PsychosocialRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PsychosocialViewModel @Inject constructor(
    private val repository: PsychosocialRepository
) : ViewModel() {

    private val _questions = MutableStateFlow<List<PsychosocialQuestion>>(emptyList())
    val questions: StateFlow<List<PsychosocialQuestion>> = _questions

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        _questions.value = listOf(
            PsychosocialQuestion(1, "Sinto-me sobrecarregado(a) com minhas tarefas de trabalho."),
            PsychosocialQuestion(2, "Tenho dificuldade para me desligar do trabalho após o expediente."),
            PsychosocialQuestion(3, "Sinto que recebo apoio emocional no ambiente de trabalho."),
            PsychosocialQuestion(4, "Sinto-me ansioso(a) ou estressado(a) frequentemente por causa do trabalho."),
            PsychosocialQuestion(5, "Tenho tempo suficiente para realizar minhas atividades com calma.")
        )
    }

    fun updateAnswer(questionId: Int, selected: Int) {
        _questions.value = _questions.value.map {
            if (it.id == questionId) it.copy(selectedAnswer = selected) else it
        }
    }

    fun submitAnswers() {
        viewModelScope.launch {
            try {
                val answers = _questions.value.filter { it.selectedAnswer != null }.map {
                    PsychosocialAnswer(
                        questionId = it.id,
                        questionText = it.text,
                        answerValue = it.selectedAnswer!!
                    )
                }
                repository.insertAllAnswers(answers)
            } catch (e: Exception) {
                e.printStackTrace()
                // Aqui você pode exibir um Toast ou Snackbar para informar a falha.
            }
        }
    }

    fun sync() {
        viewModelScope.launch {
            try {
                repository.syncAnswers()
            } catch (e: Exception) {
                e.printStackTrace()
                // Aqui você pode logar ou mostrar erro de sincronização.
            }
        }
    }
}
