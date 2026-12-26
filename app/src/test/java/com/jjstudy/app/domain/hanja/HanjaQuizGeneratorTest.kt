package com.jjstudy.app.domain.hanja

import com.jjstudy.app.domain.model.HanjaEntry
import com.jjstudy.app.domain.model.HanjaGrade
import com.jjstudy.app.domain.model.HanjaRangeMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class HanjaQuizGeneratorTest {

    private val samplePool = listOf(
        // 8급 한자들 (같은 부수/비슷한 획수 포함)
        HanjaEntry("木", "나무", "목", HanjaGrade.GRADE_8, "木", listOf(listOf(20 to 100, 230 to 100), listOf(128 to 20, 128 to 240))),
        HanjaEntry("本", "근본", "본", HanjaGrade.GRADE_8, "木", listOf(listOf(20 to 100, 230 to 100), listOf(128 to 20, 128 to 240), listOf(60 to 190, 190 to 190))),
        HanjaEntry("林", "수풀", "림", HanjaGrade.GRADE_8, "木", listOf(listOf(20 to 100, 110 to 100), listOf(140 to 100, 230 to 100))),
        HanjaEntry("森", "빽빽할", "삼", HanjaGrade.GRADE_8, "木", listOf(listOf(60 to 50, 190 to 50), listOf(20 to 170, 230 to 170))),
        HanjaEntry("日", "날", "일", HanjaGrade.GRADE_8, "日", listOf(listOf(50 to 50, 50 to 200))),
        HanjaEntry("月", "달", "월", HanjaGrade.GRADE_8, "月", listOf(listOf(50 to 50, 50 to 200))),
        // 상위 급수(5급) 한자 — 8급 출제 시 보기에 절대 섞이면 안 됨!
        HanjaEntry("村", "마을", "촌", HanjaGrade.GRADE_5, "木", listOf(listOf(20 to 100, 230 to 100)))
    )

    @Test
    fun `distractors come strictly from target grade and prioritize visually similar radical`() {
        val grade8Labels = samplePool.filter { it.grade == HanjaGrade.GRADE_8 }.map { it.meaningSound }.toSet()
        val questions = HanjaQuizGenerator.generate(
            allEntries = samplePool,
            grade = HanjaGrade.GRADE_8,
            rangeMode = HanjaRangeMode.CUMULATIVE,
            count = 10,
            random = Random(42)
        )
        assertEquals(10, questions.size)
        questions.forEach { q ->
            assertEquals(4, q.choices.size)
            assertEquals(4, q.choices.toSet().size)
            assertEquals(q.target.meaningSound, q.choices[q.correctChoiceIndex])
            // 상위 급수(5급 '마을 촌')가 8급 보기에 절대 섞이지 않음
            assertTrue(q.choices.all { it in grade8Labels })
        }

        // '나무 목'(木 부수) 문제는 같은 木 부수인 本/林/森의 뜻음이 3개 오답 보기로 우선 선택됨
        val woodQuestion = questions.first { it.target.character == "木" }
        assertEquals(setOf("나무 목", "근본 본", "수풀 림", "빽빽할 삼"), woodQuestion.choices.toSet())
    }

    @Test
    fun `cumulative vs new_only filters grades properly`() {
        val grade8 = HanjaQuizGenerator.entriesFor(samplePool, HanjaGrade.GRADE_8, HanjaRangeMode.CUMULATIVE)
        assertEquals(6, grade8.size)

        val grade5New = HanjaQuizGenerator.entriesFor(samplePool, HanjaGrade.GRADE_5, HanjaRangeMode.NEW_ONLY)
        assertEquals(1, grade5New.size)
    }
}
