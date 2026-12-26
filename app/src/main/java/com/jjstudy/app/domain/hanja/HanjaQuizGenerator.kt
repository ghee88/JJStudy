package com.jjstudy.app.domain.hanja

import com.jjstudy.app.domain.model.HanjaEntry
import com.jjstudy.app.domain.model.HanjaGrade
import com.jjstudy.app.domain.model.HanjaQuestion
import com.jjstudy.app.domain.model.HanjaRangeMode
import kotlin.math.abs
import kotlin.random.Random

object HanjaQuizGenerator {

    /**
     * 선택된 급수와 범위(누적 전체 / 신출만)에서 중복 없이 문제를 출제하고,
     * 반드시 해당 급수 범위 내의 한자들 중에서 모양이 비슷하게 생긴 한자
     * (1순위: 같은 부수 > 2순위: 획수·시각적 형태 유사 > 3순위: 같은 급수 내 유사 한자)의
     * 실제 뜻·음으로 4지선다 보기를 생성합니다.
     */
    fun generate(
        allEntries: List<HanjaEntry>,
        grade: HanjaGrade,
        rangeMode: HanjaRangeMode,
        count: Int,
        random: Random = Random.Default
    ): List<HanjaQuestion> {
        val targetPool = entriesFor(allEntries, grade, rangeMode)
        if (targetPool.isEmpty()) return emptyList()

        // 오답 보기 풀은 반드시 현재 선택한 급수(누적 포함) 범위로 제한
        val gradeCumulativePool = entriesFor(allEntries, grade, HanjaRangeMode.CUMULATIVE)
        val distractorPool = if (targetPool.size >= 4) targetPool else gradeCumulativePool

        val actualCount = count.coerceAtLeast(10)
        val chosenTargets = ArrayList<HanjaEntry>(actualCount)
        while (chosenTargets.size < actualCount) {
            val bag = targetPool.shuffled(random).toMutableList()
            if (chosenTargets.isNotEmpty() && bag.size > 1 && bag.first().character == chosenTargets.last().character) {
                val tmp = bag[0]
                bag[0] = bag[1]
                bag[1] = tmp
            }
            for (entry in bag) {
                if (chosenTargets.size >= actualCount) break
                chosenTargets.add(entry)
            }
        }

        return chosenTargets.mapIndexed { idx, target ->
            val distractors = pickVisuallySimilarDistractors(target, distractorPool, gradeCumulativePool, random)
            val allChoices = (distractors + target.meaningSound).shuffled(random)
            val correctIdx = allChoices.indexOf(target.meaningSound)
            HanjaQuestion(
                index = idx,
                target = target,
                choices = allChoices,
                correctChoiceIndex = correctIdx
            )
        }
    }

    fun entriesFor(
        allEntries: List<HanjaEntry>,
        grade: HanjaGrade,
        rangeMode: HanjaRangeMode
    ): List<HanjaEntry> = when (rangeMode) {
        HanjaRangeMode.CUMULATIVE -> allEntries.filter { it.grade.ordinal <= grade.ordinal }
        HanjaRangeMode.NEW_ONLY -> allEntries.filter { it.grade == grade }
    }

    private fun pickVisuallySimilarDistractors(
        target: HanjaEntry,
        primaryPool: List<HanjaEntry>,
        gradeFallbackPool: List<HanjaEntry>,
        random: Random
    ): List<String> {
        val picked = LinkedHashSet<String>()
        val targetLabel = target.meaningSound

        fun addRanked(pool: List<HanjaEntry>) {
            val candidates = pool
                .filter { it.character != target.character && it.meaningSound != targetLabel }
                .shuffled(random)
                .sortedByDescending { visualSimilarityScore(target, it) }

            for (c in candidates) {
                if (picked.size >= 3) break
                picked.add(c.meaningSound)
            }
        }

        // 1) 현재 출제 범위 내에서 시각적으로 가장 비슷한 한자 우선 선택
        addRanked(primaryPool)
        // 2) 신출만 선택 시 4개 미만인 극소 예외에만 같은 급수 누적으로 보충
        if (picked.size < 3) {
            addRanked(gradeFallbackPool)
        }

        return picked.take(3)
    }

    /**
     * 한자의 시각적 유사도 점수 계산:
     * - 같은 부수(radical): +100점 (모양이 가장 비슷함)
     * - 획수 차이 0~1획: +40점, 2획: +20점
     * - 획의 공간 분포(무게중심/퍼짐 정도)가 비슷할수록 최대 +30점
     * - 같은 음(sound): +10점 (보조 가산)
     */
    internal fun visualSimilarityScore(a: HanjaEntry, b: HanjaEntry): Int {
        var score = 0
        if (a.radical.isNotBlank() && a.radical == b.radical) {
            score += 100
        }
        val strokeDiff = abs(a.strokeCount - b.strokeCount)
        score += when {
            strokeDiff == 0 -> 45
            strokeDiff == 1 -> 35
            strokeDiff == 2 -> 20
            strokeDiff <= 4 -> 8
            else -> 0
        }
        // Stroke spatial bounding-box similarity (aspect ratio & center)
        val boxA = strokeBounds(a)
        val boxB = strokeBounds(b)
        val aspectDiff = abs(boxA.aspect - boxB.aspect)
        val centerDiff = abs(boxA.centerX - boxB.centerX) + abs(boxA.centerY - boxB.centerY)
        score += (30 - (aspectDiff * 18 + centerDiff * 0.12)).toInt().coerceIn(0, 30)

        if (a.sound == b.sound) {
            score += 10
        }
        return score
    }

    private data class StrokeBox(val centerX: Double, val centerY: Double, val aspect: Double)

    private fun strokeBounds(entry: HanjaEntry): StrokeBox {
        var minX = 255
        var maxX = 0
        var minY = 255
        var maxY = 0
        var count = 0
        entry.strokes.forEach { stroke ->
            stroke.forEach { (x, y) ->
                if (x < minX) minX = x
                if (x > maxX) maxX = x
                if (y < minY) minY = y
                if (y > maxY) maxY = y
                count++
            }
        }
        if (count == 0) return StrokeBox(128.0, 128.0, 1.0)
        val w = (maxX - minX).coerceAtLeast(1).toDouble()
        val h = (maxY - minY).coerceAtLeast(1).toDouble()
        return StrokeBox(
            centerX = (minX + maxX) / 2.0,
            centerY = (minY + maxY) / 2.0,
            aspect = w / h
        )
    }
}
