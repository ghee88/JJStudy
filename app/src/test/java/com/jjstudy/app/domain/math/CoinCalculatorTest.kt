package com.jjstudy.app.domain.math

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CoinCalculatorTest {

    @Test
    fun `combo bonus awards +1 at 5, +2 at 10, +3 at 15`() {
        assertEquals(0, CoinCalculator.comboBonusFor(4))
        assertEquals(1, CoinCalculator.comboBonusFor(5))
        assertEquals(0, CoinCalculator.comboBonusFor(6))
        assertEquals(2, CoinCalculator.comboBonusFor(10))
        assertEquals(3, CoinCalculator.comboBonusFor(15))
    }

    @Test
    fun `timely first-try correct answers increment combo and award milestone bonus`() {
        var combo = 0
        var totalAnswerCoins = 0
        var totalComboBonus = 0
        for (i in 1..10) {
            val eval = CoinCalculator.evaluateAnswer(
                isCorrect = true,
                hadWrongAttemptOnCurrent = false,
                withinTimeLimit = true,
                currentCombo = combo
            )
            assertTrue(eval.isCorrect)
            assertTrue(eval.countsAsFirstTryCorrect)
            combo = eval.newCombo
            totalAnswerCoins += eval.answerCoins
            totalComboBonus += eval.comboBonusCoins
            if (i == 5) assertEquals(1, eval.comboBonusCoins)
            if (i == 10) assertEquals(2, eval.comboBonusCoins)
        }
        assertEquals(10, combo)
        assertEquals(10, totalAnswerCoins)
        assertEquals(3, totalComboBonus) // +1 at 5, +2 at 10
    }

    @Test
    fun `timeout correct answer counts for accuracy but gives 0 coins and resets combo`() {
        val eval = CoinCalculator.evaluateAnswer(
            isCorrect = true,
            hadWrongAttemptOnCurrent = false,
            withinTimeLimit = false,
            currentCombo = 4
        )
        assertTrue(eval.isCorrect)
        assertTrue(eval.countsAsFirstTryCorrect)
        assertTrue(eval.timedOutNoCoin)
        assertEquals(0, eval.newCombo)
        assertEquals(0, eval.answerCoins)
        assertEquals(0, eval.comboBonusCoins)
    }

    @Test
    fun `wrong answer resets combo and gives 0 coins`() {
        val eval = CoinCalculator.evaluateAnswer(
            isCorrect = false,
            hadWrongAttemptOnCurrent = false,
            withinTimeLimit = true,
            currentCombo = 7
        )
        assertFalse(eval.isCorrect)
        assertEquals(0, eval.newCombo)
        assertEquals(0, eval.answerCoins)
        assertEquals(0, eval.comboBonusCoins)
    }

    @Test
    fun `character unlock pricing is 10 for first after 10 questions and 100 afterwards`() {
        assertFalse(CoinCalculator.canUnlockFirstCharacter(9))
        assertTrue(CoinCalculator.canUnlockFirstCharacter(10))
        assertEquals(10, CoinCalculator.characterUnlockPrice(unlockedCount = 0))
        assertEquals(100, CoinCalculator.characterUnlockPrice(unlockedCount = 1))
        assertEquals(100, CoinCalculator.characterUnlockPrice(unlockedCount = 4))
    }
}
