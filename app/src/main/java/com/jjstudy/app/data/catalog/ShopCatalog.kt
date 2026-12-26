package com.jjstudy.app.data.catalog

import androidx.compose.ui.graphics.Color
import com.jjstudy.app.domain.model.CharacterSeries
import com.jjstudy.app.domain.model.ItemCategory
import com.jjstudy.app.domain.model.ItemGrade
import com.jjstudy.app.domain.model.ShopItem
import com.jjstudy.app.domain.model.SumikkoCharacter
import com.jjstudy.app.domain.model.SumikkoCharacterId

object ShopCatalog {

    val characters: List<SumikkoCharacter> = listOf(
        SumikkoCharacter(SumikkoCharacterId.SHIROKUMA, "시로쿠마", "추위를 타는 포근한 백곰", Color(0xFFFFFDF7), Color(0xFFFFB7C5), Color(0xFFFFEEF2)),
        SumikkoCharacter(SumikkoCharacterId.PENGUIN, "펭귄?", "오이를 좋아하는 연두 펭귄", Color(0xFFD5EBB5), Color(0xFFFFD54F), Color(0xFFECF8DD)),
        SumikkoCharacter(SumikkoCharacterId.TONKATSU, "돈카츠", "바삭바삭 귀여운 돈가스", Color(0xFFE0B472), Color(0xFFFF9EB5), Color(0xFFFFF2DF)),
        SumikkoCharacter(SumikkoCharacterId.NEKO, "네코", "수줍음 많은 삼색 고양이", Color(0xFFFFF4DC), Color(0xFFC89B6E), Color(0xFFFFF7E6)),
        SumikkoCharacter(SumikkoCharacterId.TOKAGE, "토카게", "도마뱀인 척하는 하늘 공룡", Color(0xFFAEE2F8), Color(0xFF6BBCE6), Color(0xFFE3F5FF)),
        // 서브 캐릭터 (미니코 11종)
        SumikkoCharacter(SumikkoCharacterId.EBIFURAI, "에비후라이노싯뽀", "돈카츠의 단짝 새우튀김 꼬리", Color(0xFFF3CA7A), Color(0xFFFF6F61), Color(0xFFFFF3E0), true),
        SumikkoCharacter(SumikkoCharacterId.TAPIOCA, "타피오카", "쫀득하고 엉뚱한 핑크 펄", Color(0xFFFFC8DD), Color(0xFFFF8FAB), Color(0xFFFFEEF4), true),
        SumikkoCharacter(SumikkoCharacterId.FUROSHIKI, "후로시키", "시로쿠마의 따뜻한 핑크 보자기", Color(0xFFFFB5C8), Color(0xFFFFF8E7), Color(0xFFFFEBF0), true),
        SumikkoCharacter(SumikkoCharacterId.ZASSO, "잣소", "꽃다발을 꿈꾸는 긍정 새싹", Color(0xFFA5D68A), Color(0xFF6BB85A), Color(0xFFEDF8E6), true),
        SumikkoCharacter(SumikkoCharacterId.HOKORI, "호코리", "방 구석의 몽글몽글 먼지 친구", Color(0xFFD8D6DC), Color(0xFFB5B2BC), Color(0xFFF3F2F5), true),
        SumikkoCharacter(SumikkoCharacterId.OBAKE, "오바케", "청소를 좋아하는 꼬마 유령", Color(0xFFFCFCFF), Color(0xFFC5CAE9), Color(0xFFF0F2FA), true),
        SumikkoCharacter(SumikkoCharacterId.NISETSUMURI, "니세츠무리", "껍데기를 멘 귀여운 민달팽이", Color(0xFFC8E9F0), Color(0xFFE0A98C), Color(0xFFEAF7FA), true),
        SumikkoCharacter(SumikkoCharacterId.SUZUME, "스즈메", "돈카츠 튀김옷을 좋아하는 참새", Color(0xFFD2A679), Color(0xFFFFF6EA), Color(0xFFFAF0E4), true),
        SumikkoCharacter(SumikkoCharacterId.YAMA, "야마", "후지산을 동경하는 작은 산", Color(0xFF9AC7E8), Color(0xFFFFFFFF), Color(0xFFE8F4FC), true),
        SumikkoCharacter(SumikkoCharacterId.AJIFURAI, "아지후라이노싯뽀", "바삭한 전갱이 튀김 꼬리", Color(0xFFE5B96F), Color(0xFFD9824C), Color(0xFFFFF1DC), true),
        SumikkoCharacter(SumikkoCharacterId.MOGURA, "모구라", "빨간 장화가 멋진 두더지", Color(0xFF9E948C), Color(0xFFE56B6F), Color(0xFFF2EEEB), true),
        // ==================== 치이카와 8종 ====================
        SumikkoCharacter(SumikkoCharacterId.CHIIKAWA, "치이카와", "작고 다정한 용기 있는 친구", Color(0xFFFFFEFC), Color(0xFFFFB3C6), Color(0xFFFFEEF4), false, CharacterSeries.CHIIKAWA),
        SumikkoCharacter(SumikkoCharacterId.HACHIWARE, "하치와레", "파란 팔자무늬 다정한 고양이", Color(0xFFFFFEFC), Color(0xFF68B7F5), Color(0xFFE8F5FF), false, CharacterSeries.CHIIKAWA),
        SumikkoCharacter(SumikkoCharacterId.USAGI, "우사기", "야하~! 에너지 넘치는 토끼", Color(0xFFFFF1B8), Color(0xFFFFB7C5), Color(0xFFFFF9E0), false, CharacterSeries.CHIIKAWA),
        SumikkoCharacter(SumikkoCharacterId.MOMONGA, "모몽가", "귀여워해 줘! 복슬 하늘다람쥐", Color(0xFFFFFEFC), Color(0xFF9ED5F8), Color(0xFFEDF7FF), true, CharacterSeries.CHIIKAWA),
        SumikkoCharacter(SumikkoCharacterId.KURIMANJU, "쿠리만쥬", "하~ 다정한 밤만쥬 선배", Color(0xFFFFF5E1), Color(0xFFA86F44), Color(0xFFFFF3E4), true, CharacterSeries.CHIIKAWA),
        SumikkoCharacter(SumikkoCharacterId.RAKKO, "랏코", "토벌 1위! 디저트 사랑 해달", Color(0xFFEBD9C5), Color(0xFFC29B76), Color(0xFFF8F1E7), true, CharacterSeries.CHIIKAWA),
        SumikkoCharacter(SumikkoCharacterId.SHISA, "시사", "라멘 가게 열정 모범생 시사", Color(0xFFFFE4B5), Color(0xFFFFA959), Color(0xFFFFF3DE), true, CharacterSeries.CHIIKAWA),
        SumikkoCharacter(SumikkoCharacterId.KANI, "카니(고오마)", "게 머리띠를 쓴 섬세한 친구", Color(0xFFFFDDE6), Color(0xFFFF6F61), Color(0xFFFFEEF2), true, CharacterSeries.CHIIKAWA)
    )

    /**
     * 각 캐릭터의 시그니처 테마 패밀리 매핑 (스미코 5테마 + 치이카와 5테마)
     */
    fun signatureThemeOf(characterId: SumikkoCharacterId): SumikkoCharacterId = when (characterId) {
        SumikkoCharacterId.SHIROKUMA, SumikkoCharacterId.FUROSHIKI, SumikkoCharacterId.YAMA -> SumikkoCharacterId.SHIROKUMA
        SumikkoCharacterId.PENGUIN, SumikkoCharacterId.ZASSO, SumikkoCharacterId.HOKORI -> SumikkoCharacterId.PENGUIN
        SumikkoCharacterId.TONKATSU, SumikkoCharacterId.EBIFURAI, SumikkoCharacterId.AJIFURAI, SumikkoCharacterId.SUZUME -> SumikkoCharacterId.TONKATSU
        SumikkoCharacterId.NEKO, SumikkoCharacterId.TAPIOCA, SumikkoCharacterId.OBAKE -> SumikkoCharacterId.NEKO
        SumikkoCharacterId.TOKAGE, SumikkoCharacterId.NISETSUMURI, SumikkoCharacterId.MOGURA -> SumikkoCharacterId.TOKAGE
        // 치이카와 5개 테마 패밀리
        SumikkoCharacterId.CHIIKAWA, SumikkoCharacterId.KANI -> SumikkoCharacterId.CHIIKAWA
        SumikkoCharacterId.HACHIWARE -> SumikkoCharacterId.HACHIWARE
        SumikkoCharacterId.USAGI -> SumikkoCharacterId.USAGI
        SumikkoCharacterId.MOMONGA, SumikkoCharacterId.KURIMANJU -> SumikkoCharacterId.MOMONGA
        SumikkoCharacterId.RAKKO, SumikkoCharacterId.SHISA -> SumikkoCharacterId.RAKKO
    }

    private val generalItems: List<ShopItem> = listOf(
        // 1. 공용 모자 (12종)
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

        // 2. 공용 표정 (12종)
        ShopItem("face_blush", ItemCategory.FACE, "볼빨간 수줍음", 100, Color(0xFFFF9EB5), Color(0xFF5D4B3C), ItemGrade.N),
        ShopItem("face_dizzy", ItemCategory.FACE, "빙글빙글 어지럼", 100, Color(0xFF7AC2F0), Color(0xFF5D4B3C), ItemGrade.N),
        ShopItem("face_wink", ItemCategory.FACE, "상큼 윙크", 200, Color(0xFFFFB7C5), Color(0xFF5D4B3C), ItemGrade.R),
        ShopItem("face_glasses", ItemCategory.FACE, "똑똑이 동글안경", 200, Color(0xFFFFD54F), Color(0xFFB3E5FC), ItemGrade.R),
        ShopItem("face_cat_mouth", ItemCategory.FACE, "냥이 >ω< 표정", 300, Color(0xFFFF8FAB), Color(0xFF5D4B3C), ItemGrade.U),
        ShopItem("face_music", ItemCategory.FACE, "음표 신남", 350, Color(0xFF7AC2F0), Color(0xFFFF8A4C), ItemGrade.U),
        ShopItem("face_mustache", ItemCategory.FACE, "신사 콧수염", 400, Color(0xFF5D4B3C), Color(0xFF8D6E63), ItemGrade.U),
        ShopItem("face_sleepy", ItemCategory.FACE, "졸린 콧방울", 400, Color(0xFFB3E5FC), Color(0xFFFFFFFF), ItemGrade.U),
        ShopItem("face_star", ItemCategory.FACE, "반짝반짝 별눈", 800, Color(0xFFFFD54F), Color(0xFF5D4B3C), ItemGrade.E),
        ShopItem("face_heart", ItemCategory.FACE, "하트 뿅뿅", 800, Color(0xFFFF5C8D), Color(0xFFFFB3C6), ItemGrade.E),
        ShopItem("face_teary", ItemCategory.FACE, "초롱초롱 감동눈", 1600, Color(0xFF81D4FA), Color(0xFFFFFFFF), ItemGrade.L),
        ShopItem("face_sunglass", ItemCategory.FACE, "하트 선글라스", 1600, Color(0xFFFF4D79), Color(0xFFFFE082), ItemGrade.L),

        // 3. 공용 원피스 (12종)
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

        // 4. 공용 상의 (12종)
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

        // 5. 공용 하의 (12종)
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

        // 6. 공용 신발 (12종)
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

        // 7. 공용 악세서리 (12종)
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
        ShopItem("acc_aurora_wings", ItemCategory.ACCESSORY, "오로라 나비 날개", 1600, Color(0xFFE1BEE7), Color(0xFF81D4FA), ItemGrade.L)
    )

    /**
     * 캐릭터 테마별 전용 특색 아이템 (5개 테마 × 7개 카테고리 × 각 5종 = 175종!)
     * 각 캐릭터의 상점에 들어가면 해당 캐릭터 테마만의 전용 5종이 최상단에 표시됩니다.
     */
    private val signatureItems: List<ShopItem> = buildList {
        data class SigDef(val suffix: String, val name: String, val grade: ItemGrade, val price: Int, val c1: Color, val c2: Color)

        fun addFamily(owner: SumikkoCharacterId, category: ItemCategory, defs: List<SigDef>) {
            defs.forEach { d ->
                add(
                    ShopItem(
                        id = "sig_${category.id}_${owner.id}_${d.suffix}",
                        category = category,
                        name = d.name,
                        price = d.price,
                        primaryColor = d.c1,
                        secondaryColor = d.c2,
                        grade = d.grade,
                        signatureCharacterId = owner
                    )
                )
            }
        }

        // ==================== 1. 시로쿠마 전용 (북극·온천·보자기·찻잔·눈꽃) ====================
        addFamily(SumikkoCharacterId.SHIROKUMA, ItemCategory.HAT, listOf(
            SigDef("1", "온천 접은 타월", ItemGrade.R, 200, Color(0xFFFFF8E7), Color(0xFFFFB7C5)),
            SigDef("2", "따뜻한 찻잔 모자", ItemGrade.U, 350, Color(0xFFFFE4EC), Color(0xFF81C784)),
            SigDef("3", "후로시키 도트 리본", ItemGrade.E, 800, Color(0xFFFFB5C8), Color(0xFFFFF8E7)),
            SigDef("4", "북극 솜방울 털모자", ItemGrade.E, 800, Color(0xFFE3F2FD), Color(0xFFFFFFFF)),
            SigDef("5", "눈꽃 여왕 다이아관", ItemGrade.L, 1600, Color(0xFFB3E5FC), Color(0xFFFFFFFF))
        ))
        addFamily(SumikkoCharacterId.SHIROKUMA, ItemCategory.FACE, listOf(
            SigDef("1", "포근 발그레 볼", ItemGrade.R, 200, Color(0xFFFFB7C5), Color(0xFF5D4B3C)),
            SigDef("2", "호호 하얀 입김", ItemGrade.U, 350, Color(0xFFB3E5FC), Color(0xFFFFB7C5)),
            SigDef("3", "따끈 온천 황홀눈", ItemGrade.E, 800, Color(0xFFFF9EB5), Color(0xFFFFFFFF)),
            SigDef("4", "북극 별빛 반짝눈", ItemGrade.E, 800, Color(0xFF81D4FA), Color(0xFFFFE082)),
            SigDef("5", "눈의 여왕 크리스탈눈", ItemGrade.L, 1600, Color(0xFF4FC3F7), Color(0xFFFFFFFF))
        ))
        addFamily(SumikkoCharacterId.SHIROKUMA, ItemCategory.OUTFIT, listOf(
            SigDef("1", "온천 유카타 가운", ItemGrade.R, 200, Color(0xFFFFF8E7), Color(0xFFFFB7C5)),
            SigDef("2", "후로시키 도트 원피스", ItemGrade.U, 400, Color(0xFFFFB5C8), Color(0xFFFFF8E7)),
            SigDef("3", "북극 곰돌이 털코트", ItemGrade.E, 800, Color(0xFFE3F2FD), Color(0xFFFFFFFF)),
            SigDef("4", "딸기 티파티 드레스", ItemGrade.E, 800, Color(0xFFFFCDD2), Color(0xFFFFF59D)),
            SigDef("5", "눈꽃 여왕 로열드레스", ItemGrade.L, 1600, Color(0xFFB3E5FC), Color(0xFFFFE4EC))
        ))
        addFamily(SumikkoCharacterId.SHIROKUMA, ItemCategory.TOP, listOf(
            SigDef("1", "포근 크림 니트", ItemGrade.R, 200, Color(0xFFFFF8E7), Color(0xFFFFB7C5)),
            SigDef("2", "후로시키 숄 케이프", ItemGrade.U, 350, Color(0xFFFFB5C8), Color(0xFFFFFFFF)),
            SigDef("3", "따뜻한 찻집 앞치마탑", ItemGrade.E, 800, Color(0xFFFFE4EC), Color(0xFFFFCC80)),
            SigDef("4", "북극 털카라 자켓", ItemGrade.E, 800, Color(0xFFBBDEFB), Color(0xFFFFFFFF)),
            SigDef("5", "눈꽃 크리스탈 블라우스", ItemGrade.L, 1600, Color(0xFFE1F5FE), Color(0xFFFFD54F))
        ))
        addFamily(SumikkoCharacterId.SHIROKUMA, ItemCategory.BOTTOM, listOf(
            SigDef("1", "도트 핑크 치마", ItemGrade.R, 200, Color(0xFFFFCDD2), Color(0xFFFFFFFF)),
            SigDef("2", "포근 양털 스커트", ItemGrade.U, 350, Color(0xFFFFFDF7), Color(0xFFFFB7C5)),
            SigDef("3", "온천 물결 랩치마", ItemGrade.E, 800, Color(0xFFB3E5FC), Color(0xFFFFFFFF)),
            SigDef("4", "북극 오로라 플리츠", ItemGrade.E, 800, Color(0xFFC5CAE9), Color(0xFFB3E5FC)),
            SigDef("5", "눈송이 여왕 샤치마", ItemGrade.L, 1600, Color(0xFFE1F5FE), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.SHIROKUMA, ItemCategory.SHOES, listOf(
            SigDef("1", "폭신 곰 실내화", ItemGrade.R, 200, Color(0xFFFFFDF7), Color(0xFFFFB7C5)),
            SigDef("2", "핑크 도트 양말슈즈", ItemGrade.U, 350, Color(0xFFFFB5C8), Color(0xFFFFFFFF)),
            SigDef("3", "북극 곰발바닥 부츠", ItemGrade.E, 800, Color(0xFFFFF8E7), Color(0xFFFF8FAB)),
            SigDef("4", "얼음 스케이트 슈즈", ItemGrade.E, 800, Color(0xFFB3E5FC), Color(0xFFFFFFFF)),
            SigDef("5", "눈꽃 크리스탈 구두", ItemGrade.L, 1600, Color(0xFF81D4FA), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.SHIROKUMA, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "따뜻한 녹차 찻잔", ItemGrade.R, 200, Color(0xFFC8E6C9), Color(0xFFFFF8E7)),
            SigDef("2", "핑크 손난로 포켓", ItemGrade.U, 350, Color(0xFFFFB7C5), Color(0xFFFFFFFF)),
            SigDef("3", "후로시키 보따리", ItemGrade.E, 800, Color(0xFFFFB5C8), Color(0xFFFFF8E7)),
            SigDef("4", "북극 목도리 머플러", ItemGrade.E, 800, Color(0xFFFF8FAB), Color(0xFFFFFFFF)),
            SigDef("5", "눈꽃 얼음 요술봉", ItemGrade.L, 1600, Color(0xFF81D4FA), Color(0xFFFFFFFF))
        ))

        // ==================== 2. 펭귄? 전용 (오이·물음표·연잎·탐험가·캇파접시) ====================
        addFamily(SumikkoCharacterId.PENGUIN, ItemCategory.HAT, listOf(
            SigDef("1", "오이 슬라이스 핀", ItemGrade.R, 200, Color(0xFF81C784), Color(0xFFE8F5E9)),
            SigDef("2", "물음표(?) 머리띠", ItemGrade.U, 350, Color(0xFFFFD54F), Color(0xFF66BB6A)),
            SigDef("3", "연잎 우산 모자", ItemGrade.E, 800, Color(0xFF66BB6A), Color(0xFFA5D6A7)),
            SigDef("4", "탐험가 쌍안경 모자", ItemGrade.E, 800, Color(0xFF90CAF9), Color(0xFFFFD54F)),
            SigDef("5", "황금 캇파 접시왕관", ItemGrade.L, 1600, Color(0xFFFFD54F), Color(0xFF66BB6A))
        ))
        addFamily(SumikkoCharacterId.PENGUIN, ItemCategory.FACE, listOf(
            SigDef("1", "갸우뚱 물음표 눈", ItemGrade.R, 200, Color(0xFF81C784), Color(0xFF5D4B3C)),
            SigDef("2", "오이 마사지 팩", ItemGrade.U, 350, Color(0xFFA5D6A7), Color(0xFFE8F5E9)),
            SigDef("3", "탐험가 돋보기 안경", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFFB3E5FC)),
            SigDef("4", "에메랄드 반짝눈", ItemGrade.E, 800, Color(0xFF66BB6A), Color(0xFFFFF59D)),
            SigDef("5", "황금 별빛 캇파눈", ItemGrade.L, 1600, Color(0xFFFFD54F), Color(0xFF4CAF50))
        ))
        addFamily(SumikkoCharacterId.PENGUIN, ItemCategory.OUTFIT, listOf(
            SigDef("1", "오이 농부 작업복", ItemGrade.R, 200, Color(0xFFC5E1A5), Color(0xFF66BB6A)),
            SigDef("2", "정글 탐험가 복장", ItemGrade.U, 400, Color(0xFFDCE775), Color(0xFF8D6E63)),
            SigDef("3", "연못 캇파 코스튬", ItemGrade.E, 800, Color(0xFF81C784), Color(0xFFFFF59D)),
            SigDef("4", "민트 음악가 정장", ItemGrade.E, 800, Color(0xFF80CBC4), Color(0xFFFFD54F)),
            SigDef("5", "에메랄드 왕자 예복", ItemGrade.L, 1600, Color(0xFF66BB6A), Color(0xFFFFD54F))
        ))
        addFamily(SumikkoCharacterId.PENGUIN, ItemCategory.TOP, listOf(
            SigDef("1", "오이 패턴 니트", ItemGrade.R, 200, Color(0xFFC5E1A5), Color(0xFF4CAF50)),
            SigDef("2", "물음표 후드 케이프", ItemGrade.U, 350, Color(0xFFFFF59D), Color(0xFF66BB6A)),
            SigDef("3", "연잎 프릴 셔츠", ItemGrade.E, 800, Color(0xFFA5D6A7), Color(0xFFFFFFFF)),
            SigDef("4", "탐험가 포켓 조끼", ItemGrade.E, 800, Color(0xFFD7CCC8), Color(0xFF66BB6A)),
            SigDef("5", "에메랄드 골드 자켓", ItemGrade.L, 1600, Color(0xFF4CAF50), Color(0xFFFFD54F))
        ))
        addFamily(SumikkoCharacterId.PENGUIN, ItemCategory.BOTTOM, listOf(
            SigDef("1", "연두 도트 치마", ItemGrade.R, 200, Color(0xFFDCEDC8), Color(0xFF66BB6A)),
            SigDef("2", "오이 줄무늬 앞치마", ItemGrade.U, 350, Color(0xFFA5D6A7), Color(0xFFFFFFFF)),
            SigDef("3", "연잎 레이스 치마", ItemGrade.E, 800, Color(0xFF81C784), Color(0xFFFFF59D)),
            SigDef("4", "물결 연못 플리츠", ItemGrade.E, 800, Color(0xFF80DEEA), Color(0xFFA5D6A7)),
            SigDef("5", "에메랄드 샤스커트", ItemGrade.L, 1600, Color(0xFF66BB6A), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.PENGUIN, ItemCategory.SHOES, listOf(
            SigDef("1", "노란 오리발 슈즈", ItemGrade.R, 200, Color(0xFFFFD54F), Color(0xFFFFA726)),
            SigDef("2", "연잎 슬리퍼", ItemGrade.U, 350, Color(0xFF81C784), Color(0xFFFFFFFF)),
            SigDef("3", "탐험가 등산화", ItemGrade.E, 800, Color(0xFF8D6E63), Color(0xFFFFD54F)),
            SigDef("4", "민트 리본 로퍼", ItemGrade.E, 800, Color(0xFF80CBC4), Color(0xFFFFFFFF)),
            SigDef("5", "황금 물갈퀴 부츠", ItemGrade.L, 1600, Color(0xFFFFD54F), Color(0xFF66BB6A))
        ))
        addFamily(SumikkoCharacterId.PENGUIN, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "싱싱한 오이 스틱", ItemGrade.R, 200, Color(0xFF66BB6A), Color(0xFFC8E6C9)),
            SigDef("2", "탐험가 깃발", ItemGrade.U, 350, Color(0xFFFFEE58), Color(0xFF5D4B3C)),
            SigDef("3", "연잎 우산", ItemGrade.E, 800, Color(0xFF66BB6A), Color(0xFFA5D6A7)),
            SigDef("4", "황금 오이 요술봉", ItemGrade.E, 800, Color(0xFF66BB6A), Color(0xFFFFE082)),
            SigDef("5", "에메랄드 요정 날개", ItemGrade.L, 1600, Color(0xFFA5D6A7), Color(0xFFFFE082))
        ))

        // ==================== 3. 돈카츠 전용 (바삭튀김·새우꼬리·소스·양배추·로열셰프) ====================
        addFamily(SumikkoCharacterId.TONKATSU, ItemCategory.HAT, listOf(
            SigDef("1", "양배추 잎 모자", ItemGrade.R, 200, Color(0xFFA5D6A7), Color(0xFFE8F5E9)),
            SigDef("2", "새우튀김 꼬리 핀", ItemGrade.U, 350, Color(0xFFF3CA7A), Color(0xFFFF6F61)),
            SigDef("3", "겨자 리본 베레모", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFF8D6E63)),
            SigDef("4", "황금 셰프 토크", ItemGrade.E, 800, Color(0xFFFFF8E1), Color(0xFFFFB300)),
            SigDef("5", "바삭 황금 로열왕관", ItemGrade.L, 1600, Color(0xFFF3CA7A), Color(0xFFFF6F61))
        ))
        addFamily(SumikkoCharacterId.TONKATSU, ItemCategory.FACE, listOf(
            SigDef("1", "소스 콕 볼따구", ItemGrade.R, 200, Color(0xFF8D6E63), Color(0xFFFF8FAB)),
            SigDef("2", "바삭 윙크 표정", ItemGrade.U, 350, Color(0xFFF3CA7A), Color(0xFF5D4B3C)),
            SigDef("3", "냠냠 행복 미소", ItemGrade.E, 800, Color(0xFFFF8FAB), Color(0xFFFFD54F)),
            SigDef("4", "황금 튀김 별눈", ItemGrade.E, 800, Color(0xFFFFCA28), Color(0xFF8D6E63)),
            SigDef("5", "미슐랭 황금 셰프눈", ItemGrade.L, 1600, Color(0xFFFFB300), Color(0xFFFF6F61))
        ))
        addFamily(SumikkoCharacterId.TONKATSU, ItemCategory.OUTFIT, listOf(
            SigDef("1", "도시락 피크닉복", ItemGrade.R, 200, Color(0xFFFFF3E0), Color(0xFFFF8A65)),
            SigDef("2", "양배추 프릴 드레스", ItemGrade.U, 400, Color(0xFFC8E6C9), Color(0xFFFF8FAB)),
            SigDef("3", "새우튀김 커플 잠옷", ItemGrade.E, 800, Color(0xFFF3CA7A), Color(0xFFFF6F61)),
            SigDef("4", "황금 셰프 정장", ItemGrade.E, 800, Color(0xFFFFF8E1), Color(0xFFFF7043)),
            SigDef("5", "바삭 황제 로열망토복", ItemGrade.L, 1600, Color(0xFFE0B472), Color(0xFFFF5252))
        ))
        addFamily(SumikkoCharacterId.TONKATSU, ItemCategory.TOP, listOf(
            SigDef("1", "겨자 체크 셔츠", ItemGrade.R, 200, Color(0xFFFFE082), Color(0xFF8D6E63)),
            SigDef("2", "소스 에이프런 탑", ItemGrade.U, 350, Color(0xFF8D6E63), Color(0xFFFFF8E1)),
            SigDef("3", "새우 리본 블라우스", ItemGrade.E, 800, Color(0xFFFFCCBC), Color(0xFFFF6F61)),
            SigDef("4", "황금 더블 셰프자켓", ItemGrade.E, 800, Color(0xFFFFFDF7), Color(0xFFFFCA28)),
            SigDef("5", "바삭 골드 턱시도", ItemGrade.L, 1600, Color(0xFF5D4B3C), Color(0xFFFFD54F))
        ))
        addFamily(SumikkoCharacterId.TONKATSU, ItemCategory.BOTTOM, listOf(
            SigDef("1", "겨자 도트 치마", ItemGrade.R, 200, Color(0xFFFFE082), Color(0xFFFFFFFF)),
            SigDef("2", "양배추 프릴 치마", ItemGrade.U, 350, Color(0xFFC8E6C9), Color(0xFFFF8FAB)),
            SigDef("3", "체크 도시락 앞치마", ItemGrade.E, 800, Color(0xFFFFAB91), Color(0xFFFFFFFF)),
            SigDef("4", "황금 튀김옷 플리츠", ItemGrade.E, 800, Color(0xFFF3CA7A), Color(0xFFFF7043)),
            SigDef("5", "로열 소스 벨벳치마", ItemGrade.L, 1600, Color(0xFF8D6E63), Color(0xFFFFD54F))
        ))
        addFamily(SumikkoCharacterId.TONKATSU, ItemCategory.SHOES, listOf(
            SigDef("1", "바삭 크런치 슈즈", ItemGrade.R, 200, Color(0xFFE0B472), Color(0xFFFFF8E1)),
            SigDef("2", "빨간 케첩 장화", ItemGrade.U, 350, Color(0xFFFF6F61), Color(0xFFFFFFFF)),
            SigDef("3", "겨자 리본 구두", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFF8D6E63)),
            SigDef("4", "셰프 키친 로퍼", ItemGrade.E, 800, Color(0xFF5D4B3C), Color(0xFFFFE082)),
            SigDef("5", "황금 튀김 로열구두", ItemGrade.L, 1600, Color(0xFFFFCA28), Color(0xFFFF6F61))
        ))
        addFamily(SumikkoCharacterId.TONKATSU, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "특제 돈가스 소스병", ItemGrade.R, 200, Color(0xFF8D6E63), Color(0xFFFF5252)),
            SigDef("2", "노란 겨자 튜브", ItemGrade.U, 350, Color(0xFFFFD54F), Color(0xFFFF6F61)),
            SigDef("3", "포크 & 나이프 배지", ItemGrade.E, 800, Color(0xFFE0E0E0), Color(0xFFFFD54F)),
            SigDef("4", "에비후라이 인형가방", ItemGrade.E, 800, Color(0xFFF3CA7A), Color(0xFFFF6F61)),
            SigDef("5", "황금 프라이팬 요술봉", ItemGrade.L, 1600, Color(0xFFFFCA28), Color(0xFFFF6F61))
        ))

        // ==================== 4. 네코 전용 (생선·발바닥·고양이캔·삼색리본·벨벳파티) ====================
        addFamily(SumikkoCharacterId.NEKO, ItemCategory.HAT, listOf(
            SigDef("1", "파랑 생선 머리핀", ItemGrade.R, 200, Color(0xFF81D4FA), Color(0xFFFFFFFF)),
            SigDef("2", "털실 뭉치 모자", ItemGrade.U, 350, Color(0xFFFFB3C6), Color(0xFFFFE082)),
            SigDef("3", "삼색 고양이 베레모", ItemGrade.E, 800, Color(0xFFFFF4DC), Color(0xFFC89B6E)),
            SigDef("4", "황금 생선 머리장식", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFF81D4FA)),
            SigDef("5", "캣 프린세스 진주관", ItemGrade.L, 1600, Color(0xFFFF80AB), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.NEKO, ItemCategory.FACE, listOf(
            SigDef("1", "수줍은 냥이 볼터치", ItemGrade.R, 200, Color(0xFFFFB7C5), Color(0xFF5D4B3C)),
            SigDef("2", "생선 보고 군침 쏙", ItemGrade.U, 350, Color(0xFF81D4FA), Color(0xFFFF8FAB)),
            SigDef("3", "애교 폭발 냥이눈", ItemGrade.E, 800, Color(0xFFFF80AB), Color(0xFFFFFFFF)),
            SigDef("4", "반짝 고양이 별눈", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFFFF80AB)),
            SigDef("5", "다이아 캣츠아이", ItemGrade.L, 1600, Color(0xFFFF4081), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.NEKO, ItemCategory.OUTFIT, listOf(
            SigDef("1", "고양이 캔 앞치마복", ItemGrade.R, 200, Color(0xFFFFE4EC), Color(0xFFFF8FAB)),
            SigDef("2", "삼색 패치 원피스", ItemGrade.U, 400, Color(0xFFFFF4DC), Color(0xFFC89B6E)),
            SigDef("3", "핑크 젤리 잠옷", ItemGrade.E, 800, Color(0xFFFFCDD2), Color(0xFFFF80AB)),
            SigDef("4", "고양이 메이드 드레스", ItemGrade.E, 800, Color(0xFFFFE4EC), Color(0xFFFFFFFF)),
            SigDef("5", "벨벳 리본 파티드레스", ItemGrade.L, 1600, Color(0xFFFF80AB), Color(0xFFFFD54F))
        ))
        addFamily(SumikkoCharacterId.NEKO, ItemCategory.TOP, listOf(
            SigDef("1", "생선 패턴 티셔츠", ItemGrade.R, 200, Color(0xFFE1F5FE), Color(0xFF64B5F6)),
            SigDef("2", "방울 목걸이 케이프", ItemGrade.U, 350, Color(0xFFFFCDD2), Color(0xFFFFD54F)),
            SigDef("3", "삼색 레이스 블라우스", ItemGrade.E, 800, Color(0xFFFFF3E0), Color(0xFFD7A86E)),
            SigDef("4", "핑크 캣 후드 가디건", ItemGrade.E, 800, Color(0xFFFFB3C6), Color(0xFFFFFFFF)),
            SigDef("5", "벨벳 골드 캣자켓", ItemGrade.L, 1600, Color(0xFFFF6B9D), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.NEKO, ItemCategory.BOTTOM, listOf(
            SigDef("1", "털실 도트 치마", ItemGrade.R, 200, Color(0xFFFFE4EC), Color(0xFFFF80AB)),
            SigDef("2", "생선 무늬 앞치마", ItemGrade.U, 350, Color(0xFFB3E5FC), Color(0xFFFFFFFF)),
            SigDef("3", "삼색 체크 플리츠", ItemGrade.E, 800, Color(0xFFFFF4DC), Color(0xFFC89B6E)),
            SigDef("4", "핑크 발바닥 리본치마", ItemGrade.E, 800, Color(0xFFFFCDD2), Color(0xFFFF6B9D)),
            SigDef("5", "캣 프린세스 샤치마", ItemGrade.L, 1600, Color(0xFFFF80AB), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.NEKO, ItemCategory.SHOES, listOf(
            SigDef("1", "말랑 젤리 실내화", ItemGrade.R, 200, Color(0xFFFFE4EC), Color(0xFFFF80AB)),
            SigDef("2", "방울 달린 부츠", ItemGrade.U, 350, Color(0xFFFFF4DC), Color(0xFFFFD54F)),
            SigDef("3", "삼색 캣 스니커즈", ItemGrade.E, 800, Color(0xFFFFE0B2), Color(0xFFC89B6E)),
            SigDef("4", "핑크 리본 발레구두", ItemGrade.E, 800, Color(0xFFFFB3C6), Color(0xFFFFFFFF)),
            SigDef("5", "다이아 젤리 유리구두", ItemGrade.L, 1600, Color(0xFFFF80AB), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.NEKO, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "황금 방울 목걸이", ItemGrade.R, 200, Color(0xFFFF80AB), Color(0xFFFFD54F)),
            SigDef("2", "구운 생선 꼬치", ItemGrade.U, 350, Color(0xFF90CAF9), Color(0xFFE0B07B)),
            SigDef("3", "고양이 캔 미니가방", ItemGrade.E, 800, Color(0xFFFFCDD2), Color(0xFFFFD54F)),
            SigDef("4", "핑크 털실 낚시대", ItemGrade.E, 800, Color(0xFFFF80AB), Color(0xFFFFE082)),
            SigDef("5", "캣 엔젤 핑크 날개", ItemGrade.L, 1600, Color(0xFFFFB3C6), Color(0xFFFFE082))
        ))

        // ==================== 5. 토카게 전용 (공룡·바다진주·물방울·엄마공룡·심해오로라) ====================
        addFamily(SumikkoCharacterId.TOKAGE, ItemCategory.HAT, listOf(
            SigDef("1", "물방울 머리핀", ItemGrade.R, 200, Color(0xFF81D4FA), Color(0xFFFFFFFF)),
            SigDef("2", "아기 공룡 볏 모자", ItemGrade.U, 350, Color(0xFF6BBCE6), Color(0xFFB3E5FC)),
            SigDef("3", "조개껍질 베레모", ItemGrade.E, 800, Color(0xFFE1BEE7), Color(0xFFFFF8E1)),
            SigDef("4", "바다 불가사리 핀", ItemGrade.E, 800, Color(0xFFFFB7C5), Color(0xFFFFE082)),
            SigDef("5", "심해 진주 여왕왕관", ItemGrade.L, 1600, Color(0xFF4FC3F7), Color(0xFFFFF8E1))
        ))
        addFamily(SumikkoCharacterId.TOKAGE, ItemCategory.FACE, listOf(
            SigDef("1", "비밀스러운 미소", ItemGrade.R, 200, Color(0xFF81D4FA), Color(0xFF5D4B3C)),
            SigDef("2", "물방울 송글 반짝", ItemGrade.U, 350, Color(0xFF4FC3F7), Color(0xFFFFFFFF)),
            SigDef("3", "바다 진주 초롱눈", ItemGrade.E, 800, Color(0xFF80DEEA), Color(0xFFFFF8E1)),
            SigDef("4", "공룡 별빛 반짝눈", ItemGrade.E, 800, Color(0xFF64B5F6), Color(0xFFE1BEE7)),
            SigDef("5", "심해 오로라 보석눈", ItemGrade.L, 1600, Color(0xFF4DD0E1), Color(0xFFE1BEE7))
        ))
        addFamily(SumikkoCharacterId.TOKAGE, ItemCategory.OUTFIT, listOf(
            SigDef("1", "물고기 잡이 멜빵복", ItemGrade.R, 200, Color(0xFFB3E5FC), Color(0xFF64B5F6)),
            SigDef("2", "아기 공룡 잠옷", ItemGrade.U, 400, Color(0xFF81D4FA), Color(0xFFFFF8E1)),
            SigDef("3", "바다 조개 인어드레스", ItemGrade.E, 800, Color(0xFF80DEEA), Color(0xFFF8BBD0)),
            SigDef("4", "심해 별빛 원피스", ItemGrade.E, 800, Color(0xFF5C6BC0), Color(0xFF81D4FA)),
            SigDef("5", "심해 공주 진주드레스", ItemGrade.L, 1600, Color(0xFF4DD0E1), Color(0xFFE1BEE7))
        ))
        addFamily(SumikkoCharacterId.TOKAGE, ItemCategory.TOP, listOf(
            SigDef("1", "물결 스트라이프 티", ItemGrade.R, 200, Color(0xFFE1F5FE), Color(0xFF4FC3F7)),
            SigDef("2", "공룡 발자국 케이프", ItemGrade.U, 350, Color(0xFF81D4FA), Color(0xFFFFFFFF)),
            SigDef("3", "조개 프릴 블라우스", ItemGrade.E, 800, Color(0xFFB2EBF2), Color(0xFFFFCDD2)),
            SigDef("4", "물결 진주 케이프", ItemGrade.E, 800, Color(0xFF90CAF9), Color(0xFFFFFFFF)),
            SigDef("5", "심해 오로라 자켓", ItemGrade.L, 1600, Color(0xFF4FC3F7), Color(0xFFE1BEE7))
        ))
        addFamily(SumikkoCharacterId.TOKAGE, ItemCategory.BOTTOM, listOf(
            SigDef("1", "물방울 도트 치마", ItemGrade.R, 200, Color(0xFFB3E5FC), Color(0xFFFFFFFF)),
            SigDef("2", "조개 무늬 앞치마", ItemGrade.U, 350, Color(0xFF80DEEA), Color(0xFFFFF8E1)),
            SigDef("3", "바다 물결 플리츠", ItemGrade.E, 800, Color(0xFF64B5F6), Color(0xFFE1F5FE)),
            SigDef("4", "진주 레이스 치마", ItemGrade.E, 800, Color(0xFFB2EBF2), Color(0xFFE1BEE7)),
            SigDef("5", "심해 오로라 샤치마", ItemGrade.L, 1600, Color(0xFF4DD0E1), Color(0xFFFFCDD2))
        ))
        addFamily(SumikkoCharacterId.TOKAGE, ItemCategory.SHOES, listOf(
            SigDef("1", "하늘 물방울 장화", ItemGrade.R, 200, Color(0xFF81D4FA), Color(0xFFFFFFFF)),
            SigDef("2", "공룡 발바닥 슈즈", ItemGrade.U, 350, Color(0xFF6BBCE6), Color(0xFFFFF8E1)),
            SigDef("3", "조개 리본 샌들", ItemGrade.E, 800, Color(0xFFB2EBF2), Color(0xFFFFB7C5)),
            SigDef("4", "진주 스트랩 구두", ItemGrade.E, 800, Color(0xFF90CAF9), Color(0xFFFFFFFF)),
            SigDef("5", "심해 크리스탈 구두", ItemGrade.L, 1600, Color(0xFF4DD0E1), Color(0xFFE1BEE7))
        ))
        addFamily(SumikkoCharacterId.TOKAGE, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "파랑 물고기 낚시백", ItemGrade.R, 200, Color(0xFF81D4FA), Color(0xFFFFE082)),
            SigDef("2", "진주 조개 숄더백", ItemGrade.U, 350, Color(0xFFE1BEE7), Color(0xFFFFF8E1)),
            SigDef("3", "엄마 공룡 미니인형", ItemGrade.E, 800, Color(0xFF81D4FA), Color(0xFFFFF8E1)),
            SigDef("4", "바다 물방울 요술봉", ItemGrade.E, 800, Color(0xFF4FC3F7), Color(0xFFFFE082)),
            SigDef("5", "심해 오로라 지느러미날개", ItemGrade.L, 1600, Color(0xFF80DEEA), Color(0xFFE1BEE7))
        ))

        // ==================== 6. 치이카와 전용 (곰 포쉐트·핑크 사스마타·파자마파티즈·매지컬·인어섬 세이렌) ====================
        addFamily(SumikkoCharacterId.CHIIKAWA, ItemCategory.HAT, listOf(
            SigDef("1", "제초 5급 합격 머리띠", ItemGrade.R, 200, Color(0xFFFFB3C6), Color(0xFFFFE082)),
            SigDef("2", "파자마 파티즈 핑크후드", ItemGrade.U, 350, Color(0xFF9EE4C9), Color(0xFFFFB3C6)),
            SigDef("3", "게 껍데기 핑크 머리띠", ItemGrade.E, 800, Color(0xFFFF6F61), Color(0xFFFFD6D6)),
            SigDef("4", "매지컬 치이카와 리본관", ItemGrade.E, 800, Color(0xFFFF7EB6), Color(0xFFFFE082)),
            SigDef("5", "인어섬 세이렌 진주왕관", ItemGrade.L, 1600, Color(0xFFFFB3C6), Color(0xFF81D4FA))
        ))
        addFamily(SumikkoCharacterId.CHIIKAWA, ItemCategory.FACE, listOf(
            SigDef("1", "으휴~ 찌릿 볼터치", ItemGrade.R, 200, Color(0xFFFF9EB5), Color(0xFF5D4B3C)),
            SigDef("2", "하와~ 감동 눈물방울", ItemGrade.U, 350, Color(0xFF81D4FA), Color(0xFFFFB3C6)),
            SigDef("3", "파자마 댄스 신남눈", ItemGrade.E, 800, Color(0xFFFF7EB6), Color(0xFFFFE082)),
            SigDef("4", "매지컬 하트 변신눈", ItemGrade.E, 800, Color(0xFFFF4D79), Color(0xFFFFFFFF)),
            SigDef("5", "인어섬 별빛 세이렌눈", ItemGrade.L, 1600, Color(0xFFFF80AB), Color(0xFF80DEEA))
        ))
        addFamily(SumikkoCharacterId.CHIIKAWA, ItemCategory.OUTFIT, listOf(
            SigDef("1", "파자마 파티즈 잠옷", ItemGrade.R, 200, Color(0xFF9EE4C9), Color(0xFFFFFFFF)),
            SigDef("2", "제초 알바 멜빵작업복", ItemGrade.U, 400, Color(0xFFFFCDD2), Color(0xFFFFF8E1)),
            SigDef("3", "천사 치이카와 원피스", ItemGrade.E, 800, Color(0xFFFFFEFC), Color(0xFFFFB3C6)),
            SigDef("4", "매지컬 치이카와 변신복", ItemGrade.E, 800, Color(0xFFFF8FAB), Color(0xFFFFE082)),
            SigDef("5", "인어섬 세이렌 여왕드레스", ItemGrade.L, 1600, Color(0xFFFFB3C6), Color(0xFF80DEEA))
        ))
        addFamily(SumikkoCharacterId.CHIIKAWA, ItemCategory.TOP, listOf(
            SigDef("1", "핑크 곰돌이 티셔츠", ItemGrade.R, 200, Color(0xFFFFE4EC), Color(0xFFFF8FAB)),
            SigDef("2", "파자마 파티즈 상의", ItemGrade.U, 350, Color(0xFFA8E6CF), Color(0xFFFFFFFF)),
            SigDef("3", "포쉐트 갑옷씨 니트", ItemGrade.E, 800, Color(0xFFFFCDD2), Color(0xFFFFE082)),
            SigDef("4", "천사 프릴 블라우스", ItemGrade.E, 800, Color(0xFFFFFEFC), Color(0xFFFF9EB5)),
            SigDef("5", "매지컬 리본 코르셋탑", ItemGrade.L, 1600, Color(0xFFFF7EB6), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.CHIIKAWA, ItemCategory.BOTTOM, listOf(
            SigDef("1", "핑크 파자마 반바지", ItemGrade.R, 200, Color(0xFFFFD9E8), Color(0xFFFFFFFF)),
            SigDef("2", "제초 풀잎 앞치마", ItemGrade.U, 350, Color(0xFFA5D6A7), Color(0xFFFFB3C6)),
            SigDef("3", "천사 레이스 플리츠", ItemGrade.E, 800, Color(0xFFFFFEFC), Color(0xFFFFB3C6)),
            SigDef("4", "매지컬 하트 샤스커트", ItemGrade.E, 800, Color(0xFFFF8FAB), Color(0xFFFFE082)),
            SigDef("5", "인어섬 세이렌 비늘치마", ItemGrade.L, 1600, Color(0xFF80DEEA), Color(0xFFFFB3C6))
        ))
        addFamily(SumikkoCharacterId.CHIIKAWA, ItemCategory.SHOES, listOf(
            SigDef("1", "핑크 곰돌이 실내화", ItemGrade.R, 200, Color(0xFFFFE4EC), Color(0xFFFF8FAB)),
            SigDef("2", "제초 알바 장화", ItemGrade.U, 350, Color(0xFFA8E6CF), Color(0xFFFFFFFF)),
            SigDef("3", "파자마 파티즈 슬리퍼", ItemGrade.E, 800, Color(0xFFFFCDD2), Color(0xFFFFE082)),
            SigDef("4", "천사 날개 구두", ItemGrade.E, 800, Color(0xFFFFFEFC), Color(0xFFFF9EB5)),
            SigDef("5", "매지컬 치이카와 유리구두", ItemGrade.L, 1600, Color(0xFFFF7EB6), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.CHIIKAWA, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "핑크 곰 포쉐트", ItemGrade.R, 200, Color(0xFFFFB3C6), Color(0xFFFFF8E1)),
            SigDef("2", "핑크 사스마타 (토벌창)", ItemGrade.U, 350, Color(0xFFFF8FAB), Color(0xFFE0E0E0)),
            SigDef("3", "제초 5급 자격증 배지", ItemGrade.E, 800, Color(0xFFFFE082), Color(0xFF81C784)),
            SigDef("4", "투구벌레 친구 인형", ItemGrade.E, 800, Color(0xFFBCAAA4), Color(0xFFFFD54F)),
            SigDef("5", "매지컬 치이카와 요술봉", ItemGrade.L, 1600, Color(0xFFFF7EB6), Color(0xFFFFE082))
        ))

        // ==================== 7. 하치와레 전용 (파란 사스마타·기타·카메라·동굴집·매지컬블루) ====================
        addFamily(SumikkoCharacterId.HACHIWARE, ItemCategory.HAT, listOf(
            SigDef("1", "하늘 파자마 후드", ItemGrade.R, 200, Color(0xFFD6EEFF), Color(0xFF68B7F5)),
            SigDef("2", "리본 기타리스트 베레모", ItemGrade.U, 350, Color(0xFF68B7F5), Color(0xFFFFFFFF)),
            SigDef("3", "카메라맨 캡모자", ItemGrade.E, 800, Color(0xFF90CAF9), Color(0xFFFFE082)),
            SigDef("4", "매지컬 하치와레 리본관", ItemGrade.E, 800, Color(0xFF64B5F6), Color(0xFFFFE082)),
            SigDef("5", "별빛 동굴 왕자왕관", ItemGrade.L, 1600, Color(0xFF42A5F5), Color(0xFFFFF59D))
        ))
        addFamily(SumikkoCharacterId.HACHIWARE, ItemCategory.FACE, listOf(
            SigDef("1", "어떻게든 될 거야! 미소", ItemGrade.R, 200, Color(0xFF68B7F5), Color(0xFF5D4B3C)),
            SigDef("2", "감동 초롱 하치와레눈", ItemGrade.U, 350, Color(0xFF81D4FA), Color(0xFFFFFFFF)),
            SigDef("3", "기타 연주 흥겨운 눈", ItemGrade.E, 800, Color(0xFF64B5F6), Color(0xFFFFE082)),
            SigDef("4", "매지컬 블루 별눈", ItemGrade.E, 800, Color(0xFF42A5F5), Color(0xFFFFFFFF)),
            SigDef("5", "사파이어 다이아 눈망울", ItemGrade.L, 1600, Color(0xFF29B6F6), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.HACHIWARE, ItemCategory.OUTFIT, listOf(
            SigDef("1", "파자마 파티즈 블루", ItemGrade.R, 200, Color(0xFFD6EEFF), Color(0xFFFFFFFF)),
            SigDef("2", "요리사 앞치마 원피스", ItemGrade.U, 400, Color(0xFFBBDEFB), Color(0xFFFFE082)),
            SigDef("3", "어쿠스틱 뮤지션 정장", ItemGrade.E, 800, Color(0xFF64B5F6), Color(0xFFFFFFFF)),
            SigDef("4", "매지컬 하치와레 변신복", ItemGrade.E, 800, Color(0xFF4FC3F7), Color(0xFFFFE082)),
            SigDef("5", "인어섬 블루 세이렌예복", ItemGrade.L, 1600, Color(0xFF42A5F5), Color(0xFFE1BEE7))
        ))
        addFamily(SumikkoCharacterId.HACHIWARE, ItemCategory.TOP, listOf(
            SigDef("1", "파란 리본 셔츠", ItemGrade.R, 200, Color(0xFFE3F2FD), Color(0xFF64B5F6)),
            SigDef("2", "파자마 블루 니트", ItemGrade.U, 350, Color(0xFFBBDEFB), Color(0xFFFFFFFF)),
            SigDef("3", "동굴집 별빛 케이프", ItemGrade.E, 800, Color(0xFF64B5F6), Color(0xFFFFF59D)),
            SigDef("4", "하치와레 세일러 자켓", ItemGrade.E, 800, Color(0xFF90CAF9), Color(0xFFFFFFFF)),
            SigDef("5", "매지컬 블루 프릴탑", ItemGrade.L, 1600, Color(0xFF42A5F5), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.HACHIWARE, ItemCategory.BOTTOM, listOf(
            SigDef("1", "하늘 줄무늬 반바지", ItemGrade.R, 200, Color(0xFFD6EEFF), Color(0xFFFFFFFF)),
            SigDef("2", "요리사 블루 앞치마", ItemGrade.U, 350, Color(0xFF90CAF9), Color(0xFFFFE082)),
            SigDef("3", "음표 체크 플리츠", ItemGrade.E, 800, Color(0xFF64B5F6), Color(0xFFFFFFFF)),
            SigDef("4", "매지컬 블루 샤치마", ItemGrade.E, 800, Color(0xFF81D4FA), Color(0xFFFFF59D)),
            SigDef("5", "사파이어 별빛 스커트", ItemGrade.L, 1600, Color(0xFF42A5F5), Color(0xFFE1BEE7))
        ))
        addFamily(SumikkoCharacterId.HACHIWARE, ItemCategory.SHOES, listOf(
            SigDef("1", "하늘 캣 실내화", ItemGrade.R, 200, Color(0xFFD6EEFF), Color(0xFF64B5F6)),
            SigDef("2", "파란 리본 스니커즈", ItemGrade.U, 350, Color(0xFF90CAF9), Color(0xFFFFFFFF)),
            SigDef("3", "뮤지션 로퍼", ItemGrade.E, 800, Color(0xFF64B5F6), Color(0xFFFFE082)),
            SigDef("4", "천사 블루 부츠", ItemGrade.E, 800, Color(0xFFBBDEFB), Color(0xFFFFFFFF)),
            SigDef("5", "매지컬 사파이어 구두", ItemGrade.L, 1600, Color(0xFF42A5F5), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.HACHIWARE, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "파란 사스마타 (토벌창)", ItemGrade.R, 200, Color(0xFF68B7F5), Color(0xFFE0E0E0)),
            SigDef("2", "어쿠스틱 미니 기타", ItemGrade.U, 350, Color(0xFFE0B07B), Color(0xFF8D6E63)),
            SigDef("3", "하치와레 필름 카메라", ItemGrade.E, 800, Color(0xFF5D626B), Color(0xFF81D4FA)),
            SigDef("4", "파란 리본 포쉐트", ItemGrade.E, 800, Color(0xFF68B7F5), Color(0xFFFFFFFF)),
            SigDef("5", "매지컬 블루 요술봉", ItemGrade.L, 1600, Color(0xFF42A5F5), Color(0xFFFFE082))
        ))

        // ==================== 8. 우사기 전용 (황금 토벌봉·파자마옐로우·야하 에너지·피자·인어섬조개) ====================
        addFamily(SumikkoCharacterId.USAGI, ItemCategory.HAT, listOf(
            SigDef("1", "파자마 파티즈 옐로우후드", ItemGrade.R, 200, Color(0xFFFFF4B8), Color(0xFFFFCA28)),
            SigDef("2", "야하~ 번개 머리띠", ItemGrade.U, 350, Color(0xFFFFD54F), Color(0xFFFF8A4C)),
            SigDef("3", "피자 조각 모자", ItemGrade.E, 800, Color(0xFFFFCC80), Color(0xFFFF5252)),
            SigDef("4", "매지컬 우사기 리본관", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFFFF80AB)),
            SigDef("5", "인어섬 황금 조개왕관", ItemGrade.L, 1600, Color(0xFFFFCA28), Color(0xFFFFF8E1))
        ))
        addFamily(SumikkoCharacterId.USAGI, ItemCategory.FACE, listOf(
            SigDef("1", "야하~! 장난꾸러기 눈", ItemGrade.R, 200, Color(0xFFFFCA28), Color(0xFF5D4B3C)),
            SigDef("2", "뿌우~ 볼빵빵 표정", ItemGrade.U, 350, Color(0xFFFFB7C5), Color(0xFF5D4B3C)),
            SigDef("3", "루랄라 별빛 선글라스", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFFFF8A4C)),
            SigDef("4", "괴력 토벌 불꽃눈", ItemGrade.E, 800, Color(0xFFFF7043), Color(0xFFFFE082)),
            SigDef("5", "황금 스타 매지컬눈", ItemGrade.L, 1600, Color(0xFFFFB300), Color(0xFFFFFFFF))
        ))
        addFamily(SumikkoCharacterId.USAGI, ItemCategory.OUTFIT, listOf(
            SigDef("1", "파자마 파티즈 옐로우", ItemGrade.R, 200, Color(0xFFFFF4B8), Color(0xFFFFFFFF)),
            SigDef("2", "황금 토끼 히어로복", ItemGrade.U, 400, Color(0xFFFFE082), Color(0xFFFF7043)),
            SigDef("3", "푸딩 파티 원피스", ItemGrade.E, 800, Color(0xFFFFF59D), Color(0xFF8D6E63)),
            SigDef("4", "매지컬 우사기 변신복", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFFFF80AB)),
            SigDef("5", "인어섬 태양신 드레스", ItemGrade.L, 1600, Color(0xFFFFCA28), Color(0xFF81D4FA))
        ))
        addFamily(SumikkoCharacterId.USAGI, ItemCategory.TOP, listOf(
            SigDef("1", "레몬 땡땡이 티", ItemGrade.R, 200, Color(0xFFFFF59D), Color(0xFFFFA726)),
            SigDef("2", "야하! 번개 망토탑", ItemGrade.U, 350, Color(0xFFFFE082), Color(0xFFFF7043)),
            SigDef("3", "푸딩 크림 블라우스", ItemGrade.E, 800, Color(0xFFFFF8E1), Color(0xFF8D6E63)),
            SigDef("4", "황금 별빛 자켓", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFFFFFFFF)),
            SigDef("5", "매지컬 우사기 프릴탑", ItemGrade.L, 1600, Color(0xFFFFCA28), Color(0xFFFF80AB))
        ))
        addFamily(SumikkoCharacterId.USAGI, ItemCategory.BOTTOM, listOf(
            SigDef("1", "레몬 파자마 바지", ItemGrade.R, 200, Color(0xFFFFF4B8), Color(0xFFFFCA28)),
            SigDef("2", "별무늬 옐로우 치마", ItemGrade.U, 350, Color(0xFFFFE082), Color(0xFFFFFFFF)),
            SigDef("3", "푸딩 카라멜 플리츠", ItemGrade.E, 800, Color(0xFFFFF59D), Color(0xFF8D6E63)),
            SigDef("4", "매지컬 옐로우 샤치마", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFFFFB3C6)),
            SigDef("5", "태양빛 골드 튜튜", ItemGrade.L, 1600, Color(0xFFFFCA28), Color(0xFFFFFFFF))
        ))
        addFamily(SumikkoCharacterId.USAGI, ItemCategory.SHOES, listOf(
            SigDef("1", "노란 당근 실내화", ItemGrade.R, 200, Color(0xFFFFE082), Color(0xFFFF7043)),
            SigDef("2", "번개 하이탑 슈즈", ItemGrade.U, 350, Color(0xFFFFD54F), Color(0xFFFFFFFF)),
            SigDef("3", "별빛 로켓 부츠", ItemGrade.E, 800, Color(0xFFFFA726), Color(0xFFFFF59D)),
            SigDef("4", "푸딩 리본 슈즈", ItemGrade.E, 800, Color(0xFFFFF59D), Color(0xFF8D6E63)),
            SigDef("5", "황금 날개 스니커즈", ItemGrade.L, 1600, Color(0xFFFFCA28), Color(0xFFFFFFFF))
        ))
        addFamily(SumikkoCharacterId.USAGI, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "우사기 황금 토벌봉", ItemGrade.R, 200, Color(0xFFFFD54F), Color(0xFFFF8A4C)),
            SigDef("2", "거대 젤리 푸딩", ItemGrade.U, 350, Color(0xFFFFF59D), Color(0xFF8D6E63)),
            SigDef("3", "야하! 피자 조각백", ItemGrade.E, 800, Color(0xFFFFCC80), Color(0xFFFF5252)),
            SigDef("4", "노란 곰 포쉐트", ItemGrade.E, 800, Color(0xFFFFE082), Color(0xFFFFFFFF)),
            SigDef("5", "매지컬 우사기 황금날개", ItemGrade.L, 1600, Color(0xFFFFD54F), Color(0xFFFFB3C6))
        ))

        // ==================== 9. 모몽가 & 쿠리만쥬 전용 (천사와 악마·귀여워해줘·하늘다람쥐·밤만쥬) ====================
        addFamily(SumikkoCharacterId.MOMONGA, ItemCategory.HAT, listOf(
            SigDef("1", "귀여워해 줘! 하트핀", ItemGrade.R, 200, Color(0xFFFF80AB), Color(0xFFFFFFFF)),
            SigDef("2", "꼬마 악마 뿔 머리띠", ItemGrade.U, 350, Color(0xFF7E57C2), Color(0xFFFF80AB)),
            SigDef("3", "밤만쥬 모자", ItemGrade.E, 800, Color(0xFFA86F44), Color(0xFFFFF5E1)),
            SigDef("4", "천사와 악마 반반관", ItemGrade.E, 800, Color(0xFF9ED5F8), Color(0xFF7E57C2)),
            SigDef("5", "데빌 프린세스 왕관", ItemGrade.L, 1600, Color(0xFF9575CD), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.MOMONGA, ItemCategory.FACE, listOf(
            SigDef("1", "귀여운 척 애교눈", ItemGrade.R, 200, Color(0xFF9ED5F8), Color(0xFFFF80AB)),
            SigDef("2", "하~ 상쾌한 미소", ItemGrade.U, 350, Color(0xFFFFB7C5), Color(0xFF5D4B3C)),
            SigDef("3", "심술궂은 윙크", ItemGrade.E, 800, Color(0xFFAB47BC), Color(0xFFFFE082)),
            SigDef("4", "악마 하트 뿅뿅눈", ItemGrade.E, 800, Color(0xFF7E57C2), Color(0xFFFF80AB)),
            SigDef("5", "퍼플 다이아 매혹눈", ItemGrade.L, 1600, Color(0xFF9C27B0), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.MOMONGA, ItemCategory.OUTFIT, listOf(
            SigDef("1", "복슬 다람쥐 잠옷", ItemGrade.R, 200, Color(0xFF9ED5F8), Color(0xFFFFFFFF)),
            SigDef("2", "밤만쥬 간식 앞치마복", ItemGrade.U, 400, Color(0xFFD7B99E), Color(0xFFA86F44)),
            SigDef("3", "꼬마 악마 코스튬", ItemGrade.E, 800, Color(0xFF7E57C2), Color(0xFFFF80AB)),
            SigDef("4", "천사와 악마 파티복", ItemGrade.E, 800, Color(0xFFB39DDB), Color(0xFFFFE082)),
            SigDef("5", "퍼플 퀸 로열드레스", ItemGrade.L, 1600, Color(0xFF9575CD), Color(0xFFFFCDD2))
        ))
        addFamily(SumikkoCharacterId.MOMONGA, ItemCategory.TOP, listOf(
            SigDef("1", "하늘 복슬 케이프", ItemGrade.R, 200, Color(0xFFBBDEFB), Color(0xFFFFFFFF)),
            SigDef("2", "데빌 리본 블라우스", ItemGrade.U, 350, Color(0xFFD1C4E9), Color(0xFF7E57C2)),
            SigDef("3", "밤만쥬 체크 조끼", ItemGrade.E, 800, Color(0xFFD7CCC8), Color(0xFFA86F44)),
            SigDef("4", "퍼플 글리터 가디건", ItemGrade.E, 800, Color(0xFFCE93D8), Color(0xFFFFE082)),
            SigDef("5", "악마 프린세스 코르셋", ItemGrade.L, 1600, Color(0xFF7E57C2), Color(0xFFFF80AB))
        ))
        addFamily(SumikkoCharacterId.MOMONGA, ItemCategory.BOTTOM, listOf(
            SigDef("1", "하늘 복슬 치마", ItemGrade.R, 200, Color(0xFFBBDEFB), Color(0xFFFFFFFF)),
            SigDef("2", "보라 체크 플리츠", ItemGrade.U, 350, Color(0xFFD1C4E9), Color(0xFF7E57C2)),
            SigDef("3", "꼬마 악마 레이스치마", ItemGrade.E, 800, Color(0xFF9575CD), Color(0xFFFF80AB)),
            SigDef("4", "밤만쥬 도트 스커트", ItemGrade.E, 800, Color(0xFFE0C097), Color(0xFFA86F44)),
            SigDef("5", "퍼플 오로라 샤치마", ItemGrade.L, 1600, Color(0xFFAB47BC), Color(0xFF81D4FA))
        ))
        addFamily(SumikkoCharacterId.MOMONGA, ItemCategory.SHOES, listOf(
            SigDef("1", "복슬 솜털 실내화", ItemGrade.R, 200, Color(0xFFE3F2FD), Color(0xFF9ED5F8)),
            SigDef("2", "보라 리본 구두", ItemGrade.U, 350, Color(0xFFCE93D8), Color(0xFFFFFFFF)),
            SigDef("3", "데빌 하트 부츠", ItemGrade.E, 800, Color(0xFF7E57C2), Color(0xFFFF80AB)),
            SigDef("4", "밤만쥬 갈색 로퍼", ItemGrade.E, 800, Color(0xFFA86F44), Color(0xFFFFE082)),
            SigDef("5", "퍼플 크리스탈 유리구두", ItemGrade.L, 1600, Color(0xFFAB47BC), Color(0xFFFFE082))
        ))
        addFamily(SumikkoCharacterId.MOMONGA, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "맛있는 간식 바구니", ItemGrade.R, 200, Color(0xFFD7B99E), Color(0xFFFF80AB)),
            SigDef("2", "데빌 하트 삼지창", ItemGrade.U, 350, Color(0xFF7E57C2), Color(0xFFFF80AB)),
            SigDef("3", "하늘다람쥐 꼬리백", ItemGrade.E, 800, Color(0xFF9ED5F8), Color(0xFFFFFFFF)),
            SigDef("4", "보라 천사악마 요술봉", ItemGrade.E, 800, Color(0xFF9575CD), Color(0xFFFFE082)),
            SigDef("5", "천사와 악마 박쥐날개", ItemGrade.L, 1600, Color(0xFF7E57C2), Color(0xFFFFB3C6))
        ))

        // ==================== 10. 랏코 & 시사 전용 (토벌 1위 검·딸기 파르페·라멘 부타·오키나와) ====================
        addFamily(SumikkoCharacterId.RAKKO, ItemCategory.HAT, listOf(
            SigDef("1", "라멘 부타 머리띠", ItemGrade.R, 200, Color(0xFFFFFEFC), Color(0xFFFF5252)),
            SigDef("2", "딸기 파르페 모자", ItemGrade.U, 350, Color(0xFFFFB3C6), Color(0xFFFFF8E1)),
            SigDef("3", "오키나와 히비스커스관", ItemGrade.E, 800, Color(0xFFFF7043), Color(0xFFFFE082)),
            SigDef("4", "토벌 1위 기사 투구", ItemGrade.E, 800, Color(0xFFFFD54F), Color(0xFFE0E0E0)),
            SigDef("5", "황금 마스터 랭킹왕관", ItemGrade.L, 1600, Color(0xFFFFB300), Color(0xFFFF5252))
        ))
        addFamily(SumikkoCharacterId.RAKKO, ItemCategory.FACE, listOf(
            SigDef("1", "든든한 랭커 미소", ItemGrade.R, 200, Color(0xFFC29B76), Color(0xFF5D4B3C)),
            SigDef("2", "파르페 보고 반짝눈", ItemGrade.U, 350, Color(0xFFFF8FAB), Color(0xFFFFE082)),
            SigDef("3", "라멘 스승님 존경눈", ItemGrade.E, 800, Color(0xFFFFA959), Color(0xFFFFFFFF)),
            SigDef("4", "토벌 1위 결의 눈빛", ItemGrade.E, 800, Color(0xFFFFCA28), Color(0xFF5D4B3C)),
            SigDef("5", "골드 히어로 스타눈", ItemGrade.L, 1600, Color(0xFFFFB300), Color(0xFFFF5252))
        ))
        addFamily(SumikkoCharacterId.RAKKO, ItemCategory.OUTFIT, listOf(
            SigDef("1", "라멘 부타 알바 유니폼", ItemGrade.R, 200, Color(0xFF5D4B3C), Color(0xFFFF5252)),
            SigDef("2", "오키나와 시사 전통복", ItemGrade.U, 400, Color(0xFFFFCC80), Color(0xFFFF7043)),
            SigDef("3", "딸기 파르페 스위트복", ItemGrade.E, 800, Color(0xFFFFCDD2), Color(0xFFFFF8E1)),
            SigDef("4", "토벌 1위 로열 기사복", ItemGrade.E, 800, Color(0xFFFFF8E1), Color(0xFFFFCA28)),
            SigDef("5", "전설의 랭킹1위 망토복", ItemGrade.L, 1600, Color(0xFFFFB300), Color(0xFFFF5252))
        ))
        addFamily(SumikkoCharacterId.RAKKO, ItemCategory.TOP, listOf(
            SigDef("1", "라멘 가게 티셔츠", ItemGrade.R, 200, Color(0xFF5D4B3C), Color(0xFFFFFFFF)),
            SigDef("2", "딸기 크림 니트", ItemGrade.U, 350, Color(0xFFFFCDD2), Color(0xFFFFFFFF)),
            SigDef("3", "오키나와 알로하 셔츠", ItemGrade.E, 800, Color(0xFFFFCC80), Color(0xFFFF7043)),
            SigDef("4", "랏코 드라이버 자켓", ItemGrade.E, 800, Color(0xFFD7CCC8), Color(0xFFFFCA28)),
            SigDef("5", "토벌 1위 황금 튜닉", ItemGrade.L, 1600, Color(0xFFFFB300), Color(0xFFFF5252))
        ))
        addFamily(SumikkoCharacterId.RAKKO, ItemCategory.BOTTOM, listOf(
            SigDef("1", "라멘 부타 허리앞치마", ItemGrade.R, 200, Color(0xFF5D4B3C), Color(0xFFFF5252)),
            SigDef("2", "딸기 생크림 치마", ItemGrade.U, 350, Color(0xFFFFE4EC), Color(0xFFFF6B8B)),
            SigDef("3", "오키나와 꽃무늬 치마", ItemGrade.E, 800, Color(0xFFFFE0B2), Color(0xFFFF7043)),
            SigDef("4", "기사단 체크 플리츠", ItemGrade.E, 800, Color(0xFFFFF8E1), Color(0xFFFFCA28)),
            SigDef("5", "골드 랭커 벨벳치마", ItemGrade.L, 1600, Color(0xFFFFB300), Color(0xFFFF5252))
        ))
        addFamily(SumikkoCharacterId.RAKKO, ItemCategory.SHOES, listOf(
            SigDef("1", "라멘 가게 장화", ItemGrade.R, 200, Color(0xFF5D4B3C), Color(0xFFFFFFFF)),
            SigDef("2", "딸기 크림 슈즈", ItemGrade.U, 350, Color(0xFFFFCDD2), Color(0xFFFF6B8B)),
            SigDef("3", "오키나와 꽃 샌들", ItemGrade.E, 800, Color(0xFFFFCC80), Color(0xFFFF7043)),
            SigDef("4", "토벌 기사 롱부츠", ItemGrade.E, 800, Color(0xFF8D6E63), Color(0xFFFFCA28)),
            SigDef("5", "황금 1위 히어로부츠", ItemGrade.L, 1600, Color(0xFFFFB300), Color(0xFFFF5252))
        ))
        addFamily(SumikkoCharacterId.RAKKO, ItemCategory.ACCESSORY, listOf(
            SigDef("1", "라멘 부타 그릇", ItemGrade.R, 200, Color(0xFFFF5252), Color(0xFFFFF59D)),
            SigDef("2", "특대 딸기 파르페", ItemGrade.U, 350, Color(0xFFFFB3C6), Color(0xFFFFF8E1)),
            SigDef("3", "슈퍼 알바 자격증", ItemGrade.E, 800, Color(0xFFFFE082), Color(0xFFFF7043)),
            SigDef("4", "랏코 미니 자동차 키링", ItemGrade.E, 800, Color(0xFF90CAF9), Color(0xFFFFD54F)),
            SigDef("5", "토벌 1위 황금 대검", ItemGrade.L, 1600, Color(0xFFFFCA28), Color(0xFFFF5252))
        ))
    }

    val items: List<ShopItem> = generalItems + signatureItems

    fun characterById(id: SumikkoCharacterId): SumikkoCharacter =
        characters.first { it.id == id }

    fun itemById(id: String?): ShopItem? =
        if (id == null) null else items.firstOrNull { it.id == id }

    fun itemsByCategory(category: ItemCategory): List<ShopItem> =
        items.filter { it.category == category }

    /**
     * 특정 캐릭터의 상점에 표시할 카테고리별 아이템 목록:
     * - 공용 아이템 12종 + 해당 캐릭터 테마 전용 아이템 5종만 필터링하여 표시 (다른 캐릭터 전용 아이템은 숨김!)
     * - 해당 캐릭터 전용 5종을 최상단에 배치하고, 이후 공용 아이템을 등급/가격 순 정렬
     */
    fun itemsForCharacterShop(category: ItemCategory, characterId: SumikkoCharacterId): List<ShopItem> {
        val theme = signatureThemeOf(characterId)
        return items
            .filter { it.category == category && (it.signatureCharacterId == null || it.signatureCharacterId == theme) }
            .sortedWith(
                compareByDescending<ShopItem> { it.signatureCharacterId == theme }
                    .thenBy { it.grade.ordinal }
                    .thenBy { it.price }
            )
    }
}
