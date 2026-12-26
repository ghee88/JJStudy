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
 * 대한검정회 한자급수자격검정시험 공식 출제 유형 (8급~3급, 객관식 4지선다).
 */
enum class HanjaMockQuestionType(
    val badge: String,
    val instruction: String
) {
    MEANING_SOUND(
        badge = "훈음 알기",
        instruction = "다음 한자의 뜻과 음으로 알맞은 것은?"
    ),
    FIND_HANJA(
        badge = "한자 찾기",
        instruction = "다음 뜻과 음에 알맞은 한자는?"
    ),
    COMPOUND_READING(
        badge = "한자어 독음",
        instruction = "다음 한자어의 독음(읽기)으로 알맞은 것은?"
    ),
    STROKE_COUNT(
        badge = "총 획수",
        instruction = "다음 한자의 총 획수로 알맞은 것은?"
    ),
    SAME_RADICAL(
        badge = "같은 부수",
        instruction = "다음 한자와 부수가 같은 한자는?"
    ),
    SAME_SOUND(
        badge = "같은 음",
        instruction = "다음 한자와 음(소리)이 같은 한자는?"
    ),
    ANTONYM(
        badge = "반의자",
        instruction = "다음 한자와 뜻이 반대(반의자)인 한자는?"
    ),
    SYNONYM(
        badge = "유의자",
        instruction = "다음 한자와 뜻이 비슷한(유의자) 한자는?"
    )
}

data class HanjaMockSectionPlan(
    val type: HanjaMockQuestionType,
    val count: Int
)

data class HanjaMockQuestion(
    val index: Int,
    val type: HanjaMockQuestionType,
    /** 문제 카드 중앙에 크게 표시되는 제시어 (한자 1자 / 뜻·음 / 2자 한자어 등) */
    val promptMain: String,
    /** 제시어 하단 보조 설명 (예: 부수 힌트 등, 없으면 null) */
    val promptSub: String? = null,
    /** 객관식 4지선다 보기 */
    val choices: List<String>,
    val correctChoiceIndex: Int,
    /** 정답 해설 (채점 직후 표시) */
    val explanation: String,
    /** 한자 1자가 보기인 유형이면 큰 글씨(한자 전용)로 렌더링 */
    val isHanjaChoice: Boolean = false
)
