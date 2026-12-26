package com.jjstudy.app.domain.math

import com.jjstudy.app.domain.model.MathProblem
import com.jjstudy.app.domain.model.MathTopic
import kotlin.math.roundToInt

/**
 * 코인 보상(난이도 배율), 콤보 보너스, 통합 점수(Top 10), 캐릭터 해금 가격 규칙을 관리합니다.
 */
object CoinCalculator {
    const val FIRST_CHARACTER_REQUIRED_QUESTIONS = 10
    const val FIRST_CHARACTER_PRICE = 10
    const val CHARACTER_PRICE_STEP = 50

    const val BASE_QUESTION_COINS = 1
    const val COMPLETION_BONUS_COINS = 2
    const val PERFECT_BONUS_COINS = 3

    data class DifficultyBreakdown(
        val leftDigitMult: Double = 1.0,
        val rightDigitMult: Double = 1.0,
        val subtractionMult: Double = 1.0,
        val carryBorrowMult: Double = 1.0,
        val multiplicationMult: Double = 1.0
    ) {
        val totalMultiplier: Double
            get() = leftDigitMult * rightDigitMult * subtractionMult * carryBorrowMult * multiplicationMult

        /** 소수점 셋째자리까지 정밀 계산된 코인 (1코인 = 1000 milliCoins) */
        val rewardMilliCoins: Long
            get() = (BASE_QUESTION_COINS * 1000.0 * totalMultiplier).roundToInt().toLong().coerceAtLeast(1000L)

        val rewardDisplayCoins: Double
            get() = rewardMilliCoins / 1000.0

        val rewardCoins: Int
            get() = (rewardMilliCoins / 1000L).toInt()

        fun badges(): List<String> = buildList {
            if (leftDigitMult > 1.0 || rightDigitMult > 1.0) {
                val digitProd = leftDigitMult * rightDigitMult
                add("자릿수 ×${"%.2f".format(digitProd).trimEnd('0').trimEnd('.')}")
            }
            if (subtractionMult > 1.0) add("뺄셈 ×1.1")
            if (carryBorrowMult > 1.0) add("올림/내림 ×1.1")
            if (multiplicationMult > 1.0) add("큰 단 ×${"%.1f".format(multiplicationMult)}")
        }
    }

    data class AnswerEvaluation(
        val isCorrect: Boolean,
        val countsAsFirstTryCorrect: Boolean,
        val newCombo: Int,
        val answerMilliCoins: Long,
        val comboBonusMilliCoins: Long,
        val hitComboMilestone: Boolean,
        val timedOutNoCoin: Boolean
    ) {
        val answerCoins: Int get() = (answerMilliCoins / 1000L).toInt()
        val comboBonusCoins: Int get() = (comboBonusMilliCoins / 1000L).toInt()
    }

    fun digitMultiplier(value: Int): Double {
        val digits = kotlin.math.abs(value).toString().length.coerceIn(1, 4)
        return when (digits) {
            1 -> 1.0
            2 -> 1.1
            3 -> 1.2
            else -> 1.3
        }
    }

    fun difficultyFor(topic: MathTopic, problem: MathProblem): DifficultyBreakdown {
        return when (topic) {
            MathTopic.ADDITION_2_PLUS_1 -> {
                val leftM = digitMultiplier(problem.operandA)
                val rightM = digitMultiplier(problem.operandB)
                val isSub = problem.operatorSymbol == "-"
                val subM = if (isSub) 1.1 else 1.0
                val hasCarryOrBorrow = if (isSub) {
                    MathProblemGenerator.hasAnyBorrow(problem.operandA, problem.operandB)
                } else {
                    MathProblemGenerator.hasAnyCarry(problem.operandA, problem.operandB)
                }
                val cbM = if (hasCarryOrBorrow) 1.1 else 1.0
                DifficultyBreakdown(
                    leftDigitMult = leftM,
                    rightDigitMult = rightM,
                    subtractionMult = subM,
                    carryBorrowMult = cbM
                )
            }

            MathTopic.MULTIPLICATION_TABLE -> {
                val multM = when {
                    problem.operandA >= 8 -> 1.2
                    problem.operandA >= 6 -> 1.1
                    else -> 1.0
                }
                DifficultyBreakdown(multiplicationMult = multM)
            }

            MathTopic.HANJA_QUIZ, MathTopic.HANJA_MOCK_EXAM -> DifficultyBreakdown()
        }
    }

    /**
     * 5연속 정답마다 단계별 콤보 보너스 지급:
     * 5콤보 -> +1코인, 10콤보 -> +2코인, 15콤보 -> +3코인 ...
     */
    fun comboBonusFor(combo: Int): Int {
        return if (combo > 0 && combo % 5 == 0) combo / 5 else 0
    }

    fun evaluateAnswer(
        isCorrect: Boolean,
        hadWrongAttemptOnCurrent: Boolean,
        withinTimeLimit: Boolean,
        currentCombo: Int,
        questionRewardMilliCoins: Long = BASE_QUESTION_COINS * 1000L
    ): AnswerEvaluation {
        if (!isCorrect) {
            return AnswerEvaluation(
                isCorrect = false,
                countsAsFirstTryCorrect = false,
                newCombo = 0,
                answerMilliCoins = 0L,
                comboBonusMilliCoins = 0L,
                hitComboMilestone = false,
                timedOutNoCoin = false
            )
        }

        val firstTry = !hadWrongAttemptOnCurrent
        if (!withinTimeLimit) {
            // 제한시간 초과 후 정답: 정답률에는 반영(첫 시도 기준)되지만 코인 미지급 & 콤보 초기화
            return AnswerEvaluation(
                isCorrect = true,
                countsAsFirstTryCorrect = firstTry,
                newCombo = 0,
                answerMilliCoins = 0L,
                comboBonusMilliCoins = 0L,
                hitComboMilestone = false,
                timedOutNoCoin = true
            )
        }

        if (!firstTry) {
            return AnswerEvaluation(
                isCorrect = true,
                countsAsFirstTryCorrect = false,
                newCombo = 0,
                answerMilliCoins = 0L,
                comboBonusMilliCoins = 0L,
                hitComboMilestone = false,
                timedOutNoCoin = false
            )
        }

        val nextCombo = currentCombo + 1
        val comboBonus = comboBonusFor(nextCombo)
        return AnswerEvaluation(
            isCorrect = true,
            countsAsFirstTryCorrect = true,
            newCombo = nextCombo,
            answerMilliCoins = questionRewardMilliCoins,
            comboBonusMilliCoins = comboBonus * 1000L,
            hitComboMilestone = comboBonus > 0,
            timedOutNoCoin = false
        )
    }

    fun completionBonus(totalQuestions: Int): Int =
        if (totalQuestions >= 9) COMPLETION_BONUS_COINS else 0

    fun perfectBonus(totalQuestions: Int, correctCount: Int): Int =
        if (totalQuestions >= 9 && correctCount == totalQuestions) PERFECT_BONUS_COINS else 0

    /**
     * 캐릭터 해금 가격:
     * 최초(0명 해금 시): 10코인
     * 2번째(1명 해금 시): 50코인
     * 3번째(2명 해금 시): 100코인
     * 이후 50코인씩 증가 (unlockedCount * 50)
     */
    fun characterUnlockPrice(unlockedCount: Int): Int =
        if (unlockedCount <= 0) FIRST_CHARACTER_PRICE else unlockedCount * CHARACTER_PRICE_STEP

    fun canUnlockFirstCharacter(totalSolvedQuestions: Int): Boolean =
        totalSolvedQuestions >= FIRST_CHARACTER_REQUIRED_QUESTIONS

    /**
     * 통합 점수 체계 (Top 10 기준):
     * - 속도 점수: 1000 * (5.0 / (4.0 + avgSecondsPerQuestion)) -> 평균 1.0초 = 1000점
     * - 문항수 어드밴티지: 1.0 + max(0, totalQuestions - 10) * 0.01 (10문항=x1.0, 20문항=x1.1, 25문항=x1.15)
     * - 정답률 배율: correctCount / totalQuestions (100%=x1.0, 90%=x0.9)
     */
    fun calculateIntegratedScore(
        totalQuestions: Int,
        correctCount: Int,
        elapsedTimeMs: Long
    ): Int {
        if (totalQuestions <= 0 || correctCount <= 0) return 0
        val avgSec = (elapsedTimeMs.coerceAtLeast(100L) / 1000.0) / totalQuestions.toDouble()
        val speedScore = 1000.0 * (5.0 / (4.0 + avgSec))
        val questionAdvantage = 1.0 + (totalQuestions - 10).coerceAtLeast(0) * 0.01
        val accuracyRatio = (correctCount.toDouble() / totalQuestions.toDouble()).coerceIn(0.0, 1.0)
        return (speedScore * questionAdvantage * accuracyRatio).roundToInt()
    }
}
