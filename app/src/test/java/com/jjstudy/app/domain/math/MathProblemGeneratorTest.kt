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
    fun `multiplication respects selected tables and sequential or reverse order`() {
        val seq = MathProblemGenerator.generate(
            MathTopic.MULTIPLICATION_TABLE,
            QuizSettings(
                totalQuestions = 10,
                selectedTables = setOf(3),
                multiplicationOrder = QuestionOrder.SEQUENTIAL
            )
        )
        assertEquals(10, seq.size)
        assertEquals(3, seq[0].operandA)
        assertEquals(1, seq[0].operandB)
        assertEquals(9, seq[8].operandB)
        assertEquals(1, seq[9].operandB)

        val rev = MathProblemGenerator.generate(
            MathTopic.MULTIPLICATION_TABLE,
            QuizSettings(
                totalQuestions = 10,
                selectedTables = setOf(5),
                multiplicationOrder = QuestionOrder.REVERSE
            )
        )
        assertEquals(5, rev[0].operandA)
        assertEquals(9, rev[0].operandB)
        assertEquals(1, rev[8].operandB)
        assertEquals(45, rev[0].answer)
    }
}
