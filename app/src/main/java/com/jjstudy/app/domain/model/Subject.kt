package com.jjstudy.app.domain.model

import androidx.compose.ui.graphics.Color
import com.jjstudy.app.ui.theme.SumikkoMint
import com.jjstudy.app.ui.theme.SumikkoMintDark

/**
 * 확장 가능한 과목 모델. 향후 국어, 영어 등을 추가할 수 있습니다.
 */
enum class Subject(
    val id: String,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val containerColor: Color,
    val accentColor: Color,
    val enabled: Boolean = true
) {
    MATH(
        id = "math",
        title = "수학",
        subtitle = "덧셈/뺄셈 · 구구단 연습하기",
        emoji = "🧮",
        containerColor = SumikkoMint,
        accentColor = SumikkoMintDark,
        enabled = true
    )
}
