package com.softtek.mindcareapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "progress_entries")
data class ProgressEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val description: String? = null,
    val score: Int,
    val timestamp: Long = System.currentTimeMillis()
)
