package com.softtek.mindcareapp.data.local

import androidx.room.*
import com.softtek.mindcareapp.data.model.PsychosocialAnswer
import kotlinx.coroutines.flow.Flow

@Dao
interface PsychosocialDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnswer(answer: PsychosocialAnswer)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(answers: List<PsychosocialAnswer>)

    @Query("SELECT * FROM psychosocial_answers ORDER BY timestamp DESC")
    fun getAllAnswers(): Flow<List<PsychosocialAnswer>>

    @Query("DELETE FROM psychosocial_answers")
    suspend fun clearAnswers()
}
