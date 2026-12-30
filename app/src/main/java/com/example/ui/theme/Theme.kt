package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ClinicLightColorScheme = lightColorScheme(
    primary = MedicalBlue,
    onPrimary = Color.White,
    primaryContainer = MedicalSky,
    onPrimaryContainer = MedicalBlueDark,
    secondary = MedicalBlueLight,
    onSecondary = Color.White,
    secondaryContainer = LightCyan,
    onSecondaryContainer = MedicalBlueDark,
    tertiary = SoftGreen,
    onTertiary = Color.White,
    tertiaryContainer = SoftGreenTint,
    onTertiaryContainer = Color(0xFF14532D),
    background = PorcelainBg,
    onBackground = InkPrimary,
    surface = SurfaceWhite,
    onSurface = InkPrimary,
    surfaceVariant = SurfaceAlt,
    onSurfaceVariant = InkSecondary,
    outline = CardBorderStrong,
    outlineVariant = CardBorder,
)

private val ClinicShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun SereneCareTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ClinicLightColorScheme,
        typography = ClinicTypography,
        shapes = ClinicShapes,
        content = content,
    )
}
