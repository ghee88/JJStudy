package com.jjstudy.app.domain.hanja

import com.jjstudy.app.domain.model.HanjaEntry
import com.jjstudy.app.domain.model.HanjaGrade
import com.jjstudy.app.domain.model.HanjaMockQuestion
import com.jjstudy.app.domain.model.HanjaMockQuestionType
import com.jjstudy.app.domain.model.HanjaMockSectionPlan
import com.jjstudy.app.domain.model.HanjaRangeMode
import kotlin.random.Random

/**
 * 사단법인 대한검정회 한자급수자격검정시험(8급~3급) 실제 기출문제 8대 섹션 패턴 기반 모의고사 생성기.
 *
 * [준5급 공식 50문항 구성]
 *  1~10번 : 한자의 훈음으로 바른 것을 고르시오 (10문항)
 * 11~20번 : 훈음에 맞는 한자를 고르시오 (10문항)
 * 21~26번 : 물음에 알맞은 답을 고르시오 - 획수/부수/반의자/유의자/같은음 (6문항)
 * 27~31번 : 어휘의 독음이 바른 것을 고르시오 (5문항)
 * 32~34번 : 어휘의 뜻으로 알맞은 것을 고르시오 (3문항)
 * 35~38번 : 낱말을 한자로 바르게 쓴 것을 고르시오 (4문항)
 * 39~44번 : 밑줄 친 어휘의 알맞은 독음을 고르시오 (6문항)
 * 45~50번 : 밑줄 친 부분을 한자로 바르게 쓴 것을 고르시오 (6문항)
 */
object HanjaMockExamGenerator {

    data class VocabItem(
        val hanja: String,
        val reading: String,
        val meaning: String,
        val before: String,
        val after: String
    )

    data class PictureItem(
        val hanja: String,
        val emoji: String,
        val hint: String
    )

    data class IdiomItem(
        val idiom: String,
        val reading: String,
        val meaning: String
    )

    data class YakjaItem(
        val standard: String,
        val abbreviated: String,
        val meaningSound: String
    )

    /**
     * 사단법인 대한검정회 8급~3급 각 급수별 검증된 공식 출제 문항 수 및 섹션 구성:
     * - 8급(25) / 7급(25): 그림(상형) 문제 포함, 40분, 객관식 4지선다
     * - 6급(50) / 준5급(50): 8대 출제 섹션, 40분, 객관식 4지선다 (준5급 1~50번 정확 일치)
     * - 5급(100): 객관식 50 + 주관식(실전) 50, 60분
     * - 준4급·4급(100): 객관식 50 + 주관식(실전) 50 + 사자성어, 60분
     * - 준3급·3급(100): 객관식 50 + 주관식(실전) 50 + 사자성어 + 약자(略字), 60분
     */
    fun sectionPlanFor(grade: HanjaGrade): List<HanjaMockSectionPlan> = when (grade) {
        HanjaGrade.GRADE_8 -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.PICTURE_HANJA, 4),
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 7),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 6),
            HanjaMockSectionPlan(HanjaMockQuestionType.GENERAL_QUESTION, 3),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_READING, 3),
            HanjaMockSectionPlan(HanjaMockQuestionType.WORD_TO_HANJA, 2)
        )

        HanjaGrade.GRADE_7 -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.PICTURE_HANJA, 3),
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 7),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 6),
            HanjaMockSectionPlan(HanjaMockQuestionType.GENERAL_QUESTION, 3),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_READING, 3),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_READING, 3)
        )

        HanjaGrade.GRADE_6 -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 12),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.GENERAL_QUESTION, 6),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_READING, 6),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_MEANING, 4),
            HanjaMockSectionPlan(HanjaMockQuestionType.WORD_TO_HANJA, 4),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_READING, 4),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_TO_HANJA, 4)
        )

        HanjaGrade.GRADE_5B -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.GENERAL_QUESTION, 6),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_READING, 5),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_MEANING, 3),
            HanjaMockSectionPlan(HanjaMockQuestionType.WORD_TO_HANJA, 4),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_READING, 6),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_TO_HANJA, 6)
        )

        HanjaGrade.GRADE_5 -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 20),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 18),
            HanjaMockSectionPlan(HanjaMockQuestionType.GENERAL_QUESTION, 12),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_READING, 12),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_MEANING, 8),
            HanjaMockSectionPlan(HanjaMockQuestionType.WORD_TO_HANJA, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_READING, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_TO_HANJA, 10)
        )

        HanjaGrade.GRADE_4B, HanjaGrade.GRADE_4 -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 18),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 16),
            HanjaMockSectionPlan(HanjaMockQuestionType.GENERAL_QUESTION, 12),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_READING, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_MEANING, 8),
            HanjaMockSectionPlan(HanjaMockQuestionType.WORD_TO_HANJA, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_READING, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_TO_HANJA, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.FOUR_CHAR_IDIOM, 6)
        )

        HanjaGrade.GRADE_3B, HanjaGrade.GRADE_3 -> listOf(
            HanjaMockSectionPlan(HanjaMockQuestionType.MEANING_SOUND, 16),
            HanjaMockSectionPlan(HanjaMockQuestionType.FIND_HANJA, 14),
            HanjaMockSectionPlan(HanjaMockQuestionType.GENERAL_QUESTION, 12),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_READING, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.VOCAB_MEANING, 8),
            HanjaMockSectionPlan(HanjaMockQuestionType.WORD_TO_HANJA, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_READING, 10),
            HanjaMockSectionPlan(HanjaMockQuestionType.SENTENCE_TO_HANJA, 8),
            HanjaMockSectionPlan(HanjaMockQuestionType.FOUR_CHAR_IDIOM, 6),
            HanjaMockSectionPlan(HanjaMockQuestionType.ABBREVIATED_HANJA, 6)
        )
    }

    /** 8급·7급 초반부 공식 출제: 상형 그림 보고 한자 찾기 */
    private val pictureBank: List<PictureItem> = listOf(
        PictureItem("山", "⛰️", "우뚝 솟은 산 봉우리"),
        PictureItem("日", "☀️", "하늘에 밝게 뜬 해"),
        PictureItem("月", "🌙", "밤하늘의 초승달"),
        PictureItem("木", "🌳", "줄기와 가지가 뻗은 나무"),
        PictureItem("水", "💧", "졸졸 흐르는 맑은 물"),
        PictureItem("火", "🔥", "활활 타오르는 불꽃"),
        PictureItem("門", "🚪", "양쪽으로 여닫는 대문"),
        PictureItem("目", "👁️", "사물을 바라보는 눈"),
        PictureItem("口", "👄", "말하고 먹는 입"),
        PictureItem("手", "✋", "다섯 손가락이 있는 손"),
        PictureItem("足", "🦶", "걸어 다니는 발"),
        PictureItem("王", "👑", "나라를 다스리는 임금"),
        PictureItem("女", "👩", "여자 사람"),
        PictureItem("男", "👨", "밭에서 일하는 남자"),
        PictureItem("花", "🌸", "예쁘게 핀 꽃"),
        PictureItem("雨", "🌧️", "하늘에서 내리는 비"),
        PictureItem("林", "🌲🌲", "나무가 여럿 모인 수풀")
    )

    /** 준4급~3급 공식 출제: 대한검정회 빈출 사자성어(고사성어) */
    private val idiomBank: List<IdiomItem> = listOf(
        IdiomItem("過猶不及", "과유불급", "정도가 지나침은 미치지 못함과 같다"),
        IdiomItem("苦盡甘來", "고진감래", "고생 끝에 낙이 온다"),
        IdiomItem("易地思之", "역지사지", "처지를 바꾸어 생각해 본다"),
        IdiomItem("明鏡止水", "명경지수", "맑은 거울과 고요한 물처럼 깨끗한 마음"),
        IdiomItem("晝耕夜讀", "주경야독", "낮에는 일하고 밤에는 공부한다"),
        IdiomItem("同病相憐", "동병상련", "같은 처지의 사람끼리 서로 가엾게 여김"),
        IdiomItem("勸善懲惡", "권선징악", "착한 일을 권하고 악한 일을 벌함"),
        IdiomItem("自業自得", "자업자득", "자기가 저지른 일의 결과를 스스로 받음"),
        IdiomItem("溫故知新", "온고지신", "옛것을 익히고 그것을 미루어 새것을 앎"),
        IdiomItem("一石二鳥", "일석이조", "돌 하나를 던져 새 두 마리를 잡음"),
        IdiomItem("百戰百勝", "백전백승", "백 번 싸워 백 번 다 이김"),
        IdiomItem("十中八九", "십중팔구", "열 가운데 여덟이나 아홉은 거의 틀림없음"),
        IdiomItem("作心三日", "작심삼일", "결심이 사흘을 가지 못하고 금세 흐지부지됨"),
        IdiomItem("雪上加霜", "설상가상", "눈 위에 서리가 덮이듯 어려운 일이 겹침"),
        IdiomItem("漁父之利", "어부지리", "둘이 다투는 사이에 제삼자가 이익을 얻음"),
        IdiomItem("塞翁之馬", "새옹지마", "인생의 길흉화복은 예측하기 어려움"),
        IdiomItem("臥薪嘗膽", "와신상담", "목표를 이루기 위해 온갖 고생을 견딤"),
        IdiomItem("畫龍點睛", "화룡점정", "가장 중요한 부분을 마쳐 일을 완성함")
    )

    /** 준3급~3급 공식 출제: 대한검정회 필수 약자(略字) ↔ 정자 */
    private val yakjaBank: List<YakjaItem> = listOf(
        YakjaItem("學", "学", "배울 학"),
        YakjaItem("國", "国", "나라 국"),
        YakjaItem("會", "会", "모일 회"),
        YakjaItem("萬", "万", "일만 만"),
        YakjaItem("體", "体", "몸 체"),
        YakjaItem("禮", "礼", "예도 례"),
        YakjaItem("廣", "広", "넓을 광"),
        YakjaItem("實", "実", "열매 실"),
        YakjaItem("對", "対", "대할 대"),
        YakjaItem("圖", "図", "그림 도"),
        YakjaItem("點", "点", "점 점"),
        YakjaItem("聲", "声", "소리 성"),
        YakjaItem("寶", "宝", "보배 보"),
        YakjaItem("當", "当", "마땅 당"),
        YakjaItem("鐵", "鉄", "쇠 철"),
        YakjaItem("發", "発", "필 발"),
        YakjaItem("獨", "独", "홀로 독"),
        YakjaItem("讀", "読", "읽을 독"),
        YakjaItem("賣", "売", "팔 매"),
        YakjaItem("氣", "気", "기운 기"),
        YakjaItem("醫", "医", "의원 의"),
        YakjaItem("樂", "楽", "즐길 락"),
        YakjaItem("藥", "薬", "약 약"),
        YakjaItem("數", "数", "셀 수"),
        YakjaItem("傳", "伝", "전할 전"),
        YakjaItem("價", "価", "값 가"),
        YakjaItem("變", "変", "변할 변"),
        YakjaItem("歸", "帰", "돌아갈 귀")
    )

    /**
     * 대한검정회 8급~3급 빈출 어휘 + 뜻풀이 + 실전 문장형(밑줄) 예문 풀.
     * 현재 선택된 급수의 누적 배정한자로 구성된 어휘만 자동 선별하여 출제합니다.
     */
    private val vocabBank: List<VocabItem> = listOf(
        // 8급~7급 기초 어휘
        VocabItem("大韓", "대한", "우리나라 대한민국의 줄임말", "자랑스러운 ", "의 역사를 배워요."),
        VocabItem("韓國", "한국", "우리나라의 이름", "우리 가족은 ", "에서 살고 있어요."),
        VocabItem("民國", "민국", "국민이 주인인 나라", "대한민국은 자유로운 민주 ", "입니다."),
        VocabItem("學校", "학교", "학생들이 모여 공부하는 곳", "아침에 친구들과 함께 ", "에 갔어요."),
        VocabItem("學生", "학생", "학교에서 공부하는 사람", "도서관에서 많은 ", "들이 책을 읽어요."),
        VocabItem("先生", "선생", "학생을 가르치는 스승", "교실에서 ", "님께 공손히 인사했어요."),
        VocabItem("父母", "부모", "아버지와 어머니", "언제나 ", "님께 감사하는 마음을 가져요."),
        VocabItem("兄弟", "형제", "형과 아우를 아울러 이르는 말", "우애 깊은 ", "가 서로 도와요."),
        VocabItem("大小", "대소", "크고 작음의 정도", "여러 가지 ", "의 상자를 정리했어요."),
        VocabItem("上下", "상하", "위와 아래", "계단을 오를 때 ", "를 잘 살펴요."),
        VocabItem("左右", "좌우", "왼쪽과 오른쪽", "횡단보도를 건널 때 ", "를 확인해요."),
        VocabItem("前後", "전후", "앞과 뒤", "줄을 설 때 ", " 간격을 지켜요."),
        VocabItem("內外", "내외", "안과 밖", "교실 ", "를 깨끗하게 청소했어요."),
        VocabItem("男女", "남녀", "남자와 여자", "우리 반 ", " 친구들이 모두 친해요."),
        VocabItem("東西", "동서", "동쪽과 서쪽", "나침반으로 ", "남북 방향을 찾아요."),
        VocabItem("南北", "남북", "남쪽과 북쪽", "철새들이 ", "을 오가며 날아가요."),
        VocabItem("春夏", "춘하", "봄과 여름", "따뜻한 ", "에는 꽃과 나무가 자라요."),
        VocabItem("秋冬", "추동", "가을과 겨울", "선선한 ", "에는 따뜻한 옷을 입어요."),
        VocabItem("山水", "산수", "산과 물의 아름다운 자연 경치", "병풍에 아름다운 ", "가 그려져 있어요."),
        VocabItem("日月", "일월", "해와 달, 또는 흐르는 세월", "하늘에 빛나는 ", "을 바라보았어요."),
        VocabItem("江山", "강산", "강과 산, 곧 우리나라의 자연", "금수", "처럼 아름다운 우리나라예요."),
        VocabItem("天地", "천지", "하늘과 땅의 온 세상", "밤사이 흰 눈이 ", "를 덮었어요."),
        VocabItem("靑山", "청산", "푸른 나무가 우거진 산", "저 멀리 푸른 ", "이 보여요."),
        VocabItem("白雪", "백설", "하얗게 내린 눈", "겨울 아침 마당에 ", "이 소복이 쌓였어요."),
        VocabItem("長短", "장단", "길고 짧음", "줄넘기의 ", "을 내 키에 맞추었어요."),
        VocabItem("四季", "사계", "봄·여름·가을·겨울의 네 계절", "우리나라는 ", "절이 뚜렷해요."),
        VocabItem("今日", "금일", "지나가고 있는 바로 오늘", "", "의 할 일을 미리 적어 두었어요."),
        VocabItem("明日", "명일", "오늘의 바로 다음 날인 내일", "", "은 즐거운 현장 학습 날이에요."),
        VocabItem("時間", "시간", "어떤 시각에서 다른 시각까지의 사이", "약속 ", "을 꼭 지키는 어린이가 돼요."),
        VocabItem("自然", "자연", "사람의 힘이 더해지지 않은 산·강·하늘", "우리는 아름다운 ", "을 아끼고 보호해요."),
        VocabItem("人間", "인간", "생각하고 말하며 살아가는 사람", "책은 ", "에게 지혜를 선물해 주어요."),
        VocabItem("世界", "세계", "지구 위의 모든 나라와 인류", "지구본으로 ", " 여러 나라를 찾아보았어요."),
        VocabItem("平和", "평화", "전쟁이나 다툼 없이 평온하고 화목함", "온 세상에 ", "가 가득하길 바라요."),
        VocabItem("家族", "가족", "부모와 자녀가 함께 이루는 집안", "주말에 온 ", "이 모여 맛있는 저녁을 먹었어요."),
        VocabItem("敎室", "교실", "학교에서 수업을 받는 방", "수업 종이 울려 ", "로 얼른 들어갔어요."),
        VocabItem("讀書", "독서", "책을 읽는 일", "매일 밤 잠들기 전에 ", "를 해요."),
        VocabItem("運動", "운동", "몸을 튼튼하게 하기 위해 움직임", "운동장에서 줄넘기 ", "을 열심히 했어요."),
        VocabItem("音樂", "음악", "소리로 아름다움을 표현하는 예술", "리코더로 신나는 ", "을 연주했어요."),
        VocabItem("美術", "미술", "그림이나 조각으로 아름다움을 표현함", "", " 시간에 예쁜 풍경화를 그렸어요."),
        VocabItem("科學", "과학", "자연의 원리를 탐구하는 학문", "", " 실험실에서 재미있는 실험을 했어요."),
        VocabItem("數學", "수학", "수와 도형의 규칙을 공부하는 학문", "매일 꾸준히 ", " 문제를 풀어요."),
        VocabItem("國語", "국어", "한 나라의 국민이 쓰는 말과 글", "우리말을 바르게 쓰는 ", " 시간이 좋아요."),
        // 6급~준5급~5급 빈출 어휘
        VocabItem("社會", "사회", "사람들이 모여 함께 살아가는 공동체", "서로 배려하며 따뜻한 ", "를 만들어요."),
        VocabItem("文化", "문화", "인류가 오랜 세월 이룩한 생활 양식", "박물관에서 우리나라 전통 ", "를 배웠어요."),
        VocabItem("歷史", "역사", "인류 사회가 변천하고 발전해 온 발자취", "오랜 ", "가 담긴 궁궐을 둘러보았어요."),
        VocabItem("經濟", "경제", "재화를 생산하고 소비하는 활동", "용돈 기입장을 쓰며 ", " 관념을 길러요."),
        VocabItem("交通", "교통", "사람과 물건이 오가는 일", "횡단보도에서는 ", " 신호를 꼭 지켜야 해요."),
        VocabItem("農業", "농업", "논밭을 갈아 농작물을 기르는 산업", "우리나라의 전통 산업 중 하나는 ", "입니다."),
        VocabItem("工業", "공업", "원료를 가공해 물건을 만드는 산업", "첨단 ", " 기술이 날로 발전하고 있어요."),
        VocabItem("商業", "상업", "물건을 사고팔아 이익을 얻는 일", "시장에는 ", "에 종사하는 상인들이 많아요."),
        VocabItem("都市", "도시", "많은 사람이 모여 살고 상공업이 발달한 곳", "높은 건물이 많은 큰 ", "에 다녀왔어요."),
        VocabItem("公園", "공원", "사람들이 쉬고 즐길 수 있게 꾸민 곳", "주말에 가족과 함께 ", "에서 산책했어요."),
        VocabItem("病院", "병원", "아픈 사람을 진찰하고 치료하는 곳", "감기에 걸려서 엄마와 ", "에 갔어요."),
        VocabItem("銀行", "은행", "돈을 맡기고 빌려주는 금융 기관", "저금통의 돈을 ", "에 저축했어요."),
        VocabItem("市場", "시장", "여러 물건을 사고파는 장터", "할머니와 함께 전통 ", "에서 과일을 샀어요."),
        VocabItem("會社", "회사", "여럿이 모여 사업을 하는 조직", "아빠는 아침 일찍 ", "에 출근하셨어요."),
        VocabItem("工場", "공장", "기계로 물건을 만들어 내는 곳", "견학을 가서 자동차 ", "을 구경했어요."),
        VocabItem("道路", "도로", "사람이나 차가 다니는 큰 길", "새로 넓어진 ", " 위로 차들이 달려요."),
        VocabItem("環境", "환경", "생물을 둘러싼 자연과 생활 여건", "분리수거를 잘해 지구 ", "을 지켜요."),
        VocabItem("保護", "보호", "위험에서 지켜 잘 보살핌", "멸종 위기 동물을 ", "해야 해요."),
        VocabItem("安全", "안전", "위험이 없고 편안한 상태", "자전거를 탈 때는 ", "모를 꼭 써요."),
        VocabItem("健康", "건강", "몸과 마음이 튼튼하고 병이 없음", "골고루 잘 먹어야 ", "하게 자라요."),
        VocabItem("生活", "생활", "목숨을 유지하며 살아가는 활동", "규칙적인 ", " 습관을 기르고 있어요."),
        VocabItem("努力", "노력", "목적을 이루려고 힘을 다해 애씀", "꾸준한 ", " 끝에 한자 시험에 합격했어요."),
        VocabItem("成功", "성공", "목적한 바를 훌륭히 이룸", "포기하지 않고 도전해 마침내 ", "했어요."),
        VocabItem("失敗", "실패", "뜻한 대로 되지 않고 어그러짐", "", "는 성공의 어머니라는 말이 있어요."),
        VocabItem("希望", "희망", "앞으로 잘되기를 바라는 마음", "새해에는 밝은 ", "을 품고 시작해요."),
        VocabItem("勇氣", "용기", "두려워하지 않고 씩씩하게 나아가는 기운", "어려운 일에도 ", "를 내어 도전했어요."),
        VocabItem("感謝", "감사", "고마운 마음을 느낌", "도와준 친구에게 진심으로 ", "했어요."),
        VocabItem("自由", "자유", "남에게 구속받지 않고 스스로 행함", "책임 있는 ", "를 누릴 줄 알아야 해요."),
        VocabItem("平等", "평등", "차별 없이 모두 고르고 같음", "모든 사람은 법 앞에 ", "합니다."),
        VocabItem("知識", "지식", "배워서 알게 된 정보와 내용", "책을 많이 읽으면 풍부한 ", "이 쌓여요."),
        VocabItem("經驗", "경험", "직접 해 보거나 겪어 봄", "여행은 소중한 ", "을 선물해 주어요."),
        VocabItem("硏究", "연구", "어떤 일을 깊이 조사하고 탐구함", "과학자들은 새로운 기술을 ", "해요."),
        VocabItem("發明", "발명", "전에 없던 물건을 새로 만들어 냄", "에디슨은 전구를 ", "한 위대한 사람이에요."),
        // 4급~3급 심화 어휘
        VocabItem("發展", "발전", "더 나은 상태로 나아가며 커짐", "과학 기술의 ", "으로 생활이 편리해졌어요."),
        VocabItem("變化", "변화", "사물의 성질이나 모양이 달라짐", "계절의 ", "에 따라 풍경이 달라져요."),
        VocabItem("成長", "성장", "사람이나 동식물이 자라서 커짐", "어린 묘목이 큰 나무로 ", "했어요."),
        VocabItem("傳統", "전통", "예로부터 전해 내려오는 문화나 풍습", "한복은 우리나라의 아름다운 ", " 의상이에요."),
        VocabItem("未來", "미래", "아직 오지 않은 앞날", "어린이는 우리나라의 밝은 ", "입니다."),
        VocabItem("過去", "과거", "이미 지나가 버린 때", "", "의 잘못을 반성하고 앞으로 나아가요."),
        VocabItem("現在", "현재", "지나가고 있는 지금 이 시간", "", "에 최선을 다하는 것이 중요해요."),
        VocabItem("原因", "원인", "어떤 일이 일어나게 된 까닭", "실수가 생긴 ", "을 차근차근 찾아보았어요."),
        VocabItem("結果", "결과", "어떤 일의 끝맺음으로 생긴 일", "열심히 연습한 덕분에 좋은 ", "를 얻었어요."),
        VocabItem("目的", "목적", "이루고자 하는 목표나 방향", "분명한 ", "을 세우고 계획을 짰어요."),
        VocabItem("方法", "방법", "어떤 일을 해 나가는 수단이나 방식", "문제를 해결할 좋은 ", "을 찾았어요."),
        VocabItem("關係", "관계", "둘 이상의 대상이 서로 맺고 있는 인연", "친구들과 좋은 ", "를 유지해요."),
        VocabItem("責任", "책임", "맡아서 해야 할 임무나 의무", "자신이 맡은 일에는 ", "을 다해요."),
        VocabItem("義務", "의무", "사람으로서 마땅히 지켜야 할 도리", "국민은 법을 지킬 ", "가 있어요."),
        VocabItem("權利", "권리", "어떤 일을 누릴 수 있는 정당한 자격", "모든 어린이는 배울 ", "가 있어요."),
        VocabItem("統一", "통일", "나뉘어 있던 것을 하나로 합침", "남과 북의 평화 ", "을 기원해요."),
        VocabItem("獨立", "독립", "남에게 의지하지 않고 스스로 섬", "우리 선조들은 나라의 ", "을 위해 힘썼어요.")
    )

    private val antonymPairs: List<Pair<String, String>> = listOf(
        "大" to "小", "上" to "下", "左" to "右", "前" to "後", "內" to "外",
        "男" to "女", "東" to "西", "南" to "北", "長" to "短", "多" to "少",
        "高" to "低", "明" to "暗", "强" to "弱", "新" to "舊", "始" to "終",
        "生" to "死", "天" to "地", "晝" to "夜", "春" to "秋", "夏" to "冬",
        "白" to "黑", "善" to "惡", "勝" to "敗", "進" to "退", "出" to "入",
        "開" to "閉", "問" to "答", "動" to "靜", "輕" to "重", "遠" to "近",
        "早" to "晩", "老" to "少", "古" to "今", "公" to "私", "有" to "無",
        "正" to "反", "同" to "異", "苦" to "樂", "貧" to "富", "利" to "害"
    )

    private val synonymPairs: List<Pair<String, String>> = listOf(
        "始" to "初", "見" to "視", "言" to "語", "國" to "邦", "家" to "宅",
        "學" to "習", "思" to "考", "道" to "路", "友" to "朋", "力" to "勢",
        "美" to "麗", "大" to "巨", "小" to "微", "高" to "崇", "明" to "亮",
        "快" to "速", "行" to "步", "作" to "造", "求" to "探", "知" to "識",
        "愛" to "好", "喜" to "樂", "悲" to "哀", "守" to "護", "改" to "革"
    )

    fun generate(
        allEntries: List<HanjaEntry>,
        grade: HanjaGrade,
        random: Random = Random.Default
    ): List<HanjaMockQuestion> {
        val pool = HanjaQuizGenerator.entriesFor(allEntries, grade, HanjaRangeMode.CUMULATIVE)
        if (pool.size < 4) return emptyList()

        val byChar = pool.associateBy { it.character }
        val gradeVocabs = vocabBank.filter { v ->
            v.hanja.length == 2 &&
                byChar.containsKey(v.hanja[0].toString()) &&
                byChar.containsKey(v.hanja[1].toString())
        }

        val plan = sectionPlanFor(grade)
        val result = ArrayList<HanjaMockQuestion>(grade.mockQuestionCount)
        val usedKeys = HashSet<String>()

        for (section in plan) {
            repeat(section.count) { localIdx ->
                val q = when (section.type) {
                    HanjaMockQuestionType.PICTURE_HANJA ->
                        buildPictureHanja(result.size, pool, byChar, usedKeys, random)

                    HanjaMockQuestionType.MEANING_SOUND ->
                        buildMeaningSound(result.size, pool, usedKeys, random)

                    HanjaMockQuestionType.FIND_HANJA ->
                        buildFindHanja(result.size, pool, usedKeys, random)

                    HanjaMockQuestionType.GENERAL_QUESTION ->
                        buildGeneralQuestion(result.size, localIdx, pool, byChar, usedKeys, random)

                    HanjaMockQuestionType.VOCAB_READING ->
                        buildVocabReading(result.size, gradeVocabs, pool, byChar, usedKeys, random)

                    HanjaMockQuestionType.VOCAB_MEANING ->
                        buildVocabMeaning(result.size, gradeVocabs, pool, byChar, usedKeys, random)

                    HanjaMockQuestionType.WORD_TO_HANJA ->
                        buildWordToHanja(result.size, gradeVocabs, pool, byChar, usedKeys, random)

                    HanjaMockQuestionType.SENTENCE_READING ->
                        buildSentenceReading(result.size, gradeVocabs, pool, byChar, usedKeys, random)

                    HanjaMockQuestionType.SENTENCE_TO_HANJA ->
                        buildSentenceToHanja(result.size, gradeVocabs, pool, byChar, usedKeys, random)

                    HanjaMockQuestionType.FOUR_CHAR_IDIOM ->
                        buildFourCharIdiom(result.size, usedKeys, random)

                    HanjaMockQuestionType.ABBREVIATED_HANJA ->
                        buildAbbreviatedHanja(result.size, usedKeys, random)
                } ?: buildMeaningSound(result.size, pool, usedKeys, random)
                result.add(q)
            }
        }
        return result
    }

    private fun pickFreshEntry(
        pool: List<HanjaEntry>,
        usedKeys: MutableSet<String>,
        prefix: String,
        random: Random
    ): HanjaEntry {
        val fresh = pool.filter { "$prefix:${it.character}" !in usedKeys }
        val picked = (if (fresh.isNotEmpty()) fresh else pool).random(random)
        usedKeys.add("$prefix:${picked.character}")
        return picked
    }

    private fun pickVocab(
        gradeVocabs: List<VocabItem>,
        pool: List<HanjaEntry>,
        usedKeys: MutableSet<String>,
        prefix: String,
        random: Random
    ): VocabItem {
        val fresh = gradeVocabs.filter { "$prefix:${it.hanja}" !in usedKeys }
        if (fresh.isNotEmpty()) {
            val v = fresh.random(random)
            usedKeys.add("$prefix:${v.hanja}")
            return v
        }
        if (gradeVocabs.isNotEmpty()) {
            val v = gradeVocabs.random(random)
            usedKeys.add("$prefix:${v.hanja}")
            return v
        }
        // Fallback for very small synthetic test pools
        val a = pool.random(random)
        val b = pool.filter { it.character != a.character }.random(random)
        return VocabItem(
            hanja = "${a.character}${b.character}",
            reading = "${a.sound}${b.sound}",
            meaning = "${a.meaning}과(와) ${b.meaning}",
            before = "생활 속에서 ",
            after = "의 뜻을 바르게 이해해요."
        )
    }

    // 0. 그림(상형)을 보고 알맞은 한자 찾기 (8급·7급 공식 초반부 유형)
    private fun buildPictureHanja(
        index: Int,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val valid = pictureBank.filter { byChar.containsKey(it.hanja) && "pic:${it.hanja}" !in usedKeys }
        if (valid.isEmpty()) return null
        val pick = valid.random(random)
        val target = byChar[pick.hanja]!!
        usedKeys.add("pic:${pick.hanja}")
        val distractors = pool.filter { it.character != target.character }
            .shuffled(random)
            .map { it.character }
            .distinct()
            .take(3)
        if (distractors.size < 3) return null
        val choices = (distractors + target.character).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.PICTURE_HANJA,
            promptMain = pick.emoji,
            promptSub = pick.hint,
            choices = choices,
            correctChoiceIndex = choices.indexOf(target.character),
            explanation = "${pick.emoji} (${pick.hint}) = ${target.character} (${target.meaningSound})",
            isHanjaChoice = true
        )
    }

    // 9. 사자성어(고사성어) 뜻풀이 (준4급~3급 공식 유형)
    private fun buildFourCharIdiom(
        index: Int,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val fresh = idiomBank.filter { "id:${it.idiom}" !in usedKeys }
        val target = (if (fresh.isNotEmpty()) fresh else idiomBank).random(random)
        usedKeys.add("id:${target.idiom}")
        val distractors = idiomBank.filter { it.idiom != target.idiom }
            .shuffled(random)
            .map { it.meaning }
            .distinct()
            .take(3)
        if (distractors.size < 3) return null
        val choices = (distractors + target.meaning).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.FOUR_CHAR_IDIOM,
            promptMain = target.idiom,
            promptSub = "(${target.reading})",
            choices = choices,
            correctChoiceIndex = choices.indexOf(target.meaning),
            explanation = "${target.idiom}(${target.reading}) : ${target.meaning}",
            isHanjaChoice = false
        )
    }

    // 10. 약자(略字) 찾기 (준3급~3급 공식 유형)
    private fun buildAbbreviatedHanja(
        index: Int,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val fresh = yakjaBank.filter { "yk:${it.standard}" !in usedKeys }
        val target = (if (fresh.isNotEmpty()) fresh else yakjaBank).random(random)
        usedKeys.add("yk:${target.standard}")
        val distractors = yakjaBank.filter { it.standard != target.standard }
            .shuffled(random)
            .map { it.abbreviated }
            .distinct()
            .take(3)
        if (distractors.size < 3) return null
        val choices = (distractors + target.abbreviated).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.ABBREVIATED_HANJA,
            promptMain = target.standard,
            promptSub = target.meaningSound,
            choices = choices,
            correctChoiceIndex = choices.indexOf(target.abbreviated),
            explanation = "${target.standard}(${target.meaningSound})의 약자는 ${target.abbreviated}입니다.",
            isHanjaChoice = true
        )
    }

    // 1. 한자의 훈음으로 바른 것을 고르시오
    private fun buildMeaningSound(
        index: Int,
        pool: List<HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion {
        val target = pickFreshEntry(pool, usedKeys, "ms", random)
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

    // 2. 훈음에 맞는 한자를 고르시오
    private fun buildFindHanja(
        index: Int,
        pool: List<HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion {
        val target = pickFreshEntry(pool, usedKeys, "fh", random)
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

    // 3. 물음에 알맞은 답을 고르시오 (반의자 / 같은 부수 / 총 획수 / 유의자 / 같은 음 순환 출제)
    private fun buildGeneralQuestion(
        index: Int,
        localIdx: Int,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val order = listOf(0, 1, 2, 3, 4)
        for (offset in order) {
            val pick = when ((localIdx + offset) % 5) {
                0 -> buildAntonymOrSynonym(index, true, pool, byChar, usedKeys, random)
                1 -> buildSameRadical(index, pool, usedKeys, random)
                2 -> buildStrokeCount(index, pool, usedKeys, random)
                3 -> buildAntonymOrSynonym(index, false, pool, byChar, usedKeys, random)
                else -> buildSameSound(index, pool, usedKeys, random)
            }
            if (pick != null) return pick
        }
        return null
    }

    private fun buildStrokeCount(
        index: Int,
        pool: List<HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val valid = pool.filter { it.strokeCount in 2..24 }
        if (valid.isEmpty()) return null
        val target = pickFreshEntry(valid, usedKeys, "sc", random)
        val ans = target.strokeCount
        val wrongs = listOf(-2, -1, 1, 2, 3).shuffled(random)
            .map { ans + it }.filter { it >= 1 && it != ans }.distinct().take(3)
        if (wrongs.size < 3) return null
        val correctLabel = "${ans}획"
        val choices = (wrongs.map { "${it}획" } + correctLabel).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.GENERAL_QUESTION,
            customInstruction = "다음 한자의 총 획수로 알맞은 것은?",
            promptMain = target.character,
            promptSub = target.meaningSound,
            choices = choices,
            correctChoiceIndex = choices.indexOf(correctLabel),
            explanation = "${target.character}(${target.meaningSound})의 총 획수는 ${ans}획입니다."
        )
    }

    private fun buildSameRadical(
        index: Int,
        pool: List<HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val byRad = pool.filter { it.radical.isNotBlank() }.groupBy { it.radical }.filterValues { it.size >= 2 }
        for (rad in byRad.keys.shuffled(random)) {
            val group = byRad[rad]!!.shuffled(random)
            val target = group.firstOrNull { "sr:${it.character}" !in usedKeys } ?: continue
            val match = group.firstOrNull { it.character != target.character } ?: continue
            val distractors = pool.filter { it.radical != rad && it.character != target.character && it.character != match.character }
                .shuffled(random).map { it.character }.distinct().take(3)
            if (distractors.size < 3) continue
            usedKeys.add("sr:${target.character}")
            val choices = (distractors + match.character).shuffled(random)
            return HanjaMockQuestion(
                index = index,
                type = HanjaMockQuestionType.GENERAL_QUESTION,
                customInstruction = "다음 한자와 부수가 같은 한자는?",
                promptMain = target.character,
                promptSub = "부수: ${target.radical}",
                choices = choices,
                correctChoiceIndex = choices.indexOf(match.character),
                explanation = "${target.character}와 ${match.character}(${match.meaningSound}) 모두 '${rad}' 부수입니다.",
                isHanjaChoice = true
            )
        }
        return null
    }

    private fun buildSameSound(
        index: Int,
        pool: List<HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val bySound = pool.groupBy { it.sound }.filterValues { it.size >= 2 }
        for (sound in bySound.keys.shuffled(random)) {
            val group = bySound[sound]!!.shuffled(random)
            val target = group.firstOrNull { "ss:${it.character}" !in usedKeys } ?: continue
            val match = group.firstOrNull { it.character != target.character } ?: continue
            val distractors = pool.filter { it.sound != sound }.shuffled(random).map { it.character }.distinct().take(3)
            if (distractors.size < 3) continue
            usedKeys.add("ss:${target.character}")
            val choices = (distractors + match.character).shuffled(random)
            return HanjaMockQuestion(
                index = index,
                type = HanjaMockQuestionType.GENERAL_QUESTION,
                customInstruction = "다음 한자와 음(소리)이 같은 한자는?",
                promptMain = target.character,
                promptSub = target.meaningSound,
                choices = choices,
                correctChoiceIndex = choices.indexOf(match.character),
                explanation = "${target.character}와 ${match.character}(${match.meaningSound}) 모두 음이 '${sound}'입니다.",
                isHanjaChoice = true
            )
        }
        return null
    }

    private fun buildAntonymOrSynonym(
        index: Int,
        isAntonym: Boolean,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val pairs = if (isAntonym) antonymPairs else synonymPairs
        val keyPrefix = if (isAntonym) "ant" else "syn"
        val valid = pairs.flatMap { (a, b) -> listOf(a to b, b to a) }.filter { (a, b) ->
            byChar.containsKey(a) && byChar.containsKey(b) && "$keyPrefix:$a" !in usedKeys
        }
        if (valid.isEmpty()) return null
        val (pChar, aChar) = valid.random(random)
        val target = byChar[pChar]!!
        val answer = byChar[aChar]!!
        usedKeys.add("$keyPrefix:$pChar")

        val distractors = pool.filter { it.character != pChar && it.character != aChar }
            .shuffled(random)
            .sortedByDescending { HanjaQuizGenerator.visualSimilarityScore(answer, it) }
            .map { it.character }.distinct().take(3)
        if (distractors.size < 3) return null
        val choices = (distractors + aChar).shuffled(random)
        val instruction = if (isAntonym) {
            "다음 한자와 뜻이 반대(상대)가 되는 한자는?"
        } else {
            "다음 한자와 뜻이 비슷한(유의자) 한자는?"
        }
        val rel = if (isAntonym) "반의자" else "유의자"
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.GENERAL_QUESTION,
            customInstruction = instruction,
            promptMain = target.character,
            promptSub = target.meaningSound,
            choices = choices,
            correctChoiceIndex = choices.indexOf(aChar),
            explanation = "${target.character}(${target.meaningSound})의 $rel = ${answer.character}(${answer.meaningSound})",
            isHanjaChoice = true
        )
    }

    private fun buildReadingDistractors(
        vocab: VocabItem,
        pool: List<HanjaEntry>,
        random: Random
    ): List<String> {
        val soundPool = pool.map { it.sound }.distinct().shuffled(random)
        val distractors = LinkedHashSet<String>()
        val firstChar = vocab.reading.take(1)
        val secondChar = vocab.reading.drop(1)
        for (s in soundPool) {
            if (distractors.size >= 3) break
            val c1 = "$s$secondChar"
            val c2 = "$firstChar$s"
            if (c1 != vocab.reading) distractors.add(c1)
            if (distractors.size < 3 && c2 != vocab.reading) distractors.add(c2)
        }
        return distractors.take(3)
    }

    private fun buildHanjaWordDistractors(
        vocab: VocabItem,
        gradeVocabs: List<VocabItem>,
        pool: List<HanjaEntry>,
        random: Random
    ): List<String> {
        val distractors = LinkedHashSet<String>()
        // 1) 같은 급수 다른 한자어 우선
        gradeVocabs.filter { it.hanja != vocab.hanja && it.reading != vocab.reading }
            .shuffled(random)
            .forEach { if (distractors.size < 3) distractors.add(it.hanja) }
        // 2) 부족하면 한 글자만 바꾼 유사 한자어 조합으로 보충
        val c1 = vocab.hanja.take(1)
        val c2 = vocab.hanja.drop(1)
        for (e in pool.shuffled(random)) {
            if (distractors.size >= 3) break
            val cand = "${e.character}$c2"
            if (cand != vocab.hanja) distractors.add(cand)
            if (distractors.size < 3) {
                val cand2 = "$c1${e.character}"
                if (cand2 != vocab.hanja) distractors.add(cand2)
            }
        }
        return distractors.take(3)
    }

    // 4. 어휘의 독음이 바른 것을 고르시오
    private fun buildVocabReading(
        index: Int,
        gradeVocabs: List<VocabItem>,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val v = pickVocab(gradeVocabs, pool, usedKeys, "vr", random)
        val distractors = buildReadingDistractors(v, pool, random)
        if (distractors.size < 3) return null
        val choices = (distractors + v.reading).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.VOCAB_READING,
            promptMain = v.hanja,
            choices = choices,
            correctChoiceIndex = choices.indexOf(v.reading),
            explanation = "${v.hanja} (${v.reading}) : ${v.meaning}",
            isHanjaChoice = false
        )
    }

    // 5. 어휘의 뜻으로 알맞은 것을 고르시오
    private fun buildVocabMeaning(
        index: Int,
        gradeVocabs: List<VocabItem>,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val v = pickVocab(gradeVocabs, pool, usedKeys, "vm", random)
        val distractors = LinkedHashSet<String>()
        gradeVocabs.filter { it.hanja != v.hanja && it.meaning != v.meaning }
            .shuffled(random)
            .forEach { if (distractors.size < 3) distractors.add(it.meaning) }
        // Fallback meanings from pool if gradeVocabs < 4
        if (distractors.size < 3) {
            vocabBank.filter { it.meaning != v.meaning }.shuffled(random)
                .forEach { if (distractors.size < 3) distractors.add(it.meaning) }
        }
        if (distractors.size < 3) return null
        val choices = (distractors.take(3) + v.meaning).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.VOCAB_MEANING,
            promptMain = v.hanja,
            promptSub = "(${v.reading})",
            choices = choices,
            correctChoiceIndex = choices.indexOf(v.meaning),
            explanation = "${v.hanja}(${v.reading}) = ${v.meaning}",
            isHanjaChoice = false
        )
    }

    // 6. 낱말을 한자로 바르게 쓴 것을 고르시오
    private fun buildWordToHanja(
        index: Int,
        gradeVocabs: List<VocabItem>,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val v = pickVocab(gradeVocabs, pool, usedKeys, "wh", random)
        val distractors = buildHanjaWordDistractors(v, gradeVocabs, pool, random)
        if (distractors.size < 3) return null
        val choices = (distractors + v.hanja).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.WORD_TO_HANJA,
            promptMain = v.reading,
            promptSub = v.meaning,
            choices = choices,
            correctChoiceIndex = choices.indexOf(v.hanja),
            explanation = "${v.reading} = ${v.hanja} (${v.meaning})",
            isHanjaChoice = true
        )
    }

    // 7. 밑줄 친 어휘의 알맞은 독음을 고르시오 (문장 속 밑줄!)
    private fun buildSentenceReading(
        index: Int,
        gradeVocabs: List<VocabItem>,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val v = pickVocab(gradeVocabs, pool, usedKeys, "sr_sent", random)
        val distractors = buildReadingDistractors(v, pool, random)
        if (distractors.size < 3) return null
        val choices = (distractors + v.reading).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.SENTENCE_READING,
            promptMain = v.hanja,
            sentenceBefore = v.before,
            sentenceHighlight = v.hanja,
            sentenceAfter = v.after,
            choices = choices,
            correctChoiceIndex = choices.indexOf(v.reading),
            explanation = "${v.hanja} → '${v.reading}' (${v.meaning})",
            isHanjaChoice = false
        )
    }

    // 8. 밑줄 친 부분을 한자로 바르게 쓴 것을 고르시오 (문장 속 밑줄!)
    private fun buildSentenceToHanja(
        index: Int,
        gradeVocabs: List<VocabItem>,
        pool: List<HanjaEntry>,
        byChar: Map<String, HanjaEntry>,
        usedKeys: MutableSet<String>,
        random: Random
    ): HanjaMockQuestion? {
        val v = pickVocab(gradeVocabs, pool, usedKeys, "sh_sent", random)
        val distractors = buildHanjaWordDistractors(v, gradeVocabs, pool, random)
        if (distractors.size < 3) return null
        val choices = (distractors + v.hanja).shuffled(random)
        return HanjaMockQuestion(
            index = index,
            type = HanjaMockQuestionType.SENTENCE_TO_HANJA,
            promptMain = v.reading,
            sentenceBefore = v.before,
            sentenceHighlight = v.reading,
            sentenceAfter = v.after,
            choices = choices,
            correctChoiceIndex = choices.indexOf(v.hanja),
            explanation = "'${v.reading}' = ${v.hanja} (${v.meaning})",
            isHanjaChoice = true
        )
    }
}
