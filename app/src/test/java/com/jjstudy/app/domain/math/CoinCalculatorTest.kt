package com.jjstudy.app.domain.math

import com.jjstudy.app.domain.model.MathProblem
import com.jjstudy.app.domain.model.MathTopic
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
    fun `difficulty multiplier computes digit, subtraction, and carry-borrow accurately to 3 decimals`() {
        // 1-digit + 1-digit, no carry: 1.0 * 1.0 = 1.000 -> 1,000 milliCoins
        val easy = CoinCalculator.difficultyFor(
            MathTopic.ADDITION_2_PLUS_1,
            MathProblem(0, 3, 4, "+", 7)
        )
        assertEquals(1_000L, easy.rewardMilliCoins)

        // 4-digit + 4-digit, no carry: 1.3 * 1.3 = 1.690 -> 1,690 milliCoins
        val fourPlusFour = CoinCalculator.difficultyFor(
            MathTopic.ADDITION_2_PLUS_1,
            MathProblem(0, 1111, 2222, "+", 3333)
        )
        assertEquals(1_690L, fourPlusFour.rewardMilliCoins)
        assertEquals(1, fourPlusFour.rewardCoins) // floor(1.690) == 1

        // 4-digit - 4-digit, with borrow: 1.3 * 1.3 * 1.1 * 1.1 = 2.0449 -> 2,045 milliCoins
        val fourMinusFourBorrow = CoinCalculator.difficultyFor(
            MathTopic.ADDITION_2_PLUS_1,
            MathProblem(0, 5000, 1234, "-", 3766)
        )
        assertEquals(2_045L, fourMinusFourBorrow.rewardMilliCoins)
        assertEquals(2, fourMinusFourBorrow.rewardCoins) // floor(2.045) == 2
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
        assertEquals(0L, eval.answerMilliCoins)
        assertEquals(0L, eval.comboBonusMilliCoins)
    }

    @Test
    fun `character unlock pricing starts at 10 then increases by 50 per character`() {
        assertFalse(CoinCalculator.canUnlockFirstCharacter(9))
        assertTrue(CoinCalculator.canUnlockFirstCharacter(10))
        assertEquals(10, CoinCalculator.characterUnlockPrice(unlockedCount = 0))
        assertEquals(50, CoinCalculator.characterUnlockPrice(unlockedCount = 1))
        assertEquals(100, CoinCalculator.characterUnlockPrice(unlockedCount = 2))
        assertEquals(150, CoinCalculator.characterUnlockPrice(unlockedCount = 3))
    }

    @Test
    fun `integrated score rewards 20q at 1_1s over 10q at 1_0s and scales by accuracy`() {
        val score10q1s = CoinCalculator.calculateIntegratedScore(10, 10, 10_000L)
        val score20q1_1s = CoinCalculator.calculateIntegratedScore(20, 20, 22_000L)
        val score10q90pct = CoinCalculator.calculateIntegratedScore(10, 9, 10_000L)

        assertEquals(1000, score10q1s)
        assertTrue("20q at 1.1s ($score20q1_1s) should beat 10q at 1.0s ($score10q1s)", score20q1_1s > score10q1s)
        assertEquals(900, score10q90pct)
    }
}
