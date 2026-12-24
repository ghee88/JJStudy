package com.jjstudy.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.jjstudy.app.domain.math.CoinCalculator
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuizResult

@Entity(tableName = "quiz_records")
data class QuizRecordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val topicId: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val accuracyPercent: Float,
    val elapsedTimeMs: Long,
    val maxCombo: Int,
    val earnedCoins: Int,
    val completedAtEpochMs: Long,
    val settingsSummary: String,
    val score: Int = 0
) {
    val topic: MathTopic get() = MathTopic.fromId(topicId)

    val avgTimePerQuestionMs: Double
        get() = if (totalQuestions <= 0) elapsedTimeMs.toDouble() else elapsedTimeMs.toDouble() / totalQuestions.toDouble()

    val effectiveScore: Int
        get() = if (score > 0) score else CoinCalculator.calculateIntegratedScore(
            totalQuestions = totalQuestions,
            correctCount = correctCount,
            elapsedTimeMs = elapsedTimeMs
        )

    companion object {
        fun fromResult(result: QuizResult): QuizRecordEntity = QuizRecordEntity(
            topicId = result.topic.id,
            totalQuestions = result.totalQuestions,
            correctCount = result.correctCount,
            accuracyPercent = result.accuracyPercent,
            elapsedTimeMs = result.elapsedTimeMs,
            maxCombo = result.maxCombo,
            earnedCoins = result.totalEarnedCoins,
            completedAtEpochMs = result.completedAtEpochMs,
            settingsSummary = result.settingsSummary,
            score = result.integratedScore
        )

        /**
         * Top 10 정렬 기준:
         * 1) 통합 점수 내림차순 (속도 × 문항수 어드밴티지 × 정답률)
         * 2) 정답률 내림차순
         * 3) 문제당 평균 소요시간 오름차순
         * 4) 더 예전에 푼 기록 오름차순
         */
        val TOP_10_COMPARATOR: Comparator<QuizRecordEntity> = compareByDescending<QuizRecordEntity> {
            it.effectiveScore
        }.thenByDescending {
            it.accuracyPercent
        }.thenBy {
            it.avgTimePerQuestionMs
        }.thenBy {
            it.completedAtEpochMs
        }
    }
}
