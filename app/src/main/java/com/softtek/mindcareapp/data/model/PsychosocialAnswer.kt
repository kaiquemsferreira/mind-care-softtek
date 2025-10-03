package com.softtek.mindcareapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "psychosocial_answers")
data class PsychosocialAnswer(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val questionId: Int,
    val questionText: String,
    val answerValue: Int,
    val timestamp: Long = System.currentTimeMillis()
)
