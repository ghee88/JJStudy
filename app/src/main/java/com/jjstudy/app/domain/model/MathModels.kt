package com.jjstudy.app.domain.model

enum class MathTopic(
    val id: String,
    val title: String,
    val shortTitle: String,
    val emoji: String
) {
    ADDITION_2_PLUS_1(
        id = "addition_2_plus_1",
        title = "덧셈/뺄셈",
        shortTitle = "덧셈/뺄셈",
        emoji = "➕➖"
    ),
    MULTIPLICATION_TABLE(
        id = "multiplication_table",
        title = "구구단 외우기",
        shortTitle = "구구단",
        emoji = "✖️"
    ),
    HANJA_QUIZ(
        id = "hanja_quiz",
        title = "한자 외우기",
        shortTitle = "한자 외우기",
        emoji = "📜"
    ),
    HANJA_MOCK_EXAM(
        id = "hanja_mock_exam",
        title = "한자 급수 모의고사",
        shortTitle = "모의고사",
        emoji = "📝"
    );

    companion object {
        val mathTopics: List<MathTopic> = listOf(ADDITION_2_PLUS_1, MULTIPLICATION_TABLE)
        val hanjaTopics: List<MathTopic> = listOf(HANJA_QUIZ, HANJA_MOCK_EXAM)

        fun fromId(id: String): MathTopic =
            entries.firstOrNull { it.id == id } ?: ADDITION_2_PLUS_1
    }
}

enum class AddSubOperation(val label: String) {
    ADD_ONLY("덧셈만"),
    SUB_ONLY("뺄셈만"),
    MIXED("덧셈+뺄셈")
}

enum class QuestionOrder(val label: String) {
    SEQUENTIAL("순서대로"),
    RANDOM("랜덤"),
    REVERSE("역순")
}

enum class CarryOption(val label: String) {
    ALL("모두"),
    NO_CARRY("받아올림/내림 없음"),
    CARRY_ONLY("받아올림/내림만")
}

enum class WrongAnswerMode(val label: String, val description: String) {
    SHAKE_AND_RETRY(
        label = "다시 입력하기",
        description = "틀리면 화면이 흔들리고 맞출 때까지 다시 풀어요"
    ),
    SKIP_TO_NEXT(
        label = "다음 문제로 넘어가기",
        description = "틀려도 바로 다음 문제로 넘어가요"
    )
}

data class QuizSettings(
    val totalQuestions: Int = 10,
    val wrongAnswerMode: WrongAnswerMode = WrongAnswerMode.SHAKE_AND_RETRY,
    /** 0이면 제한 없음. 기본 10초(제한시간 내 정답 시 코인·콤보 획득). */
    val questionTimeLimitSeconds: Int = 10,
    val soundEnabled: Boolean = true,
    // 구구단 전용 설정
    val selectedTables: Set<Int> = (2..9).toSet(),
    val multiplicationOrder: QuestionOrder = QuestionOrder.RANDOM,
    /** 구구단 순서대로/역순일 때 반복 횟수 (1회 = 선택 단 수 × 9문항) */
    val multiplicationRepeatCount: Int = 1,
    // 덧셈/뺄셈 전용 설정 (항상 랜덤 출제)
    val addSubOperation: AddSubOperation = AddSubOperation.ADD_ONLY,
    val additionLeftDigits: Int = 2,
    val additionRightDigits: Int = 1,
    val additionCarryOption: CarryOption = CarryOption.ALL,
    // 한문 전용 설정
    val hanjaGrade: HanjaGrade = HanjaGrade.GRADE_8,
    val hanjaRangeMode: HanjaRangeMode = HanjaRangeMode.CUMULATIVE
) {
    fun normalized(): QuizSettings = copy(
        totalQuestions = totalQuestions.coerceAtLeast(MIN_QUESTIONS),
        questionTimeLimitSeconds = questionTimeLimitSeconds.coerceAtLeast(0),
        selectedTables = selectedTables.filter { it in 2..9 }.toSet().ifEmpty { setOf(2) },
        multiplicationRepeatCount = multiplicationRepeatCount.coerceIn(1, 5),
        additionLeftDigits = additionLeftDigits.coerceIn(1, 4),
        additionRightDigits = additionRightDigits.coerceIn(1, 4)
    )

    fun effectiveQuestionCount(topic: MathTopic): Int {
        val norm = normalized()
        return when {
            topic == MathTopic.MULTIPLICATION_TABLE && norm.multiplicationOrder != QuestionOrder.RANDOM ->
                norm.selectedTables.size * 9 * norm.multiplicationRepeatCount
            topic == MathTopic.HANJA_MOCK_EXAM ->
                norm.hanjaGrade.mockQuestionCount
            else -> norm.totalQuestions
        }
    }

    fun summaryFor(topic: MathTopic): String {
        val norm = normalized()
        val timeText = if (norm.questionTimeLimitSeconds > 0) {
            " · 제한 ${norm.questionTimeLimitSeconds}초"
        } else {
            ""
        }
        return when (topic) {
            MathTopic.MULTIPLICATION_TABLE -> {
                val sorted = norm.selectedTables.sorted()
                val tablesText = if (sorted.size == 8) {
                    "2~9단"
                } else if (sorted.size <= 3) {
                    sorted.joinToString(",") { "${it}단" }
                } else {
                    "${sorted.first()}~${sorted.last()}단(${sorted.size}개)"
                }
                val countText = if (norm.multiplicationOrder != QuestionOrder.RANDOM) {
                    "${norm.multiplicationRepeatCount}회(${effectiveQuestionCount(topic)}문항)"
                } else {
                    "${norm.totalQuestions}문항"
                }
                "$tablesText · ${norm.multiplicationOrder.label} · $countText$timeText"
            }

            MathTopic.ADDITION_2_PLUS_1 -> {
                val digitLabel = "${digitKorean(norm.additionLeftDigits)}/${digitKorean(norm.additionRightDigits)}"
                "${norm.addSubOperation.label} · $digitLabel · ${norm.totalQuestions}문항$timeText"
            }

            MathTopic.HANJA_QUIZ -> {
                "대한검정회 ${norm.hanjaGrade.label} · ${norm.hanjaRangeMode.label} · ${norm.totalQuestions}문항$timeText"
            }

            MathTopic.HANJA_MOCK_EXAM -> {
                "대한검정회 ${norm.hanjaGrade.label} 모의고사 · ${norm.hanjaGrade.mockQuestionCount}문항 · 4지선다 · ${norm.hanjaGrade.mockTimeLimitMinutes}분"
            }
        }
    }

    companion object {
        const val MIN_QUESTIONS = 10

        fun digitKorean(digits: Int): String = when (digits) {
            1 -> "한자리"
            2 -> "두자리"
            3 -> "세자리"
            4 -> "네자리"
            else -> "${digits}자리"
        }
    }
}

data class MathProblem(
    val index: Int,
    val operandA: Int,
    val operandB: Int,
    val operatorSymbol: String,
    val answer: Int
) {
    val expression: String get() = "$operandA $operatorSymbol $operandB ="
}

data class QuizResult(
    val topic: MathTopic,
    val totalQuestions: Int,
    val correctCount: Int,
    val elapsedTimeMs: Long,
    val maxCombo: Int,
    val answerCoins: Int,
    val comboBonusCoins: Int,
    val completionBonusCoins: Int,
    val perfectBonusCoins: Int,
    val settingsSummary: String,
    val completedAtEpochMs: Long = System.currentTimeMillis()
) {
    val accuracyPercent: Float
        get() = if (totalQuestions <= 0) 0f else (correctCount.toFloat() / totalQuestions) * 100f

    val integratedScore: Int
        get() = com.jjstudy.app.domain.math.CoinCalculator.calculateIntegratedScore(
            totalQuestions = totalQuestions,
            correctCount = correctCount,
            elapsedTimeMs = elapsedTimeMs
        )

    val totalEarnedCoins: Int
        get() = answerCoins + comboBonusCoins + completionBonusCoins + perfectBonusCoins
}
