package com.jjstudy.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizRecordDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: QuizRecordEntity): Long

    @Query(
        """
        SELECT * FROM quiz_records
        WHERE (:topicId IS NULL OR topicId = :topicId)
        ORDER BY completedAtEpochMs DESC
        LIMIT 10
        """
    )
    fun observeRecent10(topicId: String?): Flow<List<QuizRecordEntity>>

    @Query(
        """
        SELECT * FROM quiz_records
        WHERE (:topicId IS NULL OR topicId = :topicId)
        ORDER BY score DESC, accuracyPercent DESC, (CAST(elapsedTimeMs AS REAL) / CASE WHEN totalQuestions > 0 THEN totalQuestions ELSE 1 END) ASC, completedAtEpochMs ASC
        LIMIT 10
        """
    )
    fun observeTop10(topicId: String?): Flow<List<QuizRecordEntity>>

    @Query("DELETE FROM quiz_records")
    suspend fun deleteAll()
}
