package com.jjstudy.app.domain.math

import com.jjstudy.app.domain.model.AddSubOperation
import com.jjstudy.app.domain.model.CarryOption
import com.jjstudy.app.domain.model.MathProblem
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuestionOrder
import com.jjstudy.app.domain.model.QuizSettings
import kotlin.math.pow
import kotlin.random.Random

object MathProblemGenerator {

    fun generate(
        topic: MathTopic,
        settings: QuizSettings,
        random: Random = Random.Default
    ): List<MathProblem> {
        val norm = settings.normalized()
        return when (topic) {
            MathTopic.ADDITION_2_PLUS_1 -> generateAddSub(
                count = norm.totalQuestions,
                operation = norm.addSubOperation,
                leftDigits = norm.additionLeftDigits,
                rightDigits = norm.additionRightDigits,
                carryOption = norm.additionCarryOption,
                random = random
            )

            MathTopic.MULTIPLICATION_TABLE -> generateMultiplication(
                count = norm.effectiveQuestionCount(MathTopic.MULTIPLICATION_TABLE),
                tables = norm.selectedTables,
                order = norm.multiplicationOrder,
                random = random
            )

            MathTopic.HANJA_QUIZ, MathTopic.HANJA_MOCK_EXAM -> emptyList()
        }
    }

    private fun digitRange(digits: Int): IntRange {
        val d = digits.coerceIn(1, 4)
        val min = if (d == 1) 1 else 10.0.pow(d - 1).toInt()
        val max = 10.0.pow(d).toInt() - 1
        return min..max
    }

    fun hasAnyCarry(a: Int, b: Int): Boolean {
        var x = a
        var y = b
        var carry = 0
        while (x > 0 || y > 0) {
            val sum = (x % 10) + (y % 10) + carry
            if (sum >= 10) return true
            carry = 0
            x /= 10
            y /= 10
        }
        return false
    }

    fun hasAnyBorrow(a: Int, b: Int): Boolean {
        var x = a
        var y = b
        while (x > 0 || y > 0) {
            if ((x % 10) < (y % 10)) return true
            x /= 10
            y /= 10
        }
        return false
    }

    private fun matchesAddCarry(a: Int, b: Int, option: CarryOption): Boolean = when (option) {
        CarryOption.ALL -> true
        CarryOption.NO_CARRY -> !hasAnyCarry(a, b)
        CarryOption.CARRY_ONLY -> hasAnyCarry(a, b)
    }

    private fun matchesSubBorrow(a: Int, b: Int, option: CarryOption): Boolean = when (option) {
        CarryOption.ALL -> true
        CarryOption.NO_CARRY -> !hasAnyBorrow(a, b)
        CarryOption.CARRY_ONLY -> hasAnyBorrow(a, b)
    }

    private fun generateAddSub(
        count: Int,
        operation: AddSubOperation,
        leftDigits: Int,
        rightDigits: Int,
        carryOption: CarryOption,
        random: Random
    ): List<MathProblem> {
        val rangeA = digitRange(leftDigits)
        val rangeB = digitRange(rightDigits)
        val result = ArrayList<MathProblem>(count)

        var lastKey: String? = null
        for (idx in 0 until count) {
            val isSub = when (operation) {
                AddSubOperation.ADD_ONLY -> false
                AddSubOperation.SUB_ONLY -> true
                AddSubOperation.MIXED -> random.nextBoolean()
            }

            var chosenA = rangeA.first
            var chosenB = rangeB.first
            var found = false

            repeat(80) {
                if (found) return@repeat
                var a = random.nextInt(rangeA.first, rangeA.last + 1)
                var b = random.nextInt(rangeB.first, rangeB.last + 1)
                if (isSub && a < b) {
                    val tmp = a
                    a = b
                    b = tmp
                }
                val validCarry = if (isSub) matchesSubBorrow(a, b, carryOption) else matchesAddCarry(a, b, carryOption)
                val key = "$a${if (isSub) "-" else "+"}$b"
                if (validCarry && key != lastKey) {
                    chosenA = a
                    chosenB = b
                    found = true
                }
            }

            if (!found) {
                var a = random.nextInt(rangeA.first, rangeA.last + 1)
                var b = random.nextInt(rangeB.first, rangeB.last + 1)
                if (isSub && a < b) {
                    val tmp = a
                    a = b
                    b = tmp
                }
                chosenA = a
                chosenB = b
            }

            val symbol = if (isSub) "-" else "+"
            val answer = if (isSub) chosenA - chosenB else chosenA + chosenB
            lastKey = "$chosenA$symbol$chosenB"
            result.add(
                MathProblem(
                    index = idx,
                    operandA = chosenA,
                    operandB = chosenB,
                    operatorSymbol = symbol,
                    answer = answer
                )
            )
        }
        return result
    }

    private fun generateMultiplication(
        count: Int,
        tables: Set<Int>,
        order: QuestionOrder,
        random: Random
    ): List<MathProblem> {
        val sortedTables = tables.filter { it in 2..9 }.sorted().ifEmpty { listOf(2) }
        val pool = buildList {
            for (dan in sortedTables) {
                for (n in 1..9) {
                    add(dan to n)
                }
            }
        }

        val orderedPairs = selectPairs(pool, count, order, random)
        return orderedPairs.mapIndexed { idx, (a, b) ->
            MathProblem(
                index = idx,
                operandA = a,
                operandB = b,
                operatorSymbol = "×",
                answer = a * b
            )
        }
    }

    private fun selectPairs(
        pool: List<Pair<Int, Int>>,
        count: Int,
        order: QuestionOrder,
        random: Random
    ): List<Pair<Int, Int>> {
        if (pool.isEmpty()) return emptyList()

        return when (order) {
            QuestionOrder.SEQUENTIAL -> {
                List(count) { i -> pool[i % pool.size] }
            }

            QuestionOrder.REVERSE -> {
                val reversed = pool.asReversed()
                List(count) { i -> reversed[i % reversed.size] }
            }

            QuestionOrder.RANDOM -> {
                val result = ArrayList<Pair<Int, Int>>(count)
                while (result.size < count) {
                    val bag = pool.shuffled(random).toMutableList()
                    // 한 사이클 내 중복 0건 + 사이클 경계에서 직전 문제(가능하면 최근 2문제) 연속 출제 방지
                    if (result.isNotEmpty() && bag.size > 1) {
                        val forbidden = if (bag.size >= 3 && result.size >= 2) {
                            setOf(result.last(), result[result.size - 2])
                        } else {
                            setOf(result.last())
                        }
                        if (bag.first() in forbidden) {
                            val swapIdx = bag.indexOfFirst { it !in forbidden }
                            if (swapIdx > 0) {
                                val tmp = bag[0]
                                bag[0] = bag[swapIdx]
                                bag[swapIdx] = tmp
                            }
                        }
                    }
                    for (pair in bag) {
                        if (result.size >= count) break
                        result.add(pair)
                    }
                }
                result
            }
        }
    }
}
