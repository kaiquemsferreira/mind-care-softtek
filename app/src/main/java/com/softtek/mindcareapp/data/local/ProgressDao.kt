package com.softtek.mindcareapp.data.local

import androidx.room.*
import com.softtek.mindcareapp.data.model.ProgressEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(progressEntry: ProgressEntry)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entries: List<ProgressEntry>)

    @Query("SELECT * FROM progress_entries ORDER BY timestamp DESC")
    fun getAll(): Flow<List<ProgressEntry>>

    @Delete
    suspend fun delete(progressEntry: ProgressEntry)

    @Query("DELETE FROM progress_entries")
    suspend fun clearAll()

    @Transaction
    suspend fun replaceAllFromRemote(entries: List<ProgressEntry>) {
        clearAll()
        if (entries.isNotEmpty()) {
            insertAll(entries)
        }
    }
}
