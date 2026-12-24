package com.jjstudy.app.data.local

import org.junit.Assert.assertEquals
import org.junit.Test

class HistorySortingTest {

    @Test
    fun `top 10 sorts by integrated score DESC then older completedAt ASC`() {
        // 10q, 90% accuracy, 10s -> score 900
        val r1 = QuizRecordEntity(
            id = 1, topicId = "multiplication_table",
            totalQuestions = 10, correctCount = 9, accuracyPercent = 90f,
            elapsedTimeMs = 10_000L, maxCombo = 5, earnedCoins = 120,
            completedAtEpochMs = 1_000L, settingsSummary = ""
        )
        // 10q, 100%, 10s (1.0s/q) -> score 1000 (later)
        val r2 = QuizRecordEntity(
            id = 2, topicId = "multiplication_table",
            totalQuestions = 10, correctCount = 10, accuracyPercent = 100f,
            elapsedTimeMs = 10_000L, maxCombo = 10, earnedCoins = 150,
            completedAtEpochMs = 5_000L, settingsSummary = ""
        )
        // 20q, 100%, 22s (1.1s/q) -> score 1078 (highest!)
        val r3 = QuizRecordEntity(
            id = 3, topicId = "multiplication_table",
            totalQuestions = 20, correctCount = 20, accuracyPercent = 100f,
            elapsedTimeMs = 22_000L, maxCombo = 20, earnedCoins = 300,
            completedAtEpochMs = 4_000L, settingsSummary = ""
        )
        // 10q, 100%, 10s (1.0s/q) -> score 1000 (older than r2 -> ranks ahead of r2!)
        val r4 = QuizRecordEntity(
            id = 4, topicId = "multiplication_table",
            totalQuestions = 10, correctCount = 10, accuracyPercent = 100f,
            elapsedTimeMs = 10_000L, maxCombo = 10, earnedCoins = 150,
            completedAtEpochMs = 2_000L, settingsSummary = ""
        )

        val sorted = listOf(r1, r2, r3, r4).sortedWith(QuizRecordEntity.TOP_10_COMPARATOR)
        assertEquals(listOf(3L, 4L, 2L, 1L), sorted.map { it.id })
    }
}
