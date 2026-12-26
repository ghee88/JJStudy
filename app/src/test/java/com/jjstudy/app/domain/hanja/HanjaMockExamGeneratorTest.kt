package com.jjstudy.app.domain.hanja

import com.jjstudy.app.domain.model.HanjaEntry
import com.jjstudy.app.domain.model.HanjaGrade
import com.jjstudy.app.domain.model.HanjaMockQuestionType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class HanjaMockExamGeneratorTest {

    private fun dummyStrokes(n: Int): List<List<Pair<Int, Int>>> =
        List(n) { listOf(20 to 20, 200 to 200) }

    private val sampleEntries = listOf(
        HanjaEntry("大", "큰", "대", HanjaGrade.GRADE_8, "大", dummyStrokes(3)),
        HanjaEntry("小", "작을", "소", HanjaGrade.GRADE_8, "小", dummyStrokes(3)),
        HanjaEntry("上", "위", "상", HanjaGrade.GRADE_8, "一", dummyStrokes(3)),
        HanjaEntry("下", "아래", "하", HanjaGrade.GRADE_8, "一", dummyStrokes(3)),
        HanjaEntry("日", "날", "일", HanjaGrade.GRADE_8, "日", dummyStrokes(4)),
        HanjaEntry("月", "달", "월", HanjaGrade.GRADE_8, "月", dummyStrokes(4)),
        HanjaEntry("木", "나무", "목", HanjaGrade.GRADE_8, "木", dummyStrokes(4)),
        HanjaEntry("本", "근본", "본", HanjaGrade.GRADE_8, "木", dummyStrokes(5)),
        HanjaEntry("林", "수풀", "림", HanjaGrade.GRADE_8, "木", dummyStrokes(8)),
        HanjaEntry("山", "뫼", "산", HanjaGrade.GRADE_8, "山", dummyStrokes(3)),
        HanjaEntry("水", "물", "수", HanjaGrade.GRADE_8, "水", dummyStrokes(4)),
        HanjaEntry("火", "불", "화", HanjaGrade.GRADE_8, "火", dummyStrokes(4)),
        HanjaEntry("韓", "나라", "한", HanjaGrade.GRADE_8, "韋", dummyStrokes(17)),
        HanjaEntry("國", "나라", "국", HanjaGrade.GRADE_8, "囗", dummyStrokes(11)),
        HanjaEntry("民", "백성", "민", HanjaGrade.GRADE_8, "氏", dummyStrokes(5)),
        HanjaEntry("學", "배울", "학", HanjaGrade.GRADE_7, "子", dummyStrokes(16)),
        HanjaEntry("校", "학교", "교", HanjaGrade.GRADE_7, "木", dummyStrokes(10)),
        HanjaEntry("生", "날", "생", HanjaGrade.GRADE_7, "生", dummyStrokes(5)),
        HanjaEntry("先", "먼저", "선", HanjaGrade.GRADE_7, "儿", dummyStrokes(6)),
        HanjaEntry("始", "비로소", "시", HanjaGrade.GRADE_5, "女", dummyStrokes(8)),
        HanjaEntry("終", "마칠", "종", HanjaGrade.GRADE_5, "糸", dummyStrokes(11)),
        HanjaEntry("初", "처음", "초", HanjaGrade.GRADE_5, "刀", dummyStrokes(7)),
        HanjaEntry("見", "볼", "견", HanjaGrade.GRADE_5, "見", dummyStrokes(7)),
        HanjaEntry("視", "볼", "시", HanjaGrade.GRADE_4, "見", dummyStrokes(11))
    )

    @Test
    fun `every grade generates exact official question count with 4 unique choices`() {
        HanjaGrade.entries.forEach { grade ->
            val questions = HanjaMockExamGenerator.generate(sampleEntries, grade, Random(42))
            assertEquals("Grade ${grade.label} count mismatch", grade.mockQuestionCount, questions.size)

            questions.forEach { q ->
                assertEquals("Question ${q.index} must have 4 choices", 4, q.choices.size)
                assertEquals("Question ${q.index} choices must be unique", 4, q.choices.toSet().size)
                assertTrue("Valid answer index", q.correctChoiceIndex in 0..3)
                assertTrue("Prompt not blank", q.promptMain.isNotBlank())
                assertTrue("Explanation not blank", q.explanation.isNotBlank())
            }
        }
    }

    @Test
    fun `section plan totals match official mock question counts`() {
        HanjaGrade.entries.forEach { grade ->
            val total = HanjaMockExamGenerator.sectionPlanFor(grade).sumOf { it.count }
            assertEquals("Section plan total mismatch for ${grade.label}", grade.mockQuestionCount, total)
        }
    }

    @Test
    fun `grade 5B matches official Daehan Geomjeonghoe 1-50 structure`() {
        val questions = HanjaMockExamGenerator.generate(sampleEntries, HanjaGrade.GRADE_5B, Random(42))
        assertEquals(50, questions.size)
        assertEquals(HanjaMockQuestionType.MEANING_SOUND, questions[0].type)
        assertEquals(HanjaMockQuestionType.FIND_HANJA, questions[10].type)
        assertEquals(HanjaMockQuestionType.GENERAL_QUESTION, questions[20].type)
        assertEquals(HanjaMockQuestionType.VOCAB_READING, questions[26].type)
        assertEquals(HanjaMockQuestionType.VOCAB_MEANING, questions[31].type)
        assertEquals(HanjaMockQuestionType.WORD_TO_HANJA, questions[34].type)
        assertEquals(HanjaMockQuestionType.SENTENCE_READING, questions[38].type)
        assertEquals(HanjaMockQuestionType.SENTENCE_TO_HANJA, questions[44].type)
        assertTrue(questions[38].hasSentence)
        assertTrue(questions[44].hasSentence)
    }

    @Test
    fun `all 9 grades match verified Daehan Geomjeonghoe question counts and specialized types`() {
        assertEquals(25, HanjaGrade.GRADE_8.mockQuestionCount)
        assertEquals(25, HanjaGrade.GRADE_7.mockQuestionCount)
        assertEquals(50, HanjaGrade.GRADE_6.mockQuestionCount)
        assertEquals(50, HanjaGrade.GRADE_5B.mockQuestionCount)
        assertEquals(100, HanjaGrade.GRADE_5.mockQuestionCount)
        assertEquals(100, HanjaGrade.GRADE_4B.mockQuestionCount)
        assertEquals(100, HanjaGrade.GRADE_4.mockQuestionCount)
        assertEquals(100, HanjaGrade.GRADE_3B.mockQuestionCount)
        assertEquals(100, HanjaGrade.GRADE_3.mockQuestionCount)

        val q8 = HanjaMockExamGenerator.generate(sampleEntries, HanjaGrade.GRADE_8, Random(42))
        assertEquals(HanjaMockQuestionType.PICTURE_HANJA, q8[0].type)

        val q4b = HanjaMockExamGenerator.generate(sampleEntries, HanjaGrade.GRADE_4B, Random(42))
        assertTrue(q4b.any { it.type == HanjaMockQuestionType.FOUR_CHAR_IDIOM })

        val q3 = HanjaMockExamGenerator.generate(sampleEntries, HanjaGrade.GRADE_3, Random(42))
        assertTrue(q3.any { it.type == HanjaMockQuestionType.FOUR_CHAR_IDIOM })
        assertTrue(q3.any { it.type == HanjaMockQuestionType.ABBREVIATED_HANJA })
    }
}
