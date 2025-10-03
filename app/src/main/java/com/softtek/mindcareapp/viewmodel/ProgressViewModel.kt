package com.softtek.mindcareapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.softtek.mindcareapp.data.model.ProgressEntry
import com.softtek.mindcareapp.data.repository.ProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProgressViewModel @Inject constructor(
    private val repository: ProgressRepository
) : ViewModel() {

    // Lista reativa do Room
    val progressList = repository.getAllProgress()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun addProgress(entry: ProgressEntry) {
        viewModelScope.launch {
            repository.insertProgress(entry)
        }
    }

    fun delete(entry: ProgressEntry) {
        viewModelScope.launch {
            repository.deleteProgress(entry)
        }
    }

    fun sync() {
        viewModelScope.launch {
            repository.syncProgress()
        }
    }
}

