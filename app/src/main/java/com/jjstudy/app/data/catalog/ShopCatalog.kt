package com.jjstudy.app.data.catalog

import androidx.compose.ui.graphics.Color
import com.jjstudy.app.domain.model.ItemCategory
import com.jjstudy.app.domain.model.ItemGrade
import com.jjstudy.app.domain.model.ShopItem
import com.jjstudy.app.domain.model.SumikkoCharacter
import com.jjstudy.app.domain.model.SumikkoCharacterId

object ShopCatalog {

    val characters: List<SumikkoCharacter> = listOf(
        SumikkoCharacter(
            id = SumikkoCharacterId.SHIROKUMA,
            name = "시로쿠마",
            subtitle = "추위를 타는 포근한 백곰",
            bodyColor = Color(0xFFFFFDF7),
            accentColor = Color(0xFFFFB7C5),
            cardBgColor = Color(0xFFFFEEF2)
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.PENGUIN,
            name = "펭귄?",
            subtitle = "오이를 좋아하는 연두 펭귄",
            bodyColor = Color(0xFFD5EBB5),
            accentColor = Color(0xFFFFD54F),
            cardBgColor = Color(0xFFECF8DD)
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.TONKATSU,
            name = "돈카츠",
            subtitle = "바삭바삭 귀여운 돈가스",
            bodyColor = Color(0xFFE0B472),
            accentColor = Color(0xFFFF9EB5),
            cardBgColor = Color(0xFFFFF2DF)
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.NEKO,
            name = "네코",
            subtitle = "수줍음 많은 삼색 고양이",
            bodyColor = Color(0xFFFFF4DC),
            accentColor = Color(0xFFC89B6E),
            cardBgColor = Color(0xFFFFF7E6)
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.TOKAGE,
            name = "토카게",
            subtitle = "도마뱀인 척하는 하늘 공룡",
            bodyColor = Color(0xFFAEE2F8),
            accentColor = Color(0xFF6BBCE6),
            cardBgColor = Color(0xFFE3F5FF)
        ),
        // 서브 캐릭터 (미니코 11종)
        SumikkoCharacter(
            id = SumikkoCharacterId.EBIFURAI,
            name = "에비후라이노싯뽀",
            subtitle = "돈카츠의 단짝 새우튀김 꼬리",
            bodyColor = Color(0xFFF3CA7A),
            accentColor = Color(0xFFFF6F61),
            cardBgColor = Color(0xFFFFF3E0),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.TAPIOCA,
            name = "타피오카",
            subtitle = "쫀득하고 엉뚱한 핑크 펄",
            bodyColor = Color(0xFFFFC8DD),
            accentColor = Color(0xFFFF8FAB),
            cardBgColor = Color(0xFFFFEEF4),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.FUROSHIKI,
            name = "후로시키",
            subtitle = "시로쿠마의 따뜻한 핑크 보자기",
            bodyColor = Color(0xFFFFB5C8),
            accentColor = Color(0xFFFFF8E7),
            cardBgColor = Color(0xFFFFEBF0),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.ZASSO,
            name = "잣소",
            subtitle = "꽃다발을 꿈꾸는 긍정 새싹",
            bodyColor = Color(0xFFA5D68A),
            accentColor = Color(0xFF6BB85A),
            cardBgColor = Color(0xFFEDF8E6),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.HOKORI,
            name = "호코리",
            subtitle = "방 구석의 몽글몽글 먼지 친구",
            bodyColor = Color(0xFFD8D6DC),
            accentColor = Color(0xFFB5B2BC),
            cardBgColor = Color(0xFFF3F2F5),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.OBAKE,
            name = "오바케",
            subtitle = "청소를 좋아하는 꼬마 유령",
            bodyColor = Color(0xFFFCFCFF),
            accentColor = Color(0xFFC5CAE9),
            cardBgColor = Color(0xFFF0F2FA),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.NISETSUMURI,
            name = "니세츠무리",
            subtitle = "껍데기를 멘 귀여운 민달팽이",
            bodyColor = Color(0xFFC8E9F0),
            accentColor = Color(0xFFE0A98C),
            cardBgColor = Color(0xFFEAF7FA),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.SUZUME,
            name = "스즈메",
            subtitle = "돈카츠 튀김옷을 좋아하는 참새",
            bodyColor = Color(0xFFD2A679),
            accentColor = Color(0xFFFFF6EA),
            cardBgColor = Color(0xFFFAF0E4),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.YAMA,
            name = "야마",
            subtitle = "후지산을 동경하는 작은 산",
            bodyColor = Color(0xFF9AC7E8),
            accentColor = Color(0xFFFFFFFF),
            cardBgColor = Color(0xFFE8F4FC),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.AJIFURAI,
            name = "아지후라이노싯뽀",
            subtitle = "바삭한 전갱이 튀김 꼬리",
            bodyColor = Color(0xFFE5B96F),
            accentColor = Color(0xFFD9824C),
            cardBgColor = Color(0xFFFFF1DC),
            isSubCharacter = true
        ),
        SumikkoCharacter(
            id = SumikkoCharacterId.MOGURA,
            name = "모구라",
            subtitle = "빨간 장화가 멋진 두더지",
            bodyColor = Color(0xFF9E948C),
            accentColor = Color(0xFFE56B6F),
            cardBgColor = Color(0xFFF2EEEB),
            isSubCharacter = true
        )
    )

    /**
     * 7개 카테고리 × (공용 12종 + 캐릭터 특색 5종) = 총 119종 아이템
     * 등급별 가격: N(100) / R(200) / U(300~400) / E(800) / L(1600)
     */
    val items: List<ShopItem> = listOf(
        // =====================================================================
        // 1. 모자 (HAT — 공용 12 + 특색 5 = 17종)
        // =====================================================================
        ShopItem("hat_ballcap", ItemCategory.HAT, "파스텔 볼캡", 100, Color(0xFFB5E2FA), Color(0xFFFFFFFF), ItemGrade.N),
        ShopItem("hat_sprout", ItemCategory.HAT, "새싹 핀", 100, Color(0xFF81C784), Color(0xFF4CAF50), ItemGrade.N),
        ShopItem("hat_bucket", ItemCategory.HAT, "크림 버킷햇", 100, Color(0xFFF6E7CB), Color(0xFFD4B483), ItemGrade.N),
        ShopItem("hat_fried_egg", ItemCategory.HAT, "계란후라이 모자", 200, Color(0xFFFFFFFF), Color(0xFFFFCA28), ItemGrade.R),
        ShopItem("hat_bunny_ears", ItemCategory.HAT, "토끼 귀 머리띠", 200, Color(0xFFFFFFFF), Color(0xFFFFB3C6), ItemGrade.R),
        ShopItem("hat_ribbon", ItemCategory.HAT, "빅 핑크 리본핀", 300, Color(0xFFFF8FAB), Color(0xFFFFCCD5), ItemGrade.U),
        ShopItem("hat_chef", ItemCategory.HAT, "요리사 모자", 350, Color(0xFFFFFFFF), Color(0xFFE0E0E0), ItemGrade.U),
        ShopItem("hat_strawberry", ItemCategory.HAT, "딸기 니트 비니", 400, Color(0xFFFF6B8B), Color(0xFF81C784), ItemGrade.U),
        ShopItem("hat_witch", ItemCategory.HAT, "마법사 고깔모자", 800, Color(0xFF7E57C2), Color(0xFFFFD54F), ItemGrade.E),
        ShopItem("hat_cat_beret", ItemCategory.HAT, "고양이귀 베레모", 800, Color(0xFFD7B9FF), Color(0xFFFFC8DD), ItemGrade.E),
        ShopItem("hat_angel_halo", ItemCategory.HAT, "천사 링", 1600, Color(0xFFFFE082), Color(0xFFFFFFFF), ItemGrade.L),
        ShopItem("hat_tiara", ItemCategory.HAT, "반짝이 공주 티아라", 1600, Color(0xFFFFD54F), Color(0xFFFF80AB), ItemGrade.L),
        // 캐릭터 특색 모자 5종
        ShopItem("sig_hat_shirokuma", ItemCategory.HAT, "시로쿠마 온천 타월", 800, Color(0xFFFFF8E7), Color(0xFFFFB7C5), ItemGrade.E, SumikkoCharacterId.SHIROKUMA),
        ShopItem("sig_hat_penguin", ItemCategory.HAT, "펭귄? 황금 캇파접시", 1600, Color(0xFFFFE082), Color(0xFF81C784), ItemGrade.L, SumikkoCharacterId.PENGUIN),
        ShopItem("sig_hat_tonkatsu", ItemCategory.HAT, "돈카츠 바삭 크라운", 1600, Color(0xFFF3CA7A), Color(0xFFFF6F61), ItemGrade.L, SumikkoCharacterId.TONKATSU),
        ShopItem("sig_hat_neko", ItemCategory.HAT, "네코 황금 생선핀", 800, Color(0xFFFFD54F), Color(0xFF81D4FA), ItemGrade.E, SumikkoCharacterId.NEKO),
        ShopItem("sig_hat_tokage", ItemCategory.HAT, "토카게 바다 진주왕관", 1600, Color(0xFF81D4FA), Color(0xFFFFF8E1), ItemGrade.L, SumikkoCharacterId.TOKAGE),

        // =====================================================================
        // 2. 표정 (FACE — 공용 12 + 특색 5 = 17종)
        // =====================================================================
        ShopItem("face_blush", ItemCategory.FACE, "볼빨간 수줍음", 100, Color(0xFFFF9EB5), Color(0xFF5D4B3C), ItemGrade.N),
        ShopItem("face_dizzy", ItemCategory.FACE, "빙글빙글 어지럼", 100, Color(0xFF7AC2F0), Color(0xFF5D4B3C), ItemGrade.N),
        ShopItem("face_wink", ItemCategory.FACE, "상큼 윙크", 200, Color(0xFFFFB7C5), Color(0xFF5D4B3C), ItemGrade.R),
        ShopItem("face_glasses", ItemCategory.FACE, "똑똑이 동글안경", 200, Color(0xFFFFD54F), Color(0xFFB3E5FC), ItemGrade.R),
        ShopItem("face_cat_mouth", ItemCategory.FACE, "냥이 >ω< 표정", 300, Color(0xFFFF8FAB), Color(0xFF5D4B3C), ItemGrade.U),
        ShopItem("face_music", ItemCategory.FACE, "음표 신남", 350, Color(0xFF7AC2F0), Color(0xFFFF8A4C), ItemGrade.U),
        ShopItem("face_mustache", ItemCategory.FACE, "신사 콧수염", 400, Color(0xFF5D4B3C), Color(0xFF8D6E63), ItemGrade.U),
        ShopItem("face_star", ItemCategory.FACE, "반짝반짝 별눈", 800, Color(0xFFFFD54F), Color(0xFF5D4B3C), ItemGrade.E),
        ShopItem("face_sleepy", ItemCategory.FACE, "졸린 콧방울", 400, Color(0xFFB3E5FC), Color(0xFFFFFFFF), ItemGrade.U),
        ShopItem("face_heart", ItemCategory.FACE, "하트 뿅뿅", 800, Color(0xFFFF5C8D), Color(0xFFFFB3C6), ItemGrade.E),
        ShopItem("face_teary", ItemCategory.FACE, "초롱초롱 감동눈", 1600, Color(0xFF81D4FA), Color(0xFFFFFFFF), ItemGrade.L),
        ShopItem("face_sunglass", ItemCategory.FACE, "하트 선글라스", 1600, Color(0xFFFF4D79), Color(0xFFFFE082), ItemGrade.L),
        // 캐릭터 특색 표정 5종
        ShopItem("sig_face_shirokuma", ItemCategory.FACE, "시로쿠마 호호 입김", 800, Color(0xFFB3E5FC), Color(0xFFFFB7C5), ItemGrade.E, SumikkoCharacterId.SHIROKUMA),
        ShopItem("sig_face_penguin", ItemCategory.FACE, "펭귄? 물음표 반짝눈", 1600, Color(0xFF81C784), Color(0xFFFFD54F), ItemGrade.L, SumikkoCharacterId.PENGUIN),
        ShopItem("sig_face_tonkatsu", ItemCategory.FACE, "돈카츠 소스 냠냠", 800, Color(0xFF8D6E63), Color(0xFFFF8FAB), ItemGrade.E, SumikkoCharacterId.TONKATSU),
        ShopItem("sig_face_neko", ItemCategory.FACE, "네코 다이아 눈망울", 1600, Color(0xFFFFD54F), Color(0xFFFF80AB), ItemGrade.L, SumikkoCharacterId.NEKO),
        ShopItem("sig_face_tokage", ItemCategory.FACE, "토카게 오로라 별눈", 1600, Color(0xFF80DEEA), Color(0xFFE1BEE7), ItemGrade.L, SumikkoCharacterId.TOKAGE),

        // =====================================================================
        // 3. 원피스 (상+하의, OUTFIT — 공용 12 + 특색 5 = 17종)
        // =====================================================================
        ShopItem("outfit_craft_set", ItemCategory.OUTFIT, "스미코 공방 앞치마세트", 200, Color(0xFFFFF5E1), Color(0xFFC4A07B), ItemGrade.R),
        ShopItem("outfit_hawaiian_dress", ItemCategory.OUTFIT, "스미코섬 하와이안 원피스", 300, Color(0xFF9DE0C6), Color(0xFFFF8FAB), ItemGrade.U),
        ShopItem("outfit_antarctica_parka", ItemCategory.OUTFIT, "남극 탐험 털후드 파카", 400, Color(0xFFFF9A4B), Color(0xFFFFF8E7), ItemGrade.U),
        ShopItem("outfit_seal_suit", ItemCategory.OUTFIT, "아기 물범 잠옷", 400, Color(0xFFF2F2F2), Color(0xFFC5C5C5), ItemGrade.U),
        ShopItem("outfit_orca_suit", ItemCategory.OUTFIT, "아쿠아리움 범고래 잠옷", 800, Color(0xFF5D626B), Color(0xFFFFFFFF), ItemGrade.E),
        ShopItem("outfit_tiger_shark", ItemCategory.OUTFIT, "호랑이 상어 잠옷", 800, Color(0xFFE5B386), Color(0xFFC28252), ItemGrade.E),
        ShopItem("outfit_shark_suit", ItemCategory.OUTFIT, "아쿠아리움 상어 잠옷", 800, Color(0xFFE6EAEE), Color(0xFFB8C4CE), ItemGrade.E),
        ShopItem("outfit_pink_shark", ItemCategory.OUTFIT, "파스텔 핑크 상어 잠옷", 800, Color(0xFFEAD4EC), Color(0xFFFFD54F), ItemGrade.E),
        ShopItem("outfit_crab_suit", ItemCategory.OUTFIT, "핑크 꽃게 코스튬", 1600, Color(0xFFFFD6D6), Color(0xFFFF9A8B), ItemGrade.L),
        ShopItem("outfit_whale_suit", ItemCategory.OUTFIT, "하늘 고래 코스튬", 1600, Color(0xFF8DB9D9), Color(0xFFF5F8FA), ItemGrade.L),
        ShopItem("outfit_princess_dress", ItemCategory.OUTFIT, "핑크 리본 프린세스 원피스", 1600, Color(0xFFFFB7C5), Color(0xFFFFFFFF), ItemGrade.L),
        ShopItem("outfit_aurora_dress", ItemCategory.OUTFIT, "오로라 요정 원피스", 1600, Color(0xFFE1BEE7), Color(0xFFB3E5FC), ItemGrade.L),
        // 캐릭터 특색 원피스 5종 (L 등급 최고급 시그니처!)
        ShopItem("sig_outfit_shirokuma", ItemCategory.OUTFIT, "시로쿠마 눈꽃 여왕 드레스", 1600, Color(0xFFE3F2FD), Color(0xFFFFB7C5), ItemGrade.L, SumikkoCharacterId.SHIROKUMA),
        ShopItem("sig_outfit_penguin", ItemCategory.OUTFIT, "펭귄? 에메랄드 왕자 예복", 1600, Color(0xFFA5D6A7), Color(0xFFFFD54F), ItemGrade.L, SumikkoCharacterId.PENGUIN),
        ShopItem("sig_outfit_tonkatsu", ItemCategory.OUTFIT, "돈카츠 로열 셰프 정장", 1600, Color(0xFFFFF8E1), Color(0xFFFF7043), ItemGrade.L, SumikkoCharacterId.TONKATSU),
        ShopItem("sig_outfit_neko", ItemCategory.OUTFIT, "네코 벨벳 리본 파티드레스", 1600, Color(0xFFFFCDD2), Color(0xFFFFD54F), ItemGrade.L, SumikkoCharacterId.NEKO),
        ShopItem("sig_outfit_tokage", ItemCategory.OUTFIT, "토카게 심해 공주 드레스", 1600, Color(0xFF80DEEA), Color(0xFFE1BEE7), ItemGrade.L, SumikkoCharacterId.TOKAGE),

        // =====================================================================
        // 4. 상의 (TOP — 공용 12 + 특색 5 = 17종)
        // =====================================================================
        ShopItem("top_bear_mtm", ItemCategory.TOP, "옐로우 스트라이프 셔츠", 100, Color(0xFFFFCC66), Color(0xFFFFFFFF), ItemGrade.N),
        ShopItem("top_striped_tee", ItemCategory.TOP, "마린 줄무늬 티", 100, Color(0xFFFFFFFF), Color(0xFF80CBC4), ItemGrade.N),
        ShopItem("top_crop_hoodie", ItemCategory.TOP, "민트 지퍼 점퍼", 200, Color(0xFF8CD2C0), Color(0xFFFFFFFF), ItemGrade.R),
        ShopItem("top_watermelon_tee", ItemCategory.TOP, "수박 티셔츠", 200, Color(0xFFFF6B8B), Color(0xFF66BB6A), ItemGrade.R),
        ShopItem("top_sailor", ItemCategory.TOP, "세일러 카라 티", 300, Color(0xFFFFFFFF), Color(0xFF64B5F6), ItemGrade.U),
        ShopItem("top_dino_hoodie", ItemCategory.TOP, "공룡 후드티", 350, Color(0xFFA5D6A7), Color(0xFFFFF59D), ItemGrade.U),
        ShopItem("top_check_vest", ItemCategory.TOP, "핑크 리본 케이프", 400, Color(0xFFFFC2CE), Color(0xFF8FB8DE), ItemGrade.U),
        ShopItem("top_hanbok_jeogori", ItemCategory.TOP, "파스텔 한복 저고리", 800, Color(0xFFFFCDD2), Color(0xFFFFFFFF), ItemGrade.E),
        ShopItem("top_glitter_cardi", ItemCategory.TOP, "핑크 글리터 가디건", 800, Color(0xFFFF9EBB), Color(0xFFFFF176), ItemGrade.E),
        ShopItem("top_idol_jacket", ItemCategory.TOP, "아이돌 반짝이 자켓", 800, Color(0xFFCE93D8), Color(0xFFFFD54F), ItemGrade.E),
        ShopItem("top_princess_corset", ItemCategory.TOP, "프린세스 리본 탑", 1600, Color(0xFFFF80AB), Color(0xFFFFFFFF), ItemGrade.L),
        ShopItem("top_aurora_blouse", ItemCategory.TOP, "오로라 프릴 블라우스", 1600, Color(0xFFE1BEE7), Color(0xFFB3E5FC), ItemGrade.L),
        // 캐릭터 특색 상의 5종
        ShopItem("sig_top_shirokuma", ItemCategory.TOP, "시로쿠마 보자기 케이프", 800, Color(0xFFFFB5C8), Color(0xFFFFF8E7), ItemGrade.E, SumikkoCharacterId.SHIROKUMA),
        ShopItem("sig_top_penguin", ItemCategory.TOP, "펭귄? 오이 패턴 니트", 800, Color(0xFFC5E1A5), Color(0xFF66BB6A), ItemGrade.E, SumikkoCharacterId.PENGUIN),
        ShopItem("sig_top_tonkatsu", ItemCategory.TOP, "돈카츠 골드 턱시도", 1600, Color(0xFF5D4B3C), Color(0xFFFFD54F), ItemGrade.L, SumikkoCharacterId.TONKATSU),
        ShopItem("sig_top_neko", ItemCategory.TOP, "네코 삼색 레이스 블라우스", 800, Color(0xFFFFF3E0), Color(0xFFD7A86E), ItemGrade.E, SumikkoCharacterId.NEKO),
        ShopItem("sig_top_tokage", ItemCategory.TOP, "토카게 물결 진주 케이프", 1600, Color(0xFF90CAF9), Color(0xFFFFFFFF), ItemGrade.L, SumikkoCharacterId.TOKAGE),

        // =====================================================================
        // 5. 하의 (BOTTOM — 공용 12 + 특색 5 = 17종)
        // =====================================================================
        ShopItem("bottom_ribbon_shorts", ItemCategory.BOTTOM, "카페 스트라이프 앞치마", 100, Color(0xFF9AD0EC), Color(0xFFFFFFFF), ItemGrade.N),
        ShopItem("bottom_polka_skirt", ItemCategory.BOTTOM, "도트 땡땡이 치마", 100, Color(0xFFFFF59D), Color(0xFFFFFFFF), ItemGrade.N),
        ShopItem("bottom_star_leggings", ItemCategory.BOTTOM, "별무늬 치마", 200, Color(0xFFCE93D8), Color(0xFFFFF59D), ItemGrade.R),
        ShopItem("bottom_banana_shorts", ItemCategory.BOTTOM, "바나나 파자마 바지", 200, Color(0xFFFFF176), Color(0xFFFFD54F), ItemGrade.R),
        ShopItem("bottom_denim_overall", ItemCategory.BOTTOM, "공방 브라운 앞치마", 300, Color(0xFFD2B48C), Color(0xFF81C784), ItemGrade.U),
        ShopItem("bottom_carrot_pants", ItemCategory.BOTTOM, "하와이안 풀잎 치마", 350, Color(0xFF8ED1A4), Color(0xFFFF8FAB), ItemGrade.U),
        ShopItem("bottom_check_pleats", ItemCategory.BOTTOM, "하이틴 체크 플리츠", 400, Color(0xFFFF8FAB), Color(0xFFFFFFFF), ItemGrade.U),
        ShopItem("bottom_hanbok_chima", ItemCategory.BOTTOM, "파스텔 한복 치마", 800, Color(0xFFB3E5FC), Color(0xFFFFE082), ItemGrade.E),
        ShopItem("bottom_tutu", ItemCategory.BOTTOM, "하와이안 꽃무늬 치마", 800, Color(0xFFFFF6F8), Color(0xFFFF70A6), ItemGrade.E),
        ShopItem("bottom_mermaid_tail", ItemCategory.BOTTOM, "인어공주 비늘 치마", 800, Color(0xFF80DEEA), Color(0xFFCE93D8), ItemGrade.E),
        ShopItem("bottom_galaxy_skirt", ItemCategory.BOTTOM, "우주 은하수 치마", 1600, Color(0xFF3949AB), Color(0xFFFFF176), ItemGrade.L),
        ShopItem("bottom_aurora_tulle", ItemCategory.BOTTOM, "오로라 샤스커트", 1600, Color(0xFFB2EBF2), Color(0xFFF8BBD0), ItemGrade.L),
        // 캐릭터 특색 하의 5종
        ShopItem("sig_bottom_shirokuma", ItemCategory.BOTTOM, "시로쿠마 눈송이 샤치마", 1600, Color(0xFFE1F5FE), Color(0xFFFFFFFF), ItemGrade.L, SumikkoCharacterId.SHIROKUMA),
        ShopItem("sig_bottom_penguin", ItemCategory.BOTTOM, "펭귄? 연잎 레이스 치마", 800, Color(0xFFA5D6A7), Color(0xFFFFF59D), ItemGrade.E, SumikkoCharacterId.PENGUIN),
        ShopItem("sig_bottom_tonkatsu", ItemCategory.BOTTOM, "돈카츠 양배추 프릴치마", 800, Color(0xFFC8E6C9), Color(0xFFFF8FAB), ItemGrade.E, SumikkoCharacterId.TONKATSU),
        ShopItem("sig_bottom_neko", ItemCategory.BOTTOM, "네코 발바닥 리본 치마", 1600, Color(0xFFFFE4EC), Color(0xFFFF80AB), ItemGrade.L, SumikkoCharacterId.NEKO),
        ShopItem("sig_bottom_tokage", ItemCategory.BOTTOM, "토카게 물방울 요정 치마", 1600, Color(0xFFB3E5FC), Color(0xFF80DEEA), ItemGrade.L, SumikkoCharacterId.TOKAGE),

        // =====================================================================
        // 6. 신발 (SHOES — 공용 12 + 특색 5 = 17종)
        // =====================================================================
        ShopItem("shoes_ugly", ItemCategory.SHOES, "파스텔 어글리 슈즈", 100, Color(0xFFFFFFFF), Color(0xFFB2DFDB), ItemGrade.N),
        ShopItem("shoes_bunny_slipper", ItemCategory.SHOES, "토끼 실내화", 100, Color(0xFFFFFFFF), Color(0xFFFFB3C6), ItemGrade.N),
        ShopItem("shoes_hightop", ItemCategory.SHOES, "핑크 하이탑", 200, Color(0xFFFFA6C1), Color(0xFFFFFFFF), ItemGrade.R),
        ShopItem("shoes_frog_boots", ItemCategory.SHOES, "개구리 장화", 200, Color(0xFF81C784), Color(0xFFFFFFFF), ItemGrade.R),
        ShopItem("shoes_ribbon_sneaker", ItemCategory.SHOES, "리본 볼륨 스니커즈", 300, Color(0xFFFFE4EC), Color(0xFFFF6B9D), ItemGrade.U),
        ShopItem("shoes_ballet", ItemCategory.SHOES, "발레 토슈즈", 350, Color(0xFFFFCDD2), Color(0xFFFF80AB), ItemGrade.U),
        ShopItem("shoes_heart_sandal", ItemCategory.SHOES, "하트 스트랩 샌들", 400, Color(0xFFCE93D8), Color(0xFFFF80AB), ItemGrade.U),
        ShopItem("shoes_roller", ItemCategory.SHOES, "롤러스케이트", 800, Color(0xFFB3E5FC), Color(0xFFFF80AB), ItemGrade.E),
        ShopItem("shoes_fur_boots", ItemCategory.SHOES, "솜사탕 털부츠", 800, Color(0xFFFFE0B2), Color(0xFFFFFFFF), ItemGrade.E),
        ShopItem("shoes_winged", ItemCategory.SHOES, "날개 운동화", 800, Color(0xFFFFE4EC), Color(0xFFFFFFFF), ItemGrade.E),
        ShopItem("shoes_glass_slipper", ItemCategory.SHOES, "신데렐라 유리구두", 1600, Color(0xFFB3E5FC), Color(0xFFFFFFFF), ItemGrade.L),
        ShopItem("shoes_maryjane", ItemCategory.SHOES, "반짝이 메리제인", 1600, Color(0xFFFF5C8D), Color(0xFFFFE082), ItemGrade.L),
        // 캐릭터 특색 신발 5종
        ShopItem("sig_shoes_shirokuma", ItemCategory.SHOES, "시로쿠마 곰발바닥 부츠", 800, Color(0xFFFFFDF7), Color(0xFFFFB7C5), ItemGrade.E, SumikkoCharacterId.SHIROKUMA),
        ShopItem("sig_shoes_penguin", ItemCategory.SHOES, "펭귄? 황금 물갈퀴 슈즈", 800, Color(0xFFFFD54F), Color(0xFF81C784), ItemGrade.E, SumikkoCharacterId.PENGUIN),
        ShopItem("sig_shoes_tonkatsu", ItemCategory.SHOES, "돈카츠 바삭 골드 로퍼", 1600, Color(0xFFE0B472), Color(0xFFFFE082), ItemGrade.L, SumikkoCharacterId.TONKATSU),
        ShopItem("sig_shoes_neko", ItemCategory.SHOES, "네코 젤리 발바닥 구두", 1600, Color(0xFFFFCDD2), Color(0xFFFF80AB), ItemGrade.L, SumikkoCharacterId.NEKO),
        ShopItem("sig_shoes_tokage", ItemCategory.SHOES, "토카게 반짝이 물결 구두", 1600, Color(0xFF81D4FA), Color(0xFFE1BEE7), ItemGrade.L, SumikkoCharacterId.TOKAGE),

        // =====================================================================
        // 7. 악세서리 (ACCESSORY — 공용 12 + 특색 5 = 17종)
        // =====================================================================
        ShopItem("acc_pearl_necklace", ItemCategory.ACCESSORY, "진주 목걸이", 100, Color(0xFFFFFBF2), Color(0xFFE0D4C8), ItemGrade.N),
        ShopItem("acc_green_onion", ItemCategory.ACCESSORY, "대파 다발", 100, Color(0xFF66BB6A), Color(0xFFF5F5F5), ItemGrade.N),
        ShopItem("acc_heart_bag", ItemCategory.ACCESSORY, "하트 숄더백", 200, Color(0xFFFF80AB), Color(0xFFFFD54F), ItemGrade.R),
        ShopItem("acc_icecream", ItemCategory.ACCESSORY, "딸기 아이스크림", 200, Color(0xFFFFB3C6), Color(0xFFE0B07B), ItemGrade.R),
        ShopItem("acc_keyring_backpack", ItemCategory.ACCESSORY, "인형 키링 미니백팩", 300, Color(0xFFB3E5FC), Color(0xFFFFB7C5), ItemGrade.U),
        ShopItem("acc_rainbow_aura", ItemCategory.ACCESSORY, "무지개 구름 오라", 350, Color(0xFFFFB3C6), Color(0xFF81D4FA), ItemGrade.U),
        ShopItem("acc_pink_headphone", ItemCategory.ACCESSORY, "파스텔 핑크 헤드폰", 400, Color(0xFFFF9EB5), Color(0xFFFFFFFF), ItemGrade.U),
        ShopItem("acc_watermelon_tube", ItemCategory.ACCESSORY, "수박 튜브", 800, Color(0xFF66BB6A), Color(0xFFFF6B8B), ItemGrade.E),
        ShopItem("acc_rubber_duck", ItemCategory.ACCESSORY, "고무오리 친구", 800, Color(0xFFFFEB3B), Color(0xFFFF9800), ItemGrade.E),
        ShopItem("acc_star_wand", ItemCategory.ACCESSORY, "별 요술봉", 800, Color(0xFFFFD54F), Color(0xFFFF80AB), ItemGrade.E),
        ShopItem("acc_royal_cape", ItemCategory.ACCESSORY, "로열 프린세스 망토", 1600, Color(0xFFFF70A6), Color(0xFFFFF8E1), ItemGrade.L),
        ShopItem("acc_aurora_wings", ItemCategory.ACCESSORY, "오로라 나비 날개", 1600, Color(0xFFE1BEE7), Color(0xFF81D4FA), ItemGrade.L),
        // 캐릭터 특색 악세서리 5종
        ShopItem("sig_acc_shirokuma", ItemCategory.ACCESSORY, "시로쿠마 후로시키 보따리", 1600, Color(0xFFFFB5C8), Color(0xFFFFF8E7), ItemGrade.L, SumikkoCharacterId.SHIROKUMA),
        ShopItem("sig_acc_penguin", ItemCategory.ACCESSORY, "펭귄? 황금 오이 스틱", 800, Color(0xFF66BB6A), Color(0xFFFFE082), ItemGrade.E, SumikkoCharacterId.PENGUIN),
        ShopItem("sig_acc_tonkatsu", ItemCategory.ACCESSORY, "돈카츠 특제 소스병", 800, Color(0xFF8D6E63), Color(0xFFFF5252), ItemGrade.E, SumikkoCharacterId.TONKATSU),
        ShopItem("sig_acc_neko", ItemCategory.ACCESSORY, "네코 고양이 캔 가방", 1600, Color(0xFFFFCDD2), Color(0xFFFFD54F), ItemGrade.L, SumikkoCharacterId.NEKO),
        ShopItem("sig_acc_tokage", ItemCategory.ACCESSORY, "토카게 엄마 공룡 인형", 1600, Color(0xFF81D4FA), Color(0xFFFFF8E1), ItemGrade.L, SumikkoCharacterId.TOKAGE)
    )

    fun characterById(id: SumikkoCharacterId): SumikkoCharacter =
        characters.first { it.id == id }

    fun itemById(id: String?): ShopItem? =
        if (id == null) null else items.firstOrNull { it.id == id }

    fun itemsByCategory(category: ItemCategory): List<ShopItem> =
        items.filter { it.category == category }

    /**
     * 특정 캐릭터의 상점에 표시할 카테고리별 아이템 목록:
     * 1) 해당 캐릭터의 시그니처 특색 아이템을 최상단에 배치
     * 2) 나머지는 등급(N -> R -> U -> E -> L) 및 가격 오름차순 정렬
     */
    fun itemsForCharacterShop(category: ItemCategory, characterId: SumikkoCharacterId): List<ShopItem> {
        return items
            .filter { it.category == category }
            .sortedWith(
                compareByDescending<ShopItem> { it.signatureCharacterId == characterId }
                    .thenBy { it.grade.ordinal }
                    .thenBy { it.price }
            )
    }
}
