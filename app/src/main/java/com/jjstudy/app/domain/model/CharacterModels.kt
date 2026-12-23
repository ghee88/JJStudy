package com.jjstudy.app.domain.model

import androidx.compose.ui.graphics.Color

enum class SumikkoCharacterId(val id: String) {
    // 메인 5종
    SHIROKUMA("shirokuma"),
    PENGUIN("penguin"),
    TONKATSU("tonkatsu"),
    NEKO("neko"),
    TOKAGE("tokage"),
    // 서브(미니코) 11종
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
    MOGURA("mogura");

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
    val isSubCharacter: Boolean = false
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

data class ShopItem(
    val id: String,
    val category: ItemCategory,
    val name: String,
    val price: Int,
    val primaryColor: Color,
    val secondaryColor: Color,
    val tierLabel: String
)
