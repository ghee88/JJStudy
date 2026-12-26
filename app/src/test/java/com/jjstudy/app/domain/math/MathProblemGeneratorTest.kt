package com.jjstudy.app.domain.math

import com.jjstudy.app.domain.model.AddSubOperation
import com.jjstudy.app.domain.model.CarryOption
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuestionOrder
import com.jjstudy.app.domain.model.QuizSettings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class MathProblemGeneratorTest {

    @Test
    fun `enforces minimum 10 questions`() {
        val settings = QuizSettings(totalQuestions = 3)
        val problems = MathProblemGenerator.generate(MathTopic.ADDITION_2_PLUS_1, settings, Random(42))
        assertEquals(10, problems.size)
    }

    @Test
    fun `addition generates two-digit plus one-digit with correct answers`() {
        val settings = QuizSettings(
            totalQuestions = 25,
            addSubOperation = AddSubOperation.ADD_ONLY,
            additionLeftDigits = 2,
            additionRightDigits = 1,
            additionCarryOption = CarryOption.ALL
        )
        val problems = MathProblemGenerator.generate(MathTopic.ADDITION_2_PLUS_1, settings, Random(1))
        assertEquals(25, problems.size)
        problems.forEach { p ->
            assertTrue(p.operandA in 10..99)
            assertTrue(p.operandB in 1..9)
            assertEquals("+", p.operatorSymbol)
            assertEquals(p.operandA + p.operandB, p.answer)
        }
    }

    @Test
    fun `subtraction generates non-negative answers and respects borrow filter`() {
        val noBorrow = MathProblemGenerator.generate(
            MathTopic.ADDITION_2_PLUS_1,
            QuizSettings(
                totalQuestions = 20,
                addSubOperation = AddSubOperation.SUB_ONLY,
                additionLeftDigits = 2,
                additionRightDigits = 2,
                additionCarryOption = CarryOption.NO_CARRY
            ),
            Random(13)
        )
        assertEquals(20, noBorrow.size)
        noBorrow.forEach { p ->
            assertEquals("-", p.operatorSymbol)
            assertTrue(p.operandA >= p.operandB)
            assertEquals(p.operandA - p.operandB, p.answer)
            assertTrue(p.answer >= 0)
            assertTrue(!MathProblemGenerator.hasAnyBorrow(p.operandA, p.operandB))
        }
    }

    @Test
    fun `mixed add and sub contains both operators`() {
        val mixed = MathProblemGenerator.generate(
            MathTopic.ADDITION_2_PLUS_1,
            QuizSettings(
                totalQuestions = 30,
                addSubOperation = AddSubOperation.MIXED,
                additionLeftDigits = 3,
                additionRightDigits = 2
            ),
            Random(77)
        )
        assertEquals(30, mixed.size)
        assertTrue(mixed.any { it.operatorSymbol == "+" })
        assertTrue(mixed.any { it.operatorSymbol == "-" })
        mixed.forEach { p ->
            if (p.operatorSymbol == "+") {
                assertEquals(p.operandA + p.operandB, p.answer)
            } else {
                assertTrue(p.operandA >= p.operandB)
                assertEquals(p.operandA - p.operandB, p.answer)
            }
        }
    }

    @Test
    fun `multiplication sequential and reverse use repeat count instead of totalQuestions`() {
        val seq1 = MathProblemGenerator.generate(
            MathTopic.MULTIPLICATION_TABLE,
            QuizSettings(
                totalQuestions = 10,
                selectedTables = setOf(2),
                multiplicationOrder = QuestionOrder.SEQUENTIAL,
                multiplicationRepeatCount = 1
            )
        )
        assertEquals(9, seq1.size)
        assertEquals(2, seq1.first().operandA)
        assertEquals(1, seq1.first().operandB)
        assertEquals(9, seq1.last().operandB)

        val seq2 = MathProblemGenerator.generate(
            MathTopic.MULTIPLICATION_TABLE,
            QuizSettings(
                totalQuestions = 10,
                selectedTables = setOf(3),
                multiplicationOrder = QuestionOrder.SEQUENTIAL,
                multiplicationRepeatCount = 2
            )
        )
        assertEquals(18, seq2.size)
        assertEquals(1, seq2[0].operandB)
        assertEquals(9, seq2[8].operandB)
        assertEquals(1, seq2[9].operandB)
        assertEquals(9, seq2[17].operandB)

        val rev1 = MathProblemGenerator.generate(
            MathTopic.MULTIPLICATION_TABLE,
            QuizSettings(
                totalQuestions = 10,
                selectedTables = setOf(5),
                multiplicationOrder = QuestionOrder.REVERSE,
                multiplicationRepeatCount = 1
            )
        )
        assertEquals(9, rev1.size)
        assertEquals(5, rev1[0].operandA)
        assertEquals(9, rev1[0].operandB)
        assertEquals(1, rev1[8].operandB)
        assertEquals(45, rev1[0].answer)
    }

    @Test
    fun `multiplication random has zero duplicates per cycle and never repeats consecutively`() {
        for (seed in 1..25) {
            val problems = MathProblemGenerator.generate(
                MathTopic.MULTIPLICATION_TABLE,
                QuizSettings(
                    totalQuestions = 27,
                    selectedTables = setOf(4),
                    multiplicationOrder = QuestionOrder.RANDOM
                ),
                Random(seed)
            )
            assertEquals(27, problems.size)
            for (cycle in 0 until 3) {
                val slice = problems.subList(cycle * 9, (cycle + 1) * 9)
                assertEquals(9, slice.map { it.operandA to it.operandB }.toSet().size)
            }
            for (i in 1 until problems.size) {
                val prev = problems[i - 1].operandA to problems[i - 1].operandB
                val curr = problems[i].operandA to problems[i].operandB
                assertTrue("Duplicate consecutive problem $curr at index $i (seed $seed)", prev != curr)
            }
        }
    }
}
