package com.jjstudy.app.domain.model

enum class HanjaGrade(
    val code: String,
    val label: String,
    val cumulativeCount: Int,
    val coinMultiplier: Double,
    /** 대한검정회 공식 필기시험 문항 수 (8·7급: 25문항 / 6급~3급: 50문항) */
    val mockQuestionCount: Int,
    /** 대한검정회 공식 필기시험 시간 (분) */
    val mockTimeLimitMinutes: Int = 40,
    /** 70점 이상 합격 기준 최소 정답 문항 수 */
    val mockPassCount: Int = if (mockQuestionCount == 25) 18 else 35
) {
    GRADE_8("8", "8급", 30, 1.0, mockQuestionCount = 25, mockPassCount = 18),
    GRADE_7("7", "7급", 50, 1.05, mockQuestionCount = 25, mockPassCount = 18),
    GRADE_6("6", "6급", 70, 1.1, mockQuestionCount = 50, mockPassCount = 35),
    GRADE_5B("5B", "준5급", 100, 1.15, mockQuestionCount = 50, mockPassCount = 35),
    GRADE_5("5", "5급", 250, 1.25, mockQuestionCount = 50, mockPassCount = 35),
    GRADE_4B("4B", "준4급", 400, 1.35, mockQuestionCount = 50, mockPassCount = 35),
    GRADE_4("4", "4급", 600, 1.45, mockQuestionCount = 50, mockPassCount = 35),
    GRADE_3B("3B", "준3급", 800, 1.55, mockQuestionCount = 50, mockPassCount = 35),
    GRADE_3("3", "3급", 1000, 1.7, mockQuestionCount = 50, mockPassCount = 35);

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
 * 대한검정회 한자급수자격검정시험 공식 8대 출제 섹션 (8급~3급, 객관식 4지선다).
 * 예) 준5급 공식 구성 (총 50문항):
 *  1~10번: 한자의 훈음으로 바른 것을 고르시오
 * 11~20번: 훈음에 맞는 한자를 고르시오
 * 21~26번: 물음에 알맞은 답을 고르시오 (획수/부수/반의자/유의자/같은음)
 * 27~31번: 어휘의 독음이 바른 것을 고르시오
 * 32~34번: 어휘의 뜻으로 알맞은 것을 고르시오
 * 35~38번: 낱말을 한자로 바르게 쓴 것을 고르시오
 * 39~44번: 밑줄 친 어휘의 알맞은 독음을 고르시오
 * 45~50번: 밑줄 친 부분을 한자로 바르게 쓴 것을 고르시오
 */
enum class HanjaMockQuestionType(
    val badge: String,
    val instruction: String
) {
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
    )
}

data class HanjaMockSectionPlan(
    val type: HanjaMockQuestionType,
    val count: Int
)

data class HanjaMockQuestion(
    val index: Int,
    val type: HanjaMockQuestionType,
    /** 문제 지시문 (null이면 type.instruction 사용) */
    val customInstruction: String? = null,
    /** 문제 카드 중앙 제시어 (단독 한자 / 훈음 / 한자어 / 한글 낱말) */
    val promptMain: String,
    /** 제시어 하단 보조 설명 (없으면 null) */
    val promptSub: String? = null,
    /** 문장형 밑줄 문제일 때: [sentenceBefore] + <u>[sentenceHighlight]</u> + [sentenceAfter] */
    val sentenceBefore: String? = null,
    val sentenceHighlight: String? = null,
    val sentenceAfter: String? = null,
    /** 객관식 4지선다 보기 */
    val choices: List<String>,
    val correctChoiceIndex: Int,
    /** 정답 해설 */
    val explanation: String,
    /** 한자(1~2자)가 보기인 유형이면 크고 선명한 폰트로 표시 */
    val isHanjaChoice: Boolean = false
) {
    val effectiveInstruction: String get() = customInstruction ?: type.instruction
    val hasSentence: Boolean get() = sentenceHighlight != null
}
