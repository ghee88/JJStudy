package com.jjstudy.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

enum class AppTheme(
    val id: String,
    val label: String,
    val appTitle: String,
    val welcomeMessage: String,
    val emoji: String
) {
    SUMIKKO(
        id = "sumikko",
        label = "스미코구라시",
        appTitle = "스미코 공부방",
        welcomeMessage = "오늘도 즐겁게 공부해볼까? ✨",
        emoji = "🐻"
    ),
    CHIIKAWA(
        id = "chiikawa",
        label = "치이카와",
        appTitle = "치이카와 공부방",
        welcomeMessage = "야하~! 오늘도 신나게 공부하자! 💖",
        emoji = "🐹"
    );

    companion object {
        fun fromId(id: String?): AppTheme =
            entries.firstOrNull { it.id == id } ?: SUMIKKO
    }
}

@Immutable
data class AppPalette(
    val topBarBg: Color,
    val topBarBorder: Color,
    val sheetBg: Color,
    val cardBg: Color,
    val cardSoftBg: Color,
    val border: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val primaryButton: Color,
    val primaryContainer: Color,
    val primaryAccent: Color,
    val secondaryContainer: Color,
    val secondaryAccent: Color,
    val tertiaryContainer: Color,
    val tertiaryAccent: Color,
    val mathCardBg: Color,
    val mathCardBorder: Color,
    val hanjaCardBg: Color,
    val hanjaCardBorder: Color,
    val characterCardBg: Color,
    val characterCardBorder: Color,
    val keypadBg: Color,
    val keyBg: Color,
    val keyBorder: Color,
    val okKeyBg: Color,
    val okKeyBorder: Color,
    val backKeyBg: Color,
    val backKeyBorder: Color,
    val coinBg: Color,
    val coinBorder: Color
)

val SumikkoAppPalette = AppPalette(
    topBarBg = Color(0xFFFFFDF5).copy(alpha = 0.94f),
    topBarBorder = SumikkoBorder,
    sheetBg = SumikkoCream,
    cardBg = Color.White.copy(alpha = 0.94f),
    cardSoftBg = SumikkoCreamWarm,
    border = SumikkoBorder,
    textPrimary = SumikkoBrown,
    textSecondary = SumikkoBrownLight,
    primaryButton = SumikkoMintDark,
    primaryContainer = SumikkoMint,
    primaryAccent = SumikkoMintDark,
    secondaryContainer = SumikkoPink,
    secondaryAccent = SumikkoPinkAccent,
    tertiaryContainer = SumikkoSky,
    tertiaryAccent = SumikkoSkyAccent,
    mathCardBg = SumikkoMint,
    mathCardBorder = SumikkoMintDark,
    hanjaCardBg = SumikkoYellow,
    hanjaCardBorder = SumikkoCoinGold,
    characterCardBg = SumikkoPink,
    characterCardBorder = SumikkoPinkAccent,
    keypadBg = Color.White.copy(alpha = 0.96f),
    keyBg = SumikkoCreamWarm,
    keyBorder = SumikkoBorder,
    okKeyBg = SumikkoMint,
    okKeyBorder = SumikkoMintDark,
    backKeyBg = SumikkoPink,
    backKeyBorder = SumikkoPinkAccent,
    coinBg = SumikkoYellow,
    coinBorder = SumikkoCoinGoldDark.copy(alpha = 0.55f)
)

// 치이카와 테마: 맑은 하치와레 하늘 + 딸기우유 핑크 + 우사기 레몬 옐로우의 통통 튀는 만화 감성!
val ChiikawaAppPalette = AppPalette(
    topBarBg = Color(0xFFFFDCEB).copy(alpha = 0.96f),
    topBarBorder = Color(0xFFFF8EC0),
    sheetBg = Color(0xFFFFF0F7),
    cardBg = Color(0xFFFFFCFE).copy(alpha = 0.96f),
    cardSoftBg = Color(0xFFFFEAF4),
    border = Color(0xFFF5A9CA),
    textPrimary = Color(0xFF563246),
    textSecondary = Color(0xFF8B5D75),
    primaryButton = Color(0xFFFF6CA8),
    primaryContainer = Color(0xFFFFD1E6),
    primaryAccent = Color(0xFFFF6CA8),
    secondaryContainer = Color(0xFFCDEAFF),
    secondaryAccent = Color(0xFF56B0F5),
    tertiaryContainer = Color(0xFFFFF1A8),
    tertiaryAccent = Color(0xFFF2B705),
    mathCardBg = Color(0xFFCDEAFF),
    mathCardBorder = Color(0xFF56B0F5),
    hanjaCardBg = Color(0xFFFFF2B0),
    hanjaCardBorder = Color(0xFFF4B400),
    characterCardBg = Color(0xFFFFCBE3),
    characterCardBorder = Color(0xFFFF6CA8),
    keypadBg = Color(0xFFFFF2F8).copy(alpha = 0.97f),
    keyBg = Color(0xFFFFFFFF),
    keyBorder = Color(0xFFF5A9CA),
    okKeyBg = Color(0xFFFFC7E1),
    okKeyBorder = Color(0xFFFF6CA8),
    backKeyBg = Color(0xFFCDEAFF),
    backKeyBorder = Color(0xFF56B0F5),
    coinBg = Color(0xFFFFF2A6),
    coinBorder = Color(0xFFFF8EC0)
)

val LocalAppTheme = staticCompositionLocalOf { AppTheme.SUMIKKO }
val LocalAppPalette = staticCompositionLocalOf { SumikkoAppPalette }

private val SumikkoColorScheme = lightColorScheme(
    primary = SumikkoMintDark,
    onPrimary = SumikkoCream,
    primaryContainer = SumikkoMint,
    onPrimaryContainer = SumikkoBrown,
    secondary = SumikkoPinkAccent,
    onSecondary = SumikkoCream,
    secondaryContainer = SumikkoPink,
    onSecondaryContainer = SumikkoBrown,
    tertiary = SumikkoSkyAccent,
    onTertiary = SumikkoCream,
    tertiaryContainer = SumikkoSky,
    onTertiaryContainer = SumikkoBrown,
    background = SumikkoCream,
    onBackground = SumikkoBrown,
    surface = SumikkoCream,
    onSurface = SumikkoBrown,
    surfaceVariant = SumikkoCreamWarm,
    onSurfaceVariant = SumikkoBrownLight,
    outline = SumikkoBorder,
    error = SumikkoError,
    onError = SumikkoCream
)

private val ChiikawaColorScheme = lightColorScheme(
    primary = Color(0xFFFF6CA8),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD1E6),
    onPrimaryContainer = Color(0xFF563246),
    secondary = Color(0xFF56B0F5),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCDEAFF),
    onSecondaryContainer = Color(0xFF563246),
    tertiary = Color(0xFFF2B705),
    onTertiary = Color(0xFF563246),
    tertiaryContainer = Color(0xFFFFF1A8),
    onTertiaryContainer = Color(0xFF563246),
    background = Color(0xFFFFF0F7),
    onBackground = Color(0xFF563246),
    surface = Color(0xFFFFF0F7),
    onSurface = Color(0xFF563246),
    surfaceVariant = Color(0xFFFFDCEB),
    onSurfaceVariant = Color(0xFF8B5D75),
    outline = Color(0xFFF5A9CA),
    error = SumikkoError,
    onError = Color.White
)

@Composable
fun JJStudyTheme(
    appTheme: AppTheme = AppTheme.SUMIKKO,
    content: @Composable () -> Unit
) {
    val colorScheme = when (appTheme) {
        AppTheme.SUMIKKO -> SumikkoColorScheme
        AppTheme.CHIIKAWA -> ChiikawaColorScheme
    }
    val palette = when (appTheme) {
        AppTheme.SUMIKKO -> SumikkoAppPalette
        AppTheme.CHIIKAWA -> ChiikawaAppPalette
    }
    CompositionLocalProvider(
        LocalAppTheme provides appTheme,
        LocalAppPalette provides palette
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = SumikkoTypography,
            content = content
        )
    }
}
