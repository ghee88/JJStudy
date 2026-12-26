package com.jjstudy.app.domain.model

import androidx.compose.ui.graphics.Color

enum class CharacterSeries(val id: String, val label: String, val emoji: String) {
    SUMIKKO("sumikko", "스미코구라시", "🐻"),
    CHIIKAWA("chiikawa", "치이카와", "🐹")
}

enum class SumikkoCharacterId(val id: String) {
    // 스미코구라시 메인 5종
    SHIROKUMA("shirokuma"),
    PENGUIN("penguin"),
    TONKATSU("tonkatsu"),
    NEKO("neko"),
    TOKAGE("tokage"),
    // 스미코구라시 서브(미니코) 11종
    EBIFURAI("ebifurai"),
    TAPIOCA("tapioca"),
    FUROSHIKI("furoshiki"),
    ZASSO("zasso"),
    HOKORI("hokori"),
    OBAKE("obake"),
    NISETSUMURI("nisetsumuri"),
    SUZUME("suzume"),
    YAMA("yama"),
    AJIFURAI("ajifurai"),
    MOGURA("mogura"),
    // 치이카와 8종
    CHIIKAWA("chiikawa"),
    HACHIWARE("hachiware"),
    USAGI("usagi"),
    MOMONGA("momonga"),
    KURIMANJU("kurimanju"),
    RAKKO("rakko"),
    SHISA("shisa"),
    KANI("kani");

    companion object {
        fun fromId(id: String?): SumikkoCharacterId =
            entries.firstOrNull { it.id == id } ?: SHIROKUMA
    }
}

data class SumikkoCharacter(
    val id: SumikkoCharacterId,
    val name: String,
    val subtitle: String,
    val bodyColor: Color,
    val accentColor: Color,
    val cardBgColor: Color,
    val isSubCharacter: Boolean = false,
    val series: CharacterSeries = CharacterSeries.SUMIKKO
)

enum class ItemCategory(val id: String, val label: String, val emoji: String) {
    HAT("hat", "모자", "👒"),
    FACE("face", "표정", "😊"),
    OUTFIT("outfit", "원피스(상+하의)", "🦈"),
    TOP("top", "상의", "👚"),
    BOTTOM("bottom", "하의", "👗"),
    SHOES("shoes", "신발", "👟"),
    ACCESSORY("accessory", "악세서리", "🎀");

    companion object {
        fun fromId(id: String): ItemCategory? = entries.firstOrNull { it.id == id }
    }
}

/**
 * 5단계 아이템 등급 (N: 100 / R: 200 / U: 300~400 / E: 800 / L: 1600 코인)
 */
enum class ItemGrade(
    val code: String,
    val label: String,
    val badgeColor: Color,
    val cardTint: Color
) {
    N("N", "Normal", Color(0xFF9E9E9E), Color(0xFFF7F5F0)),
    R("R", "Rare", Color(0xFF42A5F5), Color(0xFFEDF6FF)),
    U("U", "Unique", Color(0xFFAB47BC), Color(0xFFF6EEFA)),
    E("E", "Epic", Color(0xFFEC407A), Color(0xFFFFEEF4)),
    L("L", "Legendary", Color(0xFFFFB300), Color(0xFFFFF9E6))
}

data class ShopItem(
    val id: String,
    val category: ItemCategory,
    val name: String,
    val price: Int,
    val primaryColor: Color,
    val secondaryColor: Color,
    val grade: ItemGrade,
    /** 특정 캐릭터의 특색을 살린 시그니처 아이템인 경우 해당 캐릭터 ID */
    val signatureCharacterId: SumikkoCharacterId? = null
)
