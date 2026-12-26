package com.jjstudy.app.domain.hanja

import com.jjstudy.app.domain.model.HanjaEntry
import com.jjstudy.app.domain.model.HanjaGrade
import com.jjstudy.app.domain.model.HanjaMockQuestion
import com.jjstudy.app.domain.model.HanjaMockQuestionType
import com.jjstudy.app.domain.model.HanjaMockSectionPlan
import com.jjstudy.app.domain.model.HanjaRangeMode
import kotlin.random.Random

/**
 * 대한검정회 한자급수자격검정시험(8급~3급) 공식 출제 패턴 기반 모의고사 생성기.
 * - 8·7급: 25문항 (객관식 4지선다 · 40분 · 합격 18문항/70점)
 * - 6급~3급: 50문항 (객관식 4지선다 · 40분 · 합격 35문항/70점)
 * - 모든 오답 보기는 선택된 급수의 누적 배정한자 범위 내에서 구성합니다.
 */
object HanjaMockExamGenerator {

    /**
     * 급수별 공식 모의고사 섹션 배분표 (실제 시험지 순서대로 출제).
     */
    fun sectionPlanFor(grade: HanjaGrade): List<HanjaMockSectionPlan> = when (grade) {
        HanjaGrade.GRADE_8, HanjaGrade.GRADE_7 -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 8),
            HanjaMockSectionPlan(HanjaMockQuestionType.COMPOUND_READING, 4),
            HanjaMockSectionPlan(HanjaMockQuestionType.STROKE_COUNT, 3)
        )

        HanjaGrade.GRADE_6, HanjaGrade.GRADE_5B -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 16),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 12),
            HanjaMockSectionPlan(HanjaMockQuestionType.COMPOUND_READING, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.STROKE_COUNT, 4),
            HanjaMockSectionPlan(HanjaMockQuestionType.SAME_RADICAL, 4),
            HanjaMockSectionPlan(HanjaMockQuestionType.ANTONYM, 4)
        )

        else -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 14),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.COMPOUND_READING, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.SAME_RADICAL, 4),
            HanjaMockSectionPlan(HanjaMockQuestionType.STROKE_COUNT, 2),
            HanjaMockSectionPlan(HanjaMockQuestionType.ANTONYM, 6),
            HanjaMockSectionPlan(HanjaMockQuestionType.SYNONYM, 4)
        )
    }

    /**
     * 대한검정회 빈출 2글자 한자어 풀 (실제 배정한자 조합만 자동 필터링되어 출제됨).
     */
    private val compoundWords: List<Pair<String, String>> = listOf(
        // 8급~7급 기초 한자어
        "大韓" to "대한", "民國" to "민국", "韓國" to "한국", "學校" to "학교", "學生" to "학생",
        "先生" to "선생", "父母" to "부모", "兄弟" to "형제", "日月" to "일월", "山水" to "산수",
        "木石" to "목석", "火水" to "화수", "金銀" to "금은", "土日" to "토일", "大小" to "대소",
        "上下" to "상하", "左右" to "좌우", "前後" to "전후", "內外" to "내외", "男女" to "남녀",
        "長短" to "장단", "白雪" to "백설", "靑山" to "청산", "江山" to "강산", "天地" to "천지",
        "春夏" to "춘하", "秋冬" to "추동", "東西" to "동서", "南北" to "남북", "四季" to "사계",
        "年歲" to "연세", "今日" to "금일", "明日" to "명일", "昨日" to "작일", "時間" to "시간",
        "自然" to "자연", "人間" to "인간", "世界" to "세계", "平和" to "평화", "幸福" to "행복",
        "家族" to "가족", "朋友" to "붕우", "敎室" to "교실", "讀書" to "독서", "運動" to "운동",
        "音樂" to "음악", "美術" to "미술", "科學" to "과학", "數學" to "수학", "國語" to "국어",
        // 6급~5급 빈출 한자어
        "社會" to "사회", "文化" to "문화", "歷史" to "역사", "地理" to "지리", "經濟" to "경제",
        "政治" to "정치", "法律" to "법률", "交通" to "교통", "通信" to "통신", "産業" to "산업",
        "農業" to "농업", "工業" to "공업", "商業" to "상업", "都市" to "도시", "農村" to "농촌",
        "公園" to "공원", "病院" to "병원", "銀行" to "은행", "市場" to "시장", "會社" to "회사",
        "工場" to "공장", "空港" to "공항", "鐵道" to "철도", "道路" to "도로", "建築" to "건축",
        "環境" to "환경", "保護" to "보호", "安全" to "안전", "健康" to "건강", "生活" to "생활",
        "努力" to "노력", "成功" to "성공", "失敗" to "실패", "希望" to "희망", "勇氣" to "용기",
        "誠實" to "성실", "正直" to "정직", "禮節" to "예절", "感謝" to "감사", "愛國" to "애국",
        "自由" to "자유", "平等" to "평등", "民主" to "민주", "正義" to "정의", "眞理" to "진리",
        "知識" to "지식", "智慧" to "지혜", "經驗" to "경험", "硏究" to "연구", "發明" to "발명",
        // 4급~3급 빈출 한자어
        "發展" to "발전", "變化" to "변화", "成長" to "성장", "進步" to "진보", "改革" to "개혁",
        "傳統" to "전통", "現代" to "현대", "未來" to "미래", "過去" to "과거", "現在" to "현재",
        "原因" to "원인", "結果" to "결과", "目的" to "목적", "方法" to "방법", "條件" to "조건",
        "關係" to "관계", "影響" to "영향", "價値" to "가치", "意味" to "의미", "精神" to "정신",
        "物質" to "물질", "現象" to "현상", "本質" to "본질", "構造" to "구조", "機能" to "기능",
        "制度" to "제도", "組織" to "조직", "團體" to "단체", "機關" to "기관", "施設" to "시설",
        "生産" to "생산", "消費" to "소비", "流通" to "유통", "貿易" to "무역", "輸出" to "수출",
        "輸入" to "수입", "投資" to "투자", "資本" to "자본", "勞動" to "노동", "資源" to "자원",
        "外交" to "외교", "國防" to "국방", "統一" to "통일", "獨立" to "독립", "主權" to "주권",
        "責任" to "책임", "義務" to "의무", "權利" to "권리", "契約" to "계약", "協同" to "협동"
    )

    /** 반의자(뜻이 반대인 한자) 쌍 */
    private val antonymPairs: List<Pair<String, String>> = listOf(
        "大" to "小", "上" to "下", "左" to "右", "前" to "後", "內" to "外",
        "男" to "女", "東" to "西", "南" to "北", "長" to "短", "多" to "少",
        "高" to "低", "明" to "暗", "强" to "弱", "新" to "舊", "始" to "終",
        "生" to "死", "天" to "地", "晝" to "夜", "春" to "秋", "夏" to "冬",
        "白" to "黑", "善" to "惡", "勝" to "敗", "進" to "退", "出" to "入",
        "開" to "閉", "問" to "答", "動" to "靜", "輕" to "重", "遠" to "近",
        "早" to "晩", "老" to "少", "古" to "今", "公" to "私", "有" to "無",
        "正" to "反", "同" to "異", "苦" to "樂", "貧" to "富", "利" to "害",
        "加" to "減", "增" to "減", "登" to "降", "昇" to "降", "冷" to "溫",
        "寒" to "暑", "乾" to "濕", "深" to "淺", "廣" to "狹", "厚" to "薄"
    )

    /** 유의자(뜻이 비슷한 한자) 쌍 */
    private val synonymPairs: List<Pair<String, String>> = listOf(
        "始" to "初", "見" to "視", "言" to "語", "國" to "邦", "家" to "宅",
        "學" to "習", "思" to "考", "道" to "路", "友" to "朋", "力" to "勢",
        "美" to "麗", "大" to "巨", "小" to "微", "高" to "崇", "明" to "亮",
        "快" to "速", "行" to "步", "作" to "造", "求" to "探", "知" to "識",
        "愛" to "好", "喜" to "樂", "悲" to "哀", "恐" to "懼", "爭" to "鬪",
        "守" to "護", "助" to "扶", "改" to "革", "完" to "全", "永" to "久"
    )

    fun generate(
        allEntries: List<HanjaEntry>,
        grade: HanjaGrade,
        random: Random = Random.Default
    ): List<HanjaMockQuestion> {
        val pool = HanjaQuizGenerator.entriesFor(allEntries, grade, HanjaRangeMode.CUMULATIVE)
        if (pool.size < 4) return emptyList()

        val byChar = pool.associateBy { it.character }
        val plan = sectionPlanFor(grade)
        val result = ArrayList<HanjaMockQuestion>(grade.mockQuestionCount)
        val usedPrompts = HashSet<String>()

        for (section in plan) {
            repeat(section.count) {
                val q = buildQuestion(
                    index = result.size,
                    type = section.type,
                    pool = pool,
                    byChar = byChar,
                    usedPrompts = usedPrompts,
                    random = random
                ) ?: buildMeaningSoundQuestion(result.size, pool, usedPrompts, random)
                result.add(q)
            }
        }
        return result
    }

    private fun buildQuestion(
        index: Int,
        type: HanjaMockQuestionType,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedPrompts: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? = when (type) {
        HanjaMockQuestionType.MEANING_SOUND -> buildMeaningSoundQuestion(index, pool, usedPrompts, random)
        HanjaMockQuestionType.FIND_HANJA -> buildFindHanjaQuestion(index, pool, usedPrompts, random)
        HanjaMockQuestionType.COMPOUND_READING -> buildCompoundQuestion(index, pool, byChar, usedPrompts, random)
        HanjaMockQuestionType.STROKE_COUNT -> buildStrokeCountQuestion(index, pool, usedPrompts, random)
        HanjaMockQuestionType.SAME_RADICAL -> buildSameRadicalQuestion(index, pool, usedPrompts, random)
        HanjaMockQuestionType.SAME_SOUND -> buildSameSoundQuestion(index, pool, usedPrompts, random)
        HanjaMockQuestionType.ANTONYM -> buildPairQuestion(index, HanjaMockQuestionType.ANTONYM, antonymPairs, pool, byChar, usedPrompts, random)
        HanjaMockQuestionType.SYNONYM -> buildPairQuestion(index, HanjaMockQuestionType.SYNONYM, synonymPairs, pool, byChar, usedPrompts, random)
    }

    private fun pickFreshEntry(
        pool: List<HanjaEntry>,
        usedPrompts: MutableSet<String>,
        keyPrefix: String,
        random: Random
    ): HanjaEntry {
        val unused = pool.filter { "$keyPrefix:${it.character}" !in usedPrompts }
        val picked = (if (unused.isNotEmpty()) unused else pool).random(random)
        usedPrompts.add("$keyPrefix:${picked.character}")
        return picked
    }

    private fun buildMeaningSoundQuestion(
        index: Int,
        pool: List<HanjaEntry>,
        usedPrompts: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion {
        val target = pickFreshEntry(pool, usedPrompts, "ms", random)
        val distractors = pool
            .filter { it.character != target.character && it.meaningSound != target.meaningSound }
            .shuffled(random)
            .sortedByDescending { HanjaQuizGenerator.visualSimilarityScore(target, it) }
            .map { it.meaningSound }
            .distinct()
            .take(3)
        val choices = (distractors + target.meaningSound).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.MEANING_SOUND,
            promptMain = target.character,
            choices = choices,
            correctChoiceIndex = choices.indexOf(target.meaningSound),
            explanation = "${target.character} : ${target.meaningSound} (${target.grade.label})",
            isHanjaChoice = false
        )
    }

    private fun buildFindHanjaQuestion(
        index: Int,
        pool: List<HanjaEntry>,
        usedPrompts: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion {
        val target = pickFreshEntry(pool, usedPrompts, "fh", random)
        val distractors = pool
            .filter { it.character != target.character && it.meaningSound != target.meaningSound }
            .shuffled(random)
            .sortedByDescending { HanjaQuizGenerator.visualSimilarityScore(target, it) }
            .map { it.character }
            .distinct()
            .take(3)
        val choices = (distractors + target.character).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.FIND_HANJA,
            promptMain = target.meaningSound,
            choices = choices,
            correctChoiceIndex = choices.indexOf(target.character),
            explanation = "${target.meaningSound} = ${target.character} (${target.grade.label})",
            isHanjaChoice = true
        )
    }

    private fun buildCompoundQuestion(
        index: Int,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedPrompts: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        // 1) 큐레이션된 공식 한자어 중 현재 급수 한자들로만 이루어진 단어 우선 선택
        val validCurated = compoundWords.filter { (word, _) ->
            word.length == 2 &&
                byChar.containsKey(word[0].toString()) &&
                byChar.containsKey(word[1].toString()) &&
                "cw:$word" !in usedPrompts
        }

        val (word, reading) = if (validCurated.isNotEmpty()) {
            validCurated.random(random)
        } else {
            // 2) 급수 내 두 한자 조합으로 독음 문제 생성 (8급 등에서 4문항 이상 안정적 보장)
            val a = pool.random(random)
            val b = pool.filter { it.character != a.character }.random(random)
            "${a.character}${b.character}" to "${a.sound}${b.sound}"
        }
        usedPrompts.add("cw:$word")

        val c1 = byChar[word[0].toString()]
        val c2 = byChar[word[1].toString()]
        val soundPool = pool.map { it.sound }.distinct().shuffled(random)
        val distractors = LinkedHashSet<String>()
        // 앞글자 또는 뒷글자 음을 같은 급수 다른 한자 음으로 바꾼 그럴듯한 오답 생성
        for (s in soundPool) {
            if (distractors.size >= 3) break
            val cand1 = if (c1 != null && s != c1.sound) "$s${reading.drop(1)}" else null
            val cand2 = if (c2 != null && s != c2.sound) "${reading.take(1)}$s" else null
            listOfNotNull(cand1, cand2).forEach { cand ->
                if (distractors.size < 3 && cand != reading) distractors.add(cand)
            }
        }
        if (distractors.size < 3) return null

        val choices = (distractors.take(3) + reading).shuffled(random)
        val detail = if (c1 != null && c2 != null) {
            "$word ($reading) = ${c1.meaningSound} + ${c2.meaningSound}"
        } else {
            "$word : $reading"
        }
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.COMPOUND_READING,
            promptMain = word,
            choices = choices,
            correctChoiceIndex = choices.indexOf(reading),
            explanation = detail,
            isHanjaChoice = false
        )
    }

    private fun buildStrokeCountQuestion(
        index: Int,
        pool: List<HanjaEntry>,
        usedPrompts: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val valid = pool.filter { it.strokeCount in 2..24 }
        if (valid.isEmpty()) return null
        val target = pickFreshEntry(valid, usedPrompts, "sc", random)
        val ans = target.strokeCount
        val offsets = listOf(-2, -1, 1, 2, 3).shuffled(random)
        val wrongCounts = LinkedHashSet<Int>()
        for (d in offsets) {
            val v = ans + d
            if (v >= 1 && v != ans) wrongCounts.add(v)
            if (wrongCounts.size >= 3) break
        }
        val correctLabel = "${ans}획"
        val choices = (wrongCounts.map { "${it}획" } + correctLabel).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.STROKE_COUNT,
            promptMain = target.character,
            promptSub = "${target.meaningSound}",
            choices = choices,
            correctChoiceIndex = choices.indexOf(correctLabel),
            explanation = "${target.character}(${target.meaningSound})의 총 획수는 ${ans}획입니다.",
            isHanjaChoice = false
        )
    }

    private fun buildSameRadicalQuestion(
        index: Int,
        pool: List<HanjaEntry>,
        usedPrompts: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val byRadical = pool
            .filter { it.radical.isNotBlank() }
            .groupBy { it.radical }
            .filterValues { it.size >= 2 }
        if (byRadical.isEmpty()) return null

        val candidateRadicals = byRadical.keys.shuffled(random)
        for (rad in candidateRadicals) {
            val group = byRadical[rad]!!.shuffled(random)
            val target = group.firstOrNull { "sr:${it.character}" !in usedPrompts } ?: continue
            val match = group.firstOrNull { it.character != target.character } ?: continue
            val distractors = pool
                .filter { it.radical != rad && it.character != target.character && it.character != match.character }
                .shuffled(random)
                .map { it.character }
                .distinct()
                .take(3)
            if (distractors.size < 3) continue
            usedPrompts.add("sr:${target.character}")
            val choices = (distractors + match.character).shuffled(random)
            return HanjaMockQuestion(
                index = index,
                type = HanjaMockQuestionType.SAME_RADICAL,
                promptMain = target.character,
                promptSub = "부수: ${target.radical}",
                choices = choices,
                correctChoiceIndex = choices.indexOf(match.character),
                explanation = "${target.character}와 ${match.character}(${match.meaningSound}) 모두 부수가 '${rad}'입니다.",
                isHanjaChoice = true
            )
        }
        return null
    }

    private fun buildSameSoundQuestion(
        index: Int,
        pool: List<HanjaEntry>,
        usedPrompts: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val bySound = pool.groupBy { it.sound }.filterValues { it.size >= 2 }
        if (bySound.isEmpty()) return null
        val sound = bySound.keys.shuffled(random).firstOrNull() ?: return null
        val group = bySound[sound]!!.shuffled(random)
        val target = group.first()
        val match = group[1]
        val distractors = pool
            .filter { it.sound != sound }
            .shuffled(random)
            .map { it.character }
            .distinct()
            .take(3)
        if (distractors.size < 3) return null
        val choices = (distractors + match.character).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.SAME_SOUND,
            promptMain = target.character,
            promptSub = "${target.meaningSound}",
            choices = choices,
            correctChoiceIndex = choices.indexOf(match.character),
            explanation = "${target.character}와 ${match.character}(${match.meaningSound}) 모두 음이 '${sound}'입니다.",
            isHanjaChoice = true
        )
    }

    private fun buildPairQuestion(
        index: Int,
        type: HanjaMockQuestionType,
        pairs: List<Pair<String, String>>,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedPrompts: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val validPairs = pairs.flatMap { (a, b) -> listOf(a to b, b to a) }.filter { (a, b) ->
            byChar.containsKey(a) && byChar.containsKey(b) && "${type.name}:$a" !in usedPrompts
        }
        if (validPairs.isEmpty()) return null
        val (promptChar, answerChar) = validPairs.random(random)
        val target = byChar[promptChar]!!
        val answer = byChar[answerChar]!!
        usedPrompts.add("${type.name}:$promptChar")

        val distractors = pool
            .filter { it.character != promptChar && it.character != answerChar }
            .shuffled(random)
            .sortedByDescending { HanjaQuizGenerator.visualSimilarityScore(answer, it) }
            .map { it.character }
            .distinct()
            .take(3)
        if (distractors.size < 3) return null

        val choices = (distractors + answerChar).shuffled(random)
        val relation = if (type == HanjaMockQuestionType.ANTONYM) "반의자" else "유의자"
        return HanjaMockQuestion(
            index = index,
            type = type,
            promptMain = target.character,
            promptSub = "${target.meaningSound}",
            choices = choices,
            correctChoiceIndex = choices.indexOf(answerChar),
            explanation = "${target.character}(${target.meaningSound})의 $relation = ${answer.character}(${answer.meaningSound})",
            isHanjaChoice = true
        )
    }
}
