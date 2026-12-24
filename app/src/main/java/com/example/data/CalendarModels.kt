package com.example.data

import androidx.annotation.DrawableRes

enum class EventBadge {
    LIBUR_NASIONAL,
    CUTI_BERSAMA,
    HARI_BESAR_ISLAM,
}

enum class AppTab {
    KALENDER,
    HARI_BESAR,
    MASJID,
}

enum class HolidayFilter {
    SEMUA,
    ISLAM,
    LIBUR_NASIONAL,
    CUTI_BERSAMA,
}

data class CalendarEvent(
    val month: Int, // 1..12
    val day: Int,   // 1..31
    val title: String,
    val detail: String,
    val badge: EventBadge,
    val isIslamic: Boolean = false,
) {
    val dateKey: String get() = "%04d-%02d-%02d".format(2027, month, day)
}

data class HijriDate(
    val day: Int,
    val monthName: String,
    val year: Int,
) {
    val fullLabel: String get() = "$day $monthName $year H"
}

data class CalendarDay(
    val month: Int,      // 1..12
    val day: Int,        // 1..31
    val dayOfWeek: Int,  // 1=Senin .. 6=Sabtu, 7=Minggu
    val hijri: HijriDate,
    val isRamadan: Boolean,
    val isNationalHoliday: Boolean,
    val isCutiBersama: Boolean,
    val isIslamicObservance: Boolean,
    val events: List<CalendarEvent>,
) {
    val dateKey: String get() = "%04d-%02d-%02d".format(2027, month, day)
    val isSaturday: Boolean get() = dayOfWeek == 6
    val isSunday: Boolean get() = dayOfWeek == 7
}

data class HijriMonthStart(
    val hijriLabel: String,
    val gregorianLabel: String,
    val month: Int,
    val day: Int,
)

data class MajorIslamicItem(
    val dateLabel: String,
    val title: String,
    val hijriNote: String,
    val month: Int,
    val day: Int,
)

data class CalendarMonthData(
    val month: Int, // 1..12
    val name: String,
    val shortName: String,
    val hijriRange: String,
    val monthStartNote: String,
    @DrawableRes val photoRes: Int,
    val photoCaption: String,
    val daysInMonth: Int,
    val firstDayOfWeek: Int, // 1=Senin .. 7=Minggu
    val days: List<CalendarDay>,
    val legendItems: List<MonthLegendItem>,
)

data class MonthLegendItem(
    val dateLabel: String,
    val title: String,
    val badge: EventBadge,
    val month: Int,
    val day: Int,
)
