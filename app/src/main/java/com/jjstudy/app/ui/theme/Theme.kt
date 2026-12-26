package com.jjstudy.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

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

val LocalAppTheme = staticCompositionLocalOf { AppTheme.SUMIKKO }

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
    primary = ChiikawaPinkAccent,
    onPrimary = ChiikawaCream,
    primaryContainer = ChiikawaPink,
    onPrimaryContainer = SumikkoBrown,
    secondary = ChiikawaSkyAccent,
    onSecondary = ChiikawaCream,
    secondaryContainer = ChiikawaSky,
    onSecondaryContainer = SumikkoBrown,
    tertiary = SumikkoCoinGold,
    onTertiary = SumikkoBrown,
    tertiaryContainer = ChiikawaYellow,
    onTertiaryContainer = SumikkoBrown,
    background = ChiikawaCream,
    onBackground = SumikkoBrown,
    surface = ChiikawaCream,
    onSurface = SumikkoBrown,
    surfaceVariant = ChiikawaPink.copy(alpha = 0.35f),
    onSurfaceVariant = SumikkoBrownLight,
    outline = SumikkoPinkAccent.copy(alpha = 0.55f),
    error = SumikkoError,
    onError = ChiikawaCream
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
    CompositionLocalProvider(LocalAppTheme provides appTheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = SumikkoTypography,
            content = content
        )
    }
}
