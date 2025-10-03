package com.softtek.mindcareapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.softtek.mindcareapp.data.model.*

@Database(entities = [MoodEntry::class, ProgressEntry::class, PsychosocialAnswer::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun moodDao(): MoodDao
    abstract fun progressDao(): ProgressDao
    abstract fun psychosocialDao(): PsychosocialDao
}
