
package com.example.myfunds.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ==========================================
// 1. MYFUNDS COLOR PALETTE
// ==========================================

object MyFundsColors {

    // Primary brand colors
    val Teal = Color(0xFF79BFC2)
    val TealDark = Color(0xFF367F86)
    val TealLight = Color(0xFFDDF0F0)

    // Lavender colors
    val Lavender = Color(0xFFDCC5EA)
    val LavenderLight = Color(0xFFF3E4FA)
    val LavenderDark = Color(0xFFAA80C8)

    // Blue colors
    val Periwinkle = Color(0xFFB0BFE3)
    val PeriwinkleLight = Color(0xFFE3EAF8)

    // Background colors
    val Background = Color(0xFFF8F7FA)
    val White = Color(0xFFFFFFFF)
    val SurfaceVariant = Color(0xFFF1EFF5)

    // Text colors
    val TextPrimary = Color(0xFF202B30)
    val TextSecondary = Color(0xFF64717D)
    val TextDisabled = Color(0xFFA5ADB5)

    // Financial status colors
    val Success = Color(0xFF4CA181)
    val SuccessBackground = Color(0xFFE5F2E5)

    val Error = Color(0xFFE66E7C)
    val ErrorBackground = Color(0xFFF9DEDE)

    val Warning = Color(0xFFE7AD65)
    val WarningBackground = Color(0xFFFFF0DA)

    val Info = Color(0xFF789BC9)
    val InfoBackground = Color(0xFFE3ECF9)

    // UI details
    val Border = Color(0xFFE2E5EC)
    val Divider = Color(0xFFF0F0F3)
    val IconBackground = Color(0xFFF0DDF9)
}

// ==========================================
// 2. LIGHT COLOR SCHEME
// ==========================================

private val LightColorScheme = lightColorScheme(

    primary = MyFundsColors.Teal,
    onPrimary = MyFundsColors.TextPrimary,
    primaryContainer = MyFundsColors.TealLight,
    onPrimaryContainer = Color(0xFF24484A),

    secondary = MyFundsColors.Lavender,
    onSecondary = Color(0xFF30243A),
    secondaryContainer = MyFundsColors.LavenderLight,
    onSecondaryContainer = Color(0xFF483354),

    tertiary = MyFundsColors.Periwinkle,
    onTertiary = Color(0xFF27334D),
    tertiaryContainer = MyFundsColors.PeriwinkleLight,
    onTertiaryContainer = Color(0xFF354767),

    background = MyFundsColors.Background,
    onBackground = MyFundsColors.TextPrimary,

    surface = MyFundsColors.White,
    onSurface = MyFundsColors.TextPrimary,

    surfaceVariant = MyFundsColors.SurfaceVariant,
    onSurfaceVariant = MyFundsColors.TextSecondary,

    error = MyFundsColors.Error,
    onError = Color.White,
    errorContainer = MyFundsColors.ErrorBackground,
    onErrorContainer = Color(0xFF8C3030),

    outline = MyFundsColors.Border,
    outlineVariant = MyFundsColors.Divider,

    inversePrimary = MyFundsColors.TealDark
)

// ==========================================
// 3. DARK COLOR SCHEME
// ==========================================

private val DarkColorScheme = darkColorScheme(

    primary = Color(0xFF91D0D1),
    onPrimary = Color(0xFF183638),
    primaryContainer = Color(0xFF315D60),
    onPrimaryContainer = Color(0xFFDDF0F0),

    secondary = Color(0xFFDCC5EA),
    onSecondary = Color(0xFF382A42),
    secondaryContainer = Color(0xFF574365),
    onSecondaryContainer = Color(0xFFF3E4FA),

    tertiary = Color(0xFFB0BFE3),
    onTertiary = Color(0xFF26334C),
    tertiaryContainer = Color(0xFF40516F),
    onTertiaryContainer = Color(0xFFE3EAF8),

    background = Color(0xFF171A20),
    onBackground = Color(0xFFF1F0F5),

    surface = Color(0xFF20242B),
    onSurface = Color(0xFFF1F0F5),

    surfaceVariant = Color(0xFF30333D),
    onSurfaceVariant = Color(0xFFC2C4CF),

    error = Color(0xFFFF9A9F),
    onError = Color(0xFF601B25),
    errorContainer = Color(0xFF702F38),
    onErrorContainer = Color(0xFFFFDADB),

    outline = Color(0xFF606571),
    outlineVariant = Color(0xFF414550),

    inversePrimary = MyFundsColors.TealDark
)

// ==========================================
// 4. TYPOGRAPHY
// ==========================================

private val MyFundsTypography = Typography(

    displayLarge = TextStyle(
        fontSize = 36.sp,
        fontWeight = FontWeight.Bold
    ),

    headlineLarge = TextStyle(
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold
    ),

    headlineMedium = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    ),

    headlineSmall = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    ),

    titleLarge = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold
    ),

    titleMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold
    ),

    titleSmall = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold
    ),

    bodyLarge = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    ),

    bodyMedium = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal
    ),

    bodySmall = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal
    ),

    labelLarge = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold
    ),

    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
    ),

    labelSmall = TextStyle(
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium
    )
)

// ==========================================
// 5. SHAPES
// ==========================================

private val MyFundsShapes = Shapes(

    small = RoundedCornerShape(12.dp),

    medium = RoundedCornerShape(20.dp),

    large = RoundedCornerShape(28.dp),

    extraLarge = RoundedCornerShape(32.dp)
)

// ==========================================
// 6. MYFUNDS APPLICATION THEME
// ==========================================

@Composable
fun MyFundsTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {

    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MyFundsTypography,
        shapes = MyFundsShapes,
        content = content
    )
}
 