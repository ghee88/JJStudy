package com.jjstudy.app.data.local

import org.junit.Assert.assertEquals
import org.junit.Test

class HistorySortingTest {

    @Test
    fun `top 10 sorts by accuracy DESC then avgTimePerQuestion ASC then older completedAt ASC`() {
        // 90% accuracy -> lowest rank
        val r1 = QuizRecordEntity(
            id = 1, topicId = "multiplication_table",
            totalQuestions = 10, correctCount = 9, accuracyPercent = 90f,
            elapsedTimeMs = 15_000L, maxCombo = 5, earnedCoins = 12,
            completedAtEpochMs = 1_000L, settingsSummary = ""
        )
        // 100% accuracy, 10q in 20s => 2.0s/q (later)
        val r2 = QuizRecordEntity(
            id = 2, topicId = "multiplication_table",
            totalQuestions = 10, correctCount = 10, accuracyPercent = 100f,
            elapsedTimeMs = 20_000L, maxCombo = 10, earnedCoins = 18,
            completedAtEpochMs = 5_000L, settingsSummary = ""
        )
        // 100% accuracy, 20q in 30s => 1.5s/q (faster avg than r2 even though total time 30s > 20s!)
        val r3 = QuizRecordEntity(
            id = 3, topicId = "multiplication_table",
            totalQuestions = 20, correctCount = 20, accuracyPercent = 100f,
            elapsedTimeMs = 30_000L, maxCombo = 20, earnedCoins = 35,
            completedAtEpochMs = 4_000L, settingsSummary = ""
        )
        // 100% accuracy, 10q in 15s => 1.5s/q (same avg as r3, older completedAt => ranks #1!)
        val r4 = QuizRecordEntity(
            id = 4, topicId = "multiplication_table",
            totalQuestions = 10, correctCount = 10, accuracyPercent = 100f,
            elapsedTimeMs = 15_000L, maxCombo = 10, earnedCoins = 18,
            completedAtEpochMs = 2_000L, settingsSummary = ""
        )

        val sorted = listOf(r1, r2, r3, r4).sortedWith(QuizRecordEntity.TOP_10_COMPARATOR)
        assertEquals(listOf(4L, 3L, 2L, 1L), sorted.map { it.id })
    }
}
