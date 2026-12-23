package com.jjstudy.app.domain.math

/**
 * 코인 보상, 콤보 보너스, 문항별 제한시간 및 캐릭터 해금 가격 규칙을 관리합니다.
 */
object CoinCalculator {
    const val FIRST_CHARACTER_REQUIRED_QUESTIONS = 10
    const val FIRST_CHARACTER_PRICE = 10
    const val ADDITIONAL_CHARACTER_PRICE = 100

    const val COMPLETION_BONUS_COINS = 2
    const val PERFECT_BONUS_COINS = 3

    data class AnswerEvaluation(
        val isCorrect: Boolean,
        val countsAsFirstTryCorrect: Boolean,
        val newCombo: Int,
        val answerCoins: Int,
        val comboBonusCoins: Int,
        val hitComboMilestone: Boolean,
        val timedOutNoCoin: Boolean
    )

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
        currentCombo: Int
    ): AnswerEvaluation {
        if (!isCorrect) {
            return AnswerEvaluation(
                isCorrect = false,
                countsAsFirstTryCorrect = false,
                newCombo = 0,
                answerCoins = 0,
                comboBonusCoins = 0,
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
                answerCoins = 0,
                comboBonusCoins = 0,
                hitComboMilestone = false,
                timedOutNoCoin = true
            )
        }

        if (!firstTry) {
            // 이미 한 번 틀린 뒤 재도전으로 맞춘 경우: 통과하지만 코인/콤보 없음
            return AnswerEvaluation(
                isCorrect = true,
                countsAsFirstTryCorrect = false,
                newCombo = 0,
                answerCoins = 0,
                comboBonusCoins = 0,
                hitComboMilestone = false,
                timedOutNoCoin = false
            )
        }

        // 첫 시도에 제한시간 내 정답!
        val nextCombo = currentCombo + 1
        val comboBonus = comboBonusFor(nextCombo)
        return AnswerEvaluation(
            isCorrect = true,
            countsAsFirstTryCorrect = true,
            newCombo = nextCombo,
            answerCoins = 1,
            comboBonusCoins = comboBonus,
            hitComboMilestone = comboBonus > 0,
            timedOutNoCoin = false
        )
    }

    fun completionBonus(totalQuestions: Int): Int =
        if (totalQuestions >= 10) COMPLETION_BONUS_COINS else 0

    fun perfectBonus(totalQuestions: Int, correctCount: Int): Int =
        if (totalQuestions >= 10 && correctCount == totalQuestions) PERFECT_BONUS_COINS else 0

    fun characterUnlockPrice(unlockedCount: Int): Int =
        if (unlockedCount == 0) FIRST_CHARACTER_PRICE else ADDITIONAL_CHARACTER_PRICE

    fun canUnlockFirstCharacter(totalSolvedQuestions: Int): Boolean =
        totalSolvedQuestions >= FIRST_CHARACTER_REQUIRED_QUESTIONS
}
