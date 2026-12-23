package com.jjstudy.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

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

@Composable
fun JJStudyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SumikkoColorScheme,
        typography = SumikkoTypography,
        content = content
    )
}
