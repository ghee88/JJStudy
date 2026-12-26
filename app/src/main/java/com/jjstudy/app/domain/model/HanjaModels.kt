package com.jjstudy.app.domain.model

/**
 * 사단법인 대한검정회 한자급수자격검정시험(8급~3급) 공식 급수 스펙:
 * - 8급, 7급: 객관식 25문항 · 40분 · 합격 70점(18문항↑)
 * - 6급, 준5급: 객관식 50문항 · 40분 · 합격 70점(35문항↑)
 * - 5급, 준4급, 4급, 준3급, 3급: 총 100문항(객관식 50 + 주관식 50) · 60분 · 합격 70점(70문항↑)
 */
enum class HanjaGrade(
    val code: String,
    val label: String,
    val cumulativeCount: Int,
    val coinMultiplier: Double,
    val mockQuestionCount: Int,
    val mockTimeLimitMinutes: Int,
    val mockPassCount: Int,
    val mockFormatNote: String
) {
    GRADE_8("8", "8급", 30, 1.0, 25, 40, 18, "객관식 25문항 (4지선다)"),
    GRADE_7("7", "7급", 50, 1.05, 25, 40, 18, "객관식 25문항 (4지선다)"),
    GRADE_6("6", "6급", 70, 1.1, 50, 40, 35, "객관식 50문항 (4지선다)"),
    GRADE_5B("5B", "준5급", 100, 1.15, 50, 40, 35, "객관식 50문항 (4지선다)"),
    GRADE_5("5", "5급", 250, 1.25, 100, 60, 70, "객관식 50 + 주관식(실전) 50"),
    GRADE_4B("4B", "준4급", 400, 1.35, 100, 60, 70, "객관식 50 + 주관식(실전) 50"),
    GRADE_4("4", "4급", 600, 1.45, 100, 60, 70, "객관식 50 + 주관식(실전) 50"),
    GRADE_3B("3B", "준3급", 800, 1.55, 100, 60, 70, "객관식 50 + 주관식(실전) 50"),
    GRADE_3("3", "3급", 1000, 1.7, 100, 60, 70, "객관식 50 + 주관식(실전) 50");

    companion object {
        fun fromCode(code: String?): HanjaGrade =
            entries.firstOrNull { it.code == code } ?: GRADE_8
    }
}

enum class HanjaRangeMode(val label: String) {
    CUMULATIVE("누적 전체"),
    NEW_ONLY("해당 급수 신출만")
}

data class HanjaEntry(
    val character: String,
    val meaning: String,
    val sound: String,
    val grade: HanjaGrade,
    val radical: String,
    /** 각 획의 좌표 리스트 (0..255 정규화 좌표) */
    val strokes: List<List<Pair<Int, Int>>>
) {
    val meaningSound: String get() = "$meaning $sound"
    val strokeCount: Int get() = strokes.size
}

data class HanjaQuestion(
    val index: Int,
    val target: HanjaEntry,
    val choices: List<String>,
    val correctChoiceIndex: Int
)

/**
 * 대한검정회 한자급수자격검정시험(8급~3급) 급수별 공식 출제 유형.
 */
enum class HanjaMockQuestionType(
    val badge: String,
    val instruction: String
) {
    PICTURE_HANJA(
        badge = "그림→한자",
        instruction = "그림이 나타내는 한자로 알맞은 것을 고르시오."
    ),
    MEANING_SOUND(
        badge = "훈음 고르기",
        instruction = "한자의 훈음으로 바른 것을 고르시오."
    ),
    FIND_HANJA(
        badge = "한자 찾기",
        instruction = "훈음에 맞는 한자를 고르시오."
    ),
    GENERAL_QUESTION(
        badge = "물음 답하기",
        instruction = "물음에 알맞은 답을 고르시오."
    ),
    VOCAB_READING(
        badge = "어휘 독음",
        instruction = "어휘의 독음이 바른 것을 고르시오."
    ),
    VOCAB_MEANING(
        badge = "어휘 뜻",
        instruction = "어휘의 뜻으로 알맞은 것을 고르시오."
    ),
    WORD_TO_HANJA(
        badge = "낱말→한자",
        instruction = "낱말을 한자로 바르게 쓴 것을 고르시오."
    ),
    SENTENCE_READING(
        badge = "밑줄 독음",
        instruction = "밑줄 친 어휘의 알맞은 독음을 고르시오."
    ),
    SENTENCE_TO_HANJA(
        badge = "밑줄→한자",
        instruction = "밑줄 친 부분을 한자로 바르게 쓴 것을 고르시오."
    ),
    FOUR_CHAR_IDIOM(
        badge = "사자성어",
        instruction = "다음 사자성어의 뜻으로 알맞은 것을 고르시오."
    ),
    ABBREVIATED_HANJA(
        badge = "약자(略字)",
        instruction = "다음 한자의 약자(줄임글자)로 바른 것을 고르시오."
    )
}

data class HanjaMockSectionPlan(
    val type: HanjaMockQuestionType,
    val count: Int
)

data class HanjaMockQuestion(
    val index: Int,
    val type: HanjaMockQuestionType,
    val customInstruction: String? = null,
    val promptMain: String,
    val promptSub: String? = null,
    val sentenceBefore: String? = null,
    val sentenceHighlight: String? = null,
    val sentenceAfter: String? = null,
    val choices: List<String>,
    val correctChoiceIndex: Int,
    val explanation: String,
    val isHanjaChoice: Boolean = false
) {
    val effectiveInstruction: String get() = customInstruction ?: type.instruction
    val hasSentence: Boolean get() = sentenceHighlight != null
}
