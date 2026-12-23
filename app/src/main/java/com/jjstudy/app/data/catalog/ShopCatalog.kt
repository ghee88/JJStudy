package com.jjstudy.app.data.catalog

import androidx.compose.ui.graphics.Color
import com.jjstudy.app.domain.model.ItemCategory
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
     * 초등학생 여아 선호 트렌드 반영 6개 카테고리 × 6종 = 36종 아이템 (10 ~ 100 코인)
     */
    val items: List<ShopItem> = listOf(
        // 1. 모자 (HAT — 12종)
        ShopItem("hat_ballcap", ItemCategory.HAT, "파스텔 볼캡", 10, Color(0xFFB5E2FA), Color(0xFFFFFFFF), "기본"),
        ShopItem("hat_sprout", ItemCategory.HAT, "새싹 핀", 15, Color(0xFF81C784), Color(0xFF4CAF50), "귀여움"),
        ShopItem("hat_bucket", ItemCategory.HAT, "크림 버킷햇", 20, Color(0xFFF6E7CB), Color(0xFFD4B483), "기본"),
        ShopItem("hat_fried_egg", ItemCategory.HAT, "계란후라이 모자", 25, Color(0xFFFFFFFF), Color(0xFFFFCA28), "웃김"),
        ShopItem("hat_bunny_ears", ItemCategory.HAT, "토끼 귀 머리띠", 35, Color(0xFFFFFFFF), Color(0xFFFFB3C6), "귀여움"),
        ShopItem("hat_ribbon", ItemCategory.HAT, "빅 핑크 리본핀", 40, Color(0xFFFF8FAB), Color(0xFFFFCCD5), "인기"),
        ShopItem("hat_chef", ItemCategory.HAT, "요리사 모자", 55, Color(0xFFFFFFFF), Color(0xFFE0E0E0), "특이함"),
        ShopItem("hat_strawberry", ItemCategory.HAT, "딸기 니트 비니", 60, Color(0xFFFF6B8B), Color(0xFF81C784), "인기"),
        ShopItem("hat_witch", ItemCategory.HAT, "마법사 고깔모자", 75, Color(0xFF7E57C2), Color(0xFFFFD54F), "특이함"),
        ShopItem("hat_cat_beret", ItemCategory.HAT, "고양이귀 베레모", 80, Color(0xFFD7B9FF), Color(0xFFFFC8DD), "프리미엄"),
        ShopItem("hat_angel_halo", ItemCategory.HAT, "천사 링", 90, Color(0xFFFFE082), Color(0xFFFFFFFF), "이쁨"),
        ShopItem("hat_tiara", ItemCategory.HAT, "반짝이 공주 티아라", 100, Color(0xFFFFD54F), Color(0xFFFF80AB), "프리미엄"),

        // 2. 표정 (FACE — 12종)
        ShopItem("face_blush", ItemCategory.FACE, "볼빨간 수줍음", 10, Color(0xFFFF9EB5), Color(0xFF5D4B3C), "기본"),
        ShopItem("face_dizzy", ItemCategory.FACE, "빙글빙글 어지럼", 15, Color(0xFF7AC2F0), Color(0xFF5D4B3C), "웃김"),
        ShopItem("face_wink", ItemCategory.FACE, "상큼 윙크", 20, Color(0xFFFFB7C5), Color(0xFF5D4B3C), "기본"),
        ShopItem("face_glasses", ItemCategory.FACE, "똑똑이 동글안경", 25, Color(0xFFFFD54F), Color(0xFFB3E5FC), "귀여움"),
        ShopItem("face_cat_mouth", ItemCategory.FACE, "냥이 >ω< 표정", 35, Color(0xFFFF8FAB), Color(0xFF5D4B3C), "귀여움"),
        ShopItem("face_music", ItemCategory.FACE, "음표 신남", 40, Color(0xFF7AC2F0), Color(0xFFFF8A4C), "인기"),
        ShopItem("face_mustache", ItemCategory.FACE, "신사 콧수염", 55, Color(0xFF5D4B3C), Color(0xFF8D6E63), "웃김"),
        ShopItem("face_star", ItemCategory.FACE, "반짝반짝 별눈", 60, Color(0xFFFFD54F), Color(0xFF5D4B3C), "인기"),
        ShopItem("face_sleepy", ItemCategory.FACE, "졸린 콧방울", 70, Color(0xFFB3E5FC), Color(0xFFFFFFFF), "웃김"),
        ShopItem("face_heart", ItemCategory.FACE, "하트 뿅뿅", 80, Color(0xFFFF5C8D), Color(0xFFFFB3C6), "프리미엄"),
        ShopItem("face_teary", ItemCategory.FACE, "초롱초롱 감동눈", 90, Color(0xFF81D4FA), Color(0xFFFFFFFF), "이쁨"),
        ShopItem("face_sunglass", ItemCategory.FACE, "하트 선글라스", 100, Color(0xFFFF4D79), Color(0xFFFFE082), "프리미엄"),

        // 3. 원피스 (상+하의, OUTFIT — 레퍼런스 벤치마킹 12종!)
        ShopItem("outfit_craft_set", ItemCategory.OUTFIT, "스미코 공방 앞치마세트", 35, Color(0xFFFFF5E1), Color(0xFFC4A07B), "귀여움"),
        ShopItem("outfit_hawaiian_dress", ItemCategory.OUTFIT, "스미코섬 하와이안 원피스", 45, Color(0xFF9DE0C6), Color(0xFFFF8FAB), "이쁨"),
        ShopItem("outfit_antarctica_parka", ItemCategory.OUTFIT, "남극 탐험 털후드 파카", 60, Color(0xFFFF9A4B), Color(0xFFFFF8E7), "인기"),
        ShopItem("outfit_seal_suit", ItemCategory.OUTFIT, "아기 물범 잠옷", 65, Color(0xFFF2F2F2), Color(0xFFC5C5C5), "귀여움"),
        ShopItem("outfit_orca_suit", ItemCategory.OUTFIT, "아쿠아리움 범고래 잠옷", 75, Color(0xFF5D626B), Color(0xFFFFFFFF), "특이함"),
        ShopItem("outfit_tiger_shark", ItemCategory.OUTFIT, "호랑이 상어 잠옷", 75, Color(0xFFE5B386), Color(0xFFC28252), "특이함"),
        ShopItem("outfit_shark_suit", ItemCategory.OUTFIT, "아쿠아리움 상어 잠옷", 80, Color(0xFFE6EAEE), Color(0xFFB8C4CE), "인기"),
        ShopItem("outfit_pink_shark", ItemCategory.OUTFIT, "파스텔 핑크 상어 잠옷", 85, Color(0xFFEAD4EC), Color(0xFFFFD54F), "인기"),
        ShopItem("outfit_crab_suit", ItemCategory.OUTFIT, "핑크 꽃게 코스튬", 90, Color(0xFFFFD6D6), Color(0xFFFF9A8B), "웃김"),
        ShopItem("outfit_whale_suit", ItemCategory.OUTFIT, "하늘 고래 코스튬", 95, Color(0xFF8DB9D9), Color(0xFFF5F8FA), "특이함"),
        ShopItem("outfit_princess_dress", ItemCategory.OUTFIT, "핑크 리본 프린세스 원피스", 100, Color(0xFFFFB7C5), Color(0xFFFFFFFF), "프리미엄"),
        ShopItem("outfit_aurora_dress", ItemCategory.OUTFIT, "오로라 요정 원피스", 100, Color(0xFFE1BEE7), Color(0xFFB3E5FC), "프리미엄"),

        // 4. 상의 (TOP — 12종, 스미코 타운 케이프/점퍼/셔츠 스타일 반영)
        ShopItem("top_bear_mtm", ItemCategory.TOP, "옐로우 스트라이프 셔츠", 10, Color(0xFFFFCC66), Color(0xFFFFFFFF), "기본"),
        ShopItem("top_striped_tee", ItemCategory.TOP, "마린 줄무늬 티", 15, Color(0xFFFFFFFF), Color(0xFF80CBC4), "귀여움"),
        ShopItem("top_crop_hoodie", ItemCategory.TOP, "민트 지퍼 점퍼", 20, Color(0xFF8CD2C0), Color(0xFFFFFFFF), "기본"),
        ShopItem("top_watermelon_tee", ItemCategory.TOP, "수박 티셔츠", 25, Color(0xFFFF6B8B), Color(0xFF66BB6A), "웃김"),
        ShopItem("top_sailor", ItemCategory.TOP, "세일러 카라 티", 40, Color(0xFFFFFFFF), Color(0xFF64B5F6), "인기"),
        ShopItem("top_dino_hoodie", ItemCategory.TOP, "공룡 후드티", 45, Color(0xFFA5D6A7), Color(0xFFFFF59D), "특이함"),
        ShopItem("top_check_vest", ItemCategory.TOP, "핑크 리본 케이프", 60, Color(0xFFFFC2CE), Color(0xFF8FB8DE), "인기"),
        ShopItem("top_hanbok_jeogori", ItemCategory.TOP, "파스텔 한복 저고리", 65, Color(0xFFFFCDD2), Color(0xFFFFFFFF), "특이함"),
        ShopItem("top_glitter_cardi", ItemCategory.TOP, "핑크 글리터 가디건", 80, Color(0xFFFF9EBB), Color(0xFFFFF176), "프리미엄"),
        ShopItem("top_idol_jacket", ItemCategory.TOP, "아이돌 반짝이 자켓", 85, Color(0xFFCE93D8), Color(0xFFFFD54F), "이쁨"),
        ShopItem("top_princess_corset", ItemCategory.TOP, "프린세스 리본 탑", 95, Color(0xFFFF80AB), Color(0xFFFFFFFF), "이쁨"),
        ShopItem("top_aurora_blouse", ItemCategory.TOP, "오로라 프릴 블라우스", 100, Color(0xFFE1BEE7), Color(0xFFB3E5FC), "프리미엄"),

        // 5. 하의 (BOTTOM — 12종, 스미코 섬 하와이안 치마 & 타운 앞치마 반영)
        ShopItem("bottom_ribbon_shorts", ItemCategory.BOTTOM, "카페 스트라이프 앞치마", 10, Color(0xFF9AD0EC), Color(0xFFFFFFFF), "기본"),
        ShopItem("bottom_polka_skirt", ItemCategory.BOTTOM, "도트 땡땡이 치마", 15, Color(0xFFFFF59D), Color(0xFFFFFFFF), "귀여움"),
        ShopItem("bottom_star_leggings", ItemCategory.BOTTOM, "별무늬 치마", 20, Color(0xFFCE93D8), Color(0xFFFFF59D), "기본"),
        ShopItem("bottom_banana_shorts", ItemCategory.BOTTOM, "바나나 파자마 바지", 25, Color(0xFFFFF176), Color(0xFFFFD54F), "웃김"),
        ShopItem("bottom_denim_overall", ItemCategory.BOTTOM, "공방 브라운 앞치마", 40, Color(0xFFD2B48C), Color(0xFF81C784), "인기"),
        ShopItem("bottom_carrot_pants", ItemCategory.BOTTOM, "하와이안 풀잎 치마", 45, Color(0xFF8ED1A4), Color(0xFFFF8FAB), "귀여움"),
        ShopItem("bottom_check_pleats", ItemCategory.BOTTOM, "하이틴 체크 플리츠", 60, Color(0xFFFF8FAB), Color(0xFFFFFFFF), "인기"),
        ShopItem("bottom_hanbok_chima", ItemCategory.BOTTOM, "파스텔 한복 치마", 65, Color(0xFFB3E5FC), Color(0xFFFFE082), "특이함"),
        ShopItem("bottom_tutu", ItemCategory.BOTTOM, "하와이안 꽃무늬 치마", 80, Color(0xFFFFF6F8), Color(0xFFFF70A6), "인기"),
        ShopItem("bottom_mermaid_tail", ItemCategory.BOTTOM, "인어공주 비늘 치마", 85, Color(0xFF80DEEA), Color(0xFFCE93D8), "특이함"),
        ShopItem("bottom_galaxy_skirt", ItemCategory.BOTTOM, "우주 은하수 치마", 95, Color(0xFF3949AB), Color(0xFFFFF176), "이쁨"),
        ShopItem("bottom_aurora_tulle", ItemCategory.BOTTOM, "오로라 샤스커트", 100, Color(0xFFB2EBF2), Color(0xFFF8BBD0), "프리미엄"),

        // 5. 신발 (SHOES — 12종)
        ShopItem("shoes_ugly", ItemCategory.SHOES, "파스텔 어글리 슈즈", 10, Color(0xFFFFFFFF), Color(0xFFB2DFDB), "기본"),
        ShopItem("shoes_bunny_slipper", ItemCategory.SHOES, "토끼 실내화", 15, Color(0xFFFFFFFF), Color(0xFFFFB3C6), "귀여움"),
        ShopItem("shoes_hightop", ItemCategory.SHOES, "핑크 하이탑", 20, Color(0xFFFFA6C1), Color(0xFFFFFFFF), "기본"),
        ShopItem("shoes_frog_boots", ItemCategory.SHOES, "개구리 장화", 25, Color(0xFF81C784), Color(0xFFFFFFFF), "웃김"),
        ShopItem("shoes_ribbon_sneaker", ItemCategory.SHOES, "리본 볼륨 스니커즈", 40, Color(0xFFFFE4EC), Color(0xFFFF6B9D), "인기"),
        ShopItem("shoes_ballet", ItemCategory.SHOES, "발레 토슈즈", 45, Color(0xFFFFCDD2), Color(0xFFFF80AB), "이쁨"),
        ShopItem("shoes_heart_sandal", ItemCategory.SHOES, "하트 스트랩 샌들", 60, Color(0xFFCE93D8), Color(0xFFFF80AB), "인기"),
        ShopItem("shoes_roller", ItemCategory.SHOES, "롤러스케이트", 65, Color(0xFFB3E5FC), Color(0xFFFF80AB), "특이함"),
        ShopItem("shoes_fur_boots", ItemCategory.SHOES, "솜사탕 털부츠", 80, Color(0xFFFFE0B2), Color(0xFFFFFFFF), "프리미엄"),
        ShopItem("shoes_winged", ItemCategory.SHOES, "날개 운동화", 85, Color(0xFFFFE4EC), Color(0xFFFFFFFF), "특이함"),
        ShopItem("shoes_glass_slipper", ItemCategory.SHOES, "신데렐라 유리구두", 95, Color(0xFFB3E5FC), Color(0xFFFFFFFF), "이쁨"),
        ShopItem("shoes_maryjane", ItemCategory.SHOES, "반짝이 메리제인", 100, Color(0xFFFF5C8D), Color(0xFFFFE082), "프리미엄"),

        // 6. 악세서리 (ACCESSORY — 이쁜/귀여운/특이한/웃긴 12종)
        ShopItem("acc_pearl_necklace", ItemCategory.ACCESSORY, "진주 목걸이", 10, Color(0xFFFFFBF2), Color(0xFFE0D4C8), "기본"),
        ShopItem("acc_green_onion", ItemCategory.ACCESSORY, "대파 다발", 15, Color(0xFF66BB6A), Color(0xFFF5F5F5), "웃김"),
        ShopItem("acc_heart_bag", ItemCategory.ACCESSORY, "하트 숄더백", 20, Color(0xFFFF80AB), Color(0xFFFFD54F), "기본"),
        ShopItem("acc_icecream", ItemCategory.ACCESSORY, "딸기 아이스크림", 30, Color(0xFFFFB3C6), Color(0xFFE0B07B), "귀여움"),
        ShopItem("acc_keyring_backpack", ItemCategory.ACCESSORY, "인형 키링 미니백팩", 40, Color(0xFFB3E5FC), Color(0xFFFFB7C5), "인기"),
        ShopItem("acc_rainbow_aura", ItemCategory.ACCESSORY, "무지개 구름 오라", 50, Color(0xFFFFB3C6), Color(0xFF81D4FA), "특이함"),
        ShopItem("acc_pink_headphone", ItemCategory.ACCESSORY, "파스텔 핑크 헤드폰", 60, Color(0xFFFF9EB5), Color(0xFFFFFFFF), "인기"),
        ShopItem("acc_watermelon_tube", ItemCategory.ACCESSORY, "수박 튜브", 65, Color(0xFF66BB6A), Color(0xFFFF6B8B), "특이함"),
        ShopItem("acc_rubber_duck", ItemCategory.ACCESSORY, "고무오리 친구", 75, Color(0xFFFFEB3B), Color(0xFFFF9800), "웃김"),
        ShopItem("acc_star_wand", ItemCategory.ACCESSORY, "별 요술봉", 80, Color(0xFFFFD54F), Color(0xFFFF80AB), "프리미엄"),
        ShopItem("acc_royal_cape", ItemCategory.ACCESSORY, "로열 프린세스 망토", 95, Color(0xFFFF70A6), Color(0xFFFFF8E1), "프리미엄"),
        ShopItem("acc_aurora_wings", ItemCategory.ACCESSORY, "오로라 나비 날개", 100, Color(0xFFE1BEE7), Color(0xFF81D4FA), "프리미엄")
    )

    fun characterById(id: SumikkoCharacterId): SumikkoCharacter =
        characters.first { it.id == id }

    fun itemById(id: String?): ShopItem? =
        if (id == null) null else items.firstOrNull { it.id == id }

    fun itemsByCategory(category: ItemCategory): List<ShopItem> =
        items.filter { it.category == category }
}
