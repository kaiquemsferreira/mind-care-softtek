package com.softtek.mindcareapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mood_entries")
data class MoodEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val mood: String,
    val timestamp: Long? = null,
    val notes: String? = null
)

