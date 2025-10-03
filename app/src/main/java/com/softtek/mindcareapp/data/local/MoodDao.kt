package com.softtek.mindcareapp.data.local

import androidx.room.*
import com.softtek.mindcareapp.data.model.MoodEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: MoodEntry)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entries: List<MoodEntry>)

    @Query("DELETE FROM mood_entries")
    suspend fun clearAll()

    @Transaction
    suspend fun replaceAllFromRemote(entries: List<MoodEntry>) {
        clearAll()
        if (entries.isNotEmpty()) insertAll(entries)
    }

    @Query("SELECT * FROM mood_entries ORDER BY timestamp DESC")
    fun getAll(): Flow<List<MoodEntry>>
}
