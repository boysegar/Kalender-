package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class CalendarColors(
    val headerEmerald: Color,
    val headerEmeraldEnd: Color,
    val onHeaderEmerald: Color,
    val cellDefault: Color,
    val cellEmpty: Color,
    val cellBorder: Color,
    val ramadanCell: Color,
    val ramadanBorder: Color,
    val goldDot: Color,
    val holidayRed: Color,
    val holidayRedBg: Color,
    val cutiPurple: Color,
    val cutiPurpleBg: Color,
    val saturdayBlue: Color,
    val saturdayBlueBg: Color,
    val hijriText: Color,
    val noteDot: Color,
)

private val LightCalendarColors = CalendarColors(
    headerEmerald = EmeraldDeep,
    headerEmeraldEnd = EmeraldHeader,
    onHeaderEmerald = Color(0xFFFAFBF6),
    cellDefault = CreamSurfaceVariant,
    cellEmpty = Color(0xFFF3F5EE),
    cellBorder = CreamOutline,
    ramadanCell = RamadanCellLight,
    ramadanBorder = RamadanBorderLight,
    goldDot = GoldPrimary,
    holidayRed = HolidayRedLight,
    holidayRedBg = HolidayRedBgLight,
    cutiPurple = CutiPurpleLight,
    cutiPurpleBg = CutiPurpleBgLight,
    saturdayBlue = SaturdayBlueLight,
    saturdayBlueBg = SaturdayBlueBgLight,
    hijriText = InkMuted,
    noteDot = EmeraldAccent,
)

private val DarkCalendarColors = CalendarColors(
    headerEmerald = Color(0xFF0A3825),
    headerEmeraldEnd = Color(0xFF134E35),
    onHeaderEmerald = Color(0xFFF2F6F3),
    cellDefault = NightSurfaceVariant,
    cellEmpty = Color(0xFF121C17),
    cellBorder = NightOutline,
    ramadanCell = RamadanCellDark,
    ramadanBorder = RamadanBorderDark,
    goldDot = GoldLight,
    holidayRed = HolidayRedDark,
    holidayRedBg = HolidayRedBgDark,
    cutiPurple = CutiPurpleDark,
    cutiPurpleBg = CutiPurpleBgDark,
    saturdayBlue = SaturdayBlueDark,
    saturdayBlueBg = SaturdayBlueBgDark,
    hijriText = NightInkMuted,
    noteDot = Color(0xFF6DD4A1),
)

val LocalCalendarColors = staticCompositionLocalOf { LightCalendarColors }

private val LightColorScheme = lightColorScheme(
    primary = EmeraldDeep,
    onPrimary = Color.White,
    primaryContainer = EmeraldContainerLight,
    onPrimaryContainer = EmeraldDeep,
    secondary = GoldPrimary,
    onSecondary = Color.White,
    secondaryContainer = RamadanCellLight,
    onSecondaryContainer = Color(0xFF4A3300),
    tertiary = CutiPurpleLight,
    onTertiary = Color.White,
    tertiaryContainer = CutiPurpleBgLight,
    onTertiaryContainer = CutiPurpleLight,
    error = HolidayRedLight,
    onError = Color.White,
    errorContainer = HolidayRedBgLight,
    onErrorContainer = HolidayRedLight,
    background = CreamBackground,
    onBackground = InkPrimary,
    surface = CreamSurface,
    onSurface = InkPrimary,
    surfaceVariant = CreamSurfaceVariant,
    onSurfaceVariant = InkSecondary,
    outline = CreamOutline,
    outlineVariant = CreamOutlineSubtle,
)

private val DarkColorScheme = darkColorScheme(
    primary = EmeraldSoft,
    onPrimary = EmeraldDeep,
    primaryContainer = EmeraldContainerDark,
    onPrimaryContainer = EmeraldSoft,
    secondary = GoldLight,
    onSecondary = Color(0xFF2B1C00),
    secondaryContainer = RamadanCellDark,
    onSecondaryContainer = GoldLight,
    tertiary = CutiPurpleDark,
    onTertiary = Color(0xFF1B0F45),
    tertiaryContainer = CutiPurpleBgDark,
    onTertiaryContainer = CutiPurpleDark,
    error = HolidayRedDark,
    onError = Color(0xFF490B0E),
    errorContainer = HolidayRedBgDark,
    onErrorContainer = HolidayRedDark,
    background = NightBackground,
    onBackground = NightInkPrimary,
    surface = NightSurface,
    onSurface = NightInkPrimary,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightInkSecondary,
    outline = NightOutline,
    outlineVariant = NightOutlineSubtle,
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun KalenderMasjidTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val calendarColors = if (darkTheme) DarkCalendarColors else LightCalendarColors

    CompositionLocalProvider(LocalCalendarColors provides calendarColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AppShapes,
            content = content,
        )
    }
}

object CalendarTheme {
    val colors: CalendarColors
        @Composable get() = LocalCalendarColors.current
}
