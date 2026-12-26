package com.jjstudy.app.domain.model

enum class HanjaGrade(
    val code: String,
    val label: String,
    val cumulativeCount: Int,
    val coinMultiplier: Double
) {
    GRADE_8("8", "8급", 30, 1.0),
    GRADE_7("7", "7급", 50, 1.05),
    GRADE_6("6", "6급", 70, 1.1),
    GRADE_5B("5B", "준5급", 100, 1.15),
    GRADE_5("5", "5급", 250, 1.25),
    GRADE_4B("4B", "준4급", 400, 1.35),
    GRADE_4("4", "4급", 600, 1.45),
    GRADE_3B("3B", "준3급", 800, 1.55),
    GRADE_3("3", "3급", 1000, 1.7);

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
