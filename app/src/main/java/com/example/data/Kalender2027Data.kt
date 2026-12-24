package com.example.data

import com.example.R

object Kalender2027Data {

    val dayNamesShort = listOf("SEN", "SEL", "RAB", "KAM", "JUM", "SAB", "MIN")
    val dayNamesFull = listOf("Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu")

    val monthNames = listOf(
        "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember",
    )

    val monthShortNames = listOf(
        "Jan", "Feb", "Mar", "Apr", "Mei", "Jun",
        "Jul", "Agt", "Sep", "Okt", "Nov", "Des",
    )

    val hijriMonthStarts: List<HijriMonthStart> = listOf(
        HijriMonthStart("1 Syaban 1448 H", "9 Januari 2027", 1, 9),
        HijriMonthStart("1 Ramadan 1448 H", "8 Februari 2027", 2, 8),
        HijriMonthStart("1 Syawal 1448 H", "9 Maret 2027", 3, 9),
        HijriMonthStart("1 Zulkaidah 1448 H", "8 April 2027", 4, 8),
        HijriMonthStart("1 Zulhijah 1448 H", "7 Mei 2027", 5, 7),
        HijriMonthStart("1 Muharam 1449 H", "6 Juni 2027", 6, 6),
        HijriMonthStart("1 Safar 1449 H", "5 Juli 2027", 7, 5),
        HijriMonthStart("1 Rabiulawal 1449 H", "3 Agustus 2027", 8, 3),
        HijriMonthStart("1 Rabiulakhir 1449 H", "2 September 2027", 9, 2),
        HijriMonthStart("1 Jumadilawal 1449 H", "1 Oktober 2027", 10, 1),
        HijriMonthStart("1 Jumadilakhir 1449 H", "31 Oktober 2027", 10, 31),
        HijriMonthStart("1 Rajab 1449 H", "29 November 2027", 11, 29),
        HijriMonthStart("1 Syaban 1449 H", "29 Desember 2027", 12, 29),
    )

    val coverMajorIslamicDays: List<MajorIslamicItem> = listOf(
        MajorIslamicItem("5 Januari", "Isra Mikraj Nabi Muhammad SAW", "27 Rajab 1448 H · libur nasional", 1, 5),
        MajorIslamicItem("8 Februari", "Awal Ramadan", "1 Ramadan 1448 H · perkiraan", 2, 8),
        MajorIslamicItem("24 Februari", "Nuzulul Quran", "17 Ramadan 1448 H", 2, 24),
        MajorIslamicItem("10–11 Maret", "Idul Fitri", "1–2 Syawal 1448 H · libur nasional", 3, 10),
        MajorIslamicItem("16 Mei", "Hari Arafah", "9 Zulhijah 1448 H", 5, 16),
        MajorIslamicItem("17 Mei", "Idul Adha", "10 Zulhijah 1448 H · libur nasional", 5, 17),
        MajorIslamicItem("6 Juni", "Tahun Baru Islam", "1 Muharam 1449 H · libur nasional", 6, 6),
        MajorIslamicItem("15 Juni", "Hari Asyura", "10 Muharam 1449 H", 6, 15),
        MajorIslamicItem("15 Agustus", "Maulid Nabi Muhammad SAW", "12 Rabiulawal 1449 H · libur nasional", 8, 15),
        MajorIslamicItem("26 Desember", "Isra Mikraj Nabi Muhammad SAW", "27 Rajab 1449 H · libur nasional", 12, 26),
    )

    val allEvents: List<CalendarEvent> = listOf(
        // Januari
        CalendarEvent(1, 1, "Tahun Baru 2027 Masehi", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),
        CalendarEvent(1, 5, "Isra Mikraj Nabi Muhammad SAW 1448 H", "27 Rajab 1448 H · Libur Nasional", EventBadge.LIBUR_NASIONAL, isIslamic = true),
        CalendarEvent(1, 23, "Nisfu Syaban", "15 Syaban 1448 H · Peringatan Islam", EventBadge.HARI_BESAR_ISLAM, isIslamic = true),

        // Februari
        CalendarEvent(2, 5, "Cuti bersama Tahun Baru Imlek", "Cuti Bersama SKB 3 Menteri 2027", EventBadge.CUTI_BERSAMA),
        CalendarEvent(2, 6, "Tahun Baru Imlek 2578 Kongzili", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),
        CalendarEvent(2, 8, "Awal Ramadan 1448 H", "1 Ramadan 1448 H · perkiraan (menunggu sidang isbat)", EventBadge.HARI_BESAR_ISLAM, isIslamic = true),
        CalendarEvent(2, 24, "Nuzulul Quran", "17 Ramadan 1448 H · Peringatan turunnya Al-Qur'an", EventBadge.HARI_BESAR_ISLAM, isIslamic = true),

        // Maret
        CalendarEvent(3, 8, "Hari Suci Nyepi, Tahun Baru Saka 1949", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),
        CalendarEvent(3, 9, "Cuti bersama Idul Fitri 1448 H", "Cuti Bersama SKB 3 Menteri 2027", EventBadge.CUTI_BERSAMA, isIslamic = true),
        CalendarEvent(3, 10, "Idul Fitri 1448 H (1 Syawal)", "1 Syawal 1448 H · Libur Nasional", EventBadge.LIBUR_NASIONAL, isIslamic = true),
        CalendarEvent(3, 11, "Idul Fitri 1448 H (2 Syawal)", "2 Syawal 1448 H · Libur Nasional", EventBadge.LIBUR_NASIONAL, isIslamic = true),
        CalendarEvent(3, 12, "Cuti bersama Idul Fitri 1448 H", "Cuti Bersama SKB 3 Menteri 2027", EventBadge.CUTI_BERSAMA, isIslamic = true),
        CalendarEvent(3, 15, "Cuti bersama Idul Fitri 1448 H", "Cuti Bersama SKB 3 Menteri 2027", EventBadge.CUTI_BERSAMA, isIslamic = true),
        CalendarEvent(3, 25, "Cuti bersama Wafat Yesus Kristus", "Cuti Bersama SKB 3 Menteri 2027", EventBadge.CUTI_BERSAMA),
        CalendarEvent(3, 26, "Wafat Yesus Kristus", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),
        CalendarEvent(3, 28, "Kebangkitan Yesus Kristus (Paskah)", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),

        // Mei
        CalendarEvent(5, 1, "Hari Buruh Internasional", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),
        CalendarEvent(5, 6, "Kenaikan Yesus Kristus", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),
        CalendarEvent(5, 16, "Hari Arafah", "9 Zulhijah 1448 H · Hari Besar Islam", EventBadge.HARI_BESAR_ISLAM, isIslamic = true),
        CalendarEvent(5, 17, "Idul Adha 1448 H", "10 Zulhijah 1448 H · Libur Nasional", EventBadge.LIBUR_NASIONAL, isIslamic = true),
        CalendarEvent(5, 18, "Cuti bersama Idul Adha 1448 H", "Cuti Bersama SKB 3 Menteri 2027", EventBadge.CUTI_BERSAMA, isIslamic = true),
        CalendarEvent(5, 18, "Hari Tasyrik (11 Zulhijah 1448 H)", "Hari Tasyrik 18–20 Mei (11–13 Zulhijah 1448 H)", EventBadge.HARI_BESAR_ISLAM, isIslamic = true),
        CalendarEvent(5, 19, "Cuti bersama Hari Raya Waisak", "Cuti Bersama SKB 3 Menteri 2027", EventBadge.CUTI_BERSAMA),
        CalendarEvent(5, 19, "Hari Tasyrik (12 Zulhijah 1448 H)", "Hari Tasyrik 18–20 Mei (11–13 Zulhijah 1448 H)", EventBadge.HARI_BESAR_ISLAM, isIslamic = true),
        CalendarEvent(5, 20, "Hari Raya Waisak 2571 BE", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),
        CalendarEvent(5, 20, "Hari Tasyrik (13 Zulhijah 1448 H)", "Hari Tasyrik 18–20 Mei (11–13 Zulhijah 1448 H)", EventBadge.HARI_BESAR_ISLAM, isIslamic = true),

        // Juni
        CalendarEvent(6, 1, "Hari Lahir Pancasila", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),
        CalendarEvent(6, 6, "Tahun Baru Islam 1449 H", "1 Muharam 1449 H · Libur Nasional", EventBadge.LIBUR_NASIONAL, isIslamic = true),
        CalendarEvent(6, 15, "Hari Asyura", "10 Muharam 1449 H · Peringatan Islam", EventBadge.HARI_BESAR_ISLAM, isIslamic = true),

        // Agustus
        CalendarEvent(8, 15, "Maulid Nabi Muhammad SAW", "12 Rabiulawal 1449 H · Libur Nasional", EventBadge.LIBUR_NASIONAL, isIslamic = true),
        CalendarEvent(8, 17, "Proklamasi Kemerdekaan", "Hari Ulang Tahun ke-82 Kemerdekaan RI · Libur Nasional", EventBadge.LIBUR_NASIONAL),

        // Desember
        CalendarEvent(12, 24, "Cuti bersama Kelahiran Yesus Kristus (Natal)", "Cuti Bersama SKB 3 Menteri 2027", EventBadge.CUTI_BERSAMA),
        CalendarEvent(12, 25, "Kelahiran Yesus Kristus (Natal)", "Libur Nasional SKB 3 Menteri 2027", EventBadge.LIBUR_NASIONAL),
        CalendarEvent(12, 26, "Isra Mikraj Nabi Muhammad SAW 1449 H", "27 Rajab 1449 H · Libur Nasional", EventBadge.LIBUR_NASIONAL, isIslamic = true),
    )

    // Titik emas (Islamic observances) matching every dot in the PDF grid cells
    private val islamicDotDates = setOf(
        1 to 5,
        1 to 23,
        2 to 8,
        2 to 24,
        3 to 10,
        3 to 11,
        5 to 16,
        5 to 17,
        5 to 18,
        5 to 19,
        5 to 20,
        6 to 6,
        6 to 15,
        8 to 15,
        12 to 26,
    )

    // Exact month-level legend list matching the footer of each PDF page
    private val monthLegends: Map<Int, List<MonthLegendItem>> = mapOf(
        1 to listOf(
            MonthLegendItem("1 Januari", "Tahun Baru 2027 Masehi", EventBadge.LIBUR_NASIONAL, 1, 1),
            MonthLegendItem("5 Januari", "Isra Mikraj Nabi Muhammad SAW 1448 H (27 Rajab)", EventBadge.LIBUR_NASIONAL, 1, 5),
            MonthLegendItem("23 Januari", "Nisfu Syaban (15 Syaban 1448 H)", EventBadge.HARI_BESAR_ISLAM, 1, 23),
        ),
        2 to listOf(
            MonthLegendItem("5 Februari", "Cuti bersama Tahun Baru Imlek", EventBadge.CUTI_BERSAMA, 2, 5),
            MonthLegendItem("6 Februari", "Tahun Baru Imlek 2578 Kongzili", EventBadge.LIBUR_NASIONAL, 2, 6),
            MonthLegendItem("8 Februari", "Awal Ramadan 1448 H (1 Ramadan, perkiraan)", EventBadge.HARI_BESAR_ISLAM, 2, 8),
            MonthLegendItem("24 Februari", "Nuzulul Quran (17 Ramadan 1448 H)", EventBadge.HARI_BESAR_ISLAM, 2, 24),
        ),
        3 to listOf(
            MonthLegendItem("8 Maret", "Hari Suci Nyepi, Tahun Baru Saka 1949", EventBadge.LIBUR_NASIONAL, 3, 8),
            MonthLegendItem("9, 12 & 15 Maret", "Cuti bersama Idul Fitri 1448 H", EventBadge.CUTI_BERSAMA, 3, 9),
            MonthLegendItem("10–11 Maret", "Idul Fitri 1448 H (1–2 Syawal)", EventBadge.LIBUR_NASIONAL, 3, 10),
            MonthLegendItem("25 Maret", "Cuti bersama Wafat Yesus Kristus", EventBadge.CUTI_BERSAMA, 3, 25),
            MonthLegendItem("26 Maret", "Wafat Yesus Kristus", EventBadge.LIBUR_NASIONAL, 3, 26),
            MonthLegendItem("28 Maret", "Kebangkitan Yesus Kristus (Paskah)", EventBadge.LIBUR_NASIONAL, 3, 28),
        ),
        4 to emptyList(),
        5 to listOf(
            MonthLegendItem("1 Mei", "Hari Buruh Internasional", EventBadge.LIBUR_NASIONAL, 5, 1),
            MonthLegendItem("6 Mei", "Kenaikan Yesus Kristus", EventBadge.LIBUR_NASIONAL, 5, 6),
            MonthLegendItem("16 Mei", "Hari Arafah (9 Zulhijah 1448 H)", EventBadge.HARI_BESAR_ISLAM, 5, 16),
            MonthLegendItem("17 Mei", "Idul Adha 1448 H (10 Zulhijah)", EventBadge.LIBUR_NASIONAL, 5, 17),
            MonthLegendItem("18 Mei", "Cuti bersama Idul Adha 1448 H", EventBadge.CUTI_BERSAMA, 5, 18),
            MonthLegendItem("19 Mei", "Cuti bersama Hari Raya Waisak", EventBadge.CUTI_BERSAMA, 5, 19),
            MonthLegendItem("20 Mei", "Hari Raya Waisak 2571 BE", EventBadge.LIBUR_NASIONAL, 5, 20),
            MonthLegendItem("18–20 Mei", "Hari Tasyrik (11–13 Zulhijah 1448 H)", EventBadge.HARI_BESAR_ISLAM, 5, 18),
        ),
        6 to listOf(
            MonthLegendItem("1 Juni", "Hari Lahir Pancasila", EventBadge.LIBUR_NASIONAL, 6, 1),
            MonthLegendItem("6 Juni", "Tahun Baru Islam 1449 H (1 Muharam)", EventBadge.LIBUR_NASIONAL, 6, 6),
            MonthLegendItem("15 Juni", "Hari Asyura (10 Muharam 1449 H)", EventBadge.HARI_BESAR_ISLAM, 6, 15),
        ),
        7 to emptyList(),
        8 to listOf(
            MonthLegendItem("15 Agustus", "Maulid Nabi Muhammad SAW (12 Rabiulawal 1449 H)", EventBadge.LIBUR_NASIONAL, 8, 15),
            MonthLegendItem("17 Agustus", "Proklamasi Kemerdekaan", EventBadge.LIBUR_NASIONAL, 8, 17),
        ),
        9 to emptyList(),
        10 to emptyList(),
        11 to emptyList(),
        12 to listOf(
            MonthLegendItem("24 Desember", "Cuti bersama Kelahiran Yesus Kristus (Natal)", EventBadge.CUTI_BERSAMA, 12, 24),
            MonthLegendItem("25 Desember", "Kelahiran Yesus Kristus (Natal)", EventBadge.LIBUR_NASIONAL, 12, 25),
            MonthLegendItem("26 Desember", "Isra Mikraj Nabi Muhammad SAW 1449 H (27 Rajab)", EventBadge.LIBUR_NASIONAL, 12, 26),
        ),
    )

    private val eventsByDate: Map<Pair<Int, Int>, List<CalendarEvent>> =
        allEvents.groupBy { it.month to it.day }

    // Exact Hijri date segments matching every single page of the PDF
    private fun hijriFor(month: Int, day: Int): HijriDate = when (month) {
        1 -> if (day <= 8) HijriDate(22 + day, "Rajab", 1448) else HijriDate(day - 8, "Syaban", 1448)
        2 -> if (day <= 7) HijriDate(23 + day, "Syaban", 1448) else HijriDate(day - 7, "Ramadan", 1448)
        3 -> if (day <= 8) HijriDate(21 + day, "Ramadan", 1448) else HijriDate(day - 8, "Syawal", 1448)
        4 -> if (day <= 7) HijriDate(23 + day, "Syawal", 1448) else HijriDate(day - 7, "Zulkaidah", 1448)
        5 -> if (day <= 6) HijriDate(23 + day, "Zulkaidah", 1448) else HijriDate(day - 6, "Zulhijah", 1448)
        6 -> if (day <= 5) HijriDate(25 + day, "Zulhijah", 1448) else HijriDate(day - 5, "Muharam", 1449)
        7 -> if (day <= 4) HijriDate(25 + day, "Muharam", 1449) else HijriDate(day - 4, "Safar", 1449)
        8 -> if (day <= 2) HijriDate(27 + day, "Safar", 1449) else HijriDate(day - 2, "Rabiulawal", 1449)
        9 -> if (day == 1) HijriDate(30, "Rabiulawal", 1449) else HijriDate(day - 1, "Rabiulakhir", 1449)
        10 -> if (day <= 30) HijriDate(day, "Jumadilawal", 1449) else HijriDate(1, "Jumadilakhir", 1449)
        11 -> if (day <= 28) HijriDate(day + 1, "Jumadilakhir", 1449) else HijriDate(day - 28, "Rajab", 1449)
        12 -> if (day <= 28) HijriDate(day + 2, "Rajab", 1449) else HijriDate(day - 28, "Syaban", 1449)
        else -> HijriDate(1, "Rajab", 1448)
    }

    private fun isRamadanDate(month: Int, day: Int): Boolean =
        (month == 2 && day >= 8) || (month == 3 && day <= 8)

    private data class MonthMeta(
        val month: Int,
        val daysInMonth: Int,
        val firstDayOfWeek: Int, // 1=Senin .. 7=Minggu
        val hijriRange: String,
        val monthStartNote: String,
        val photoRes: Int,
        val photoCaption: String,
    )

    private val monthMetas = listOf(
        MonthMeta(1, 31, 5, "23 Rajab – 23 Syaban 1448 H", "Awal bulan Hijriyah (Ummul Qura): 1 Syaban 1448 H = 9 Januari 2027", R.drawable.mosque_jan, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(2, 28, 1, "24 Syaban – 21 Ramadan 1448 H", "Awal bulan Hijriyah (Ummul Qura): 1 Ramadan 1448 H = 8 Februari 2027", R.drawable.mosque_feb, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(3, 31, 1, "22 Ramadan – 23 Syawal 1448 H", "Awal bulan Hijriyah (Ummul Qura): 1 Syawal 1448 H = 9 Maret 2027", R.drawable.mosque_mar, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(4, 30, 4, "24 Syawal – 23 Zulkaidah 1448 H", "Awal bulan Hijriyah (Ummul Qura): 1 Zulkaidah 1448 H = 8 April 2027", R.drawable.mosque_apr, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(5, 31, 6, "24 Zulkaidah – 25 Zulhijah 1448 H", "Awal bulan Hijriyah (Ummul Qura): 1 Zulhijah 1448 H = 7 Mei 2027", R.drawable.mosque_may, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(6, 30, 2, "26 Zulhijah 1448 H – 25 Muharam 1449 H", "Awal bulan Hijriyah (Ummul Qura): 1 Muharam 1449 H = 6 Juni 2027", R.drawable.mosque_jun, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(7, 31, 4, "26 Muharam – 27 Safar 1449 H", "Awal bulan Hijriyah (Ummul Qura): 1 Safar 1449 H = 5 Juli 2027", R.drawable.mosque_jul, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(8, 31, 7, "28 Safar – 29 Rabiulawal 1449 H", "Awal bulan Hijriyah (Ummul Qura): 1 Rabiulawal 1449 H = 3 Agustus 2027", R.drawable.mosque_aug, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(9, 30, 3, "30 Rabiulawal – 29 Rabiulakhir 1449 H", "Awal bulan Hijriyah (Ummul Qura): 1 Rabiulakhir 1449 H = 2 September 2027", R.drawable.mosque_sep, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(10, 31, 5, "1 Jumadilawal – 1 Jumadilakhir 1449 H", "1 Jumadilawal 1449 H = 1 Oktober 2027 · 1 Jumadilakhir 1449 H = 31 Oktober 2027", R.drawable.mosque_oct, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(11, 30, 1, "2 Jumadilakhir – 2 Rajab 1449 H", "Awal bulan Hijriyah (Ummul Qura): 1 Rajab 1449 H = 29 November 2027", R.drawable.mosque_nov, "Masjid Agung Sudirman · Denpasar, Bali"),
        MonthMeta(12, 31, 3, "3 Rajab – 3 Syaban 1449 H", "Awal bulan Hijriyah (Ummul Qura): 1 Syaban 1449 H = 29 Desember 2027", R.drawable.mosque_dec, "Masjid Agung Sudirman · Denpasar, Bali"),
    )

    val months: List<CalendarMonthData> = monthMetas.map { meta ->
        val days = (1..meta.daysInMonth).map { day ->
            val dow = ((meta.firstDayOfWeek - 1) + (day - 1)) % 7 + 1
            val dayEvents = eventsByDate[meta.month to day].orEmpty()
            CalendarDay(
                month = meta.month,
                day = day,
                dayOfWeek = dow,
                hijri = hijriFor(meta.month, day),
                isRamadan = isRamadanDate(meta.month, day),
                isNationalHoliday = dayEvents.any { it.badge == EventBadge.LIBUR_NASIONAL },
                isCutiBersama = dayEvents.any { it.badge == EventBadge.CUTI_BERSAMA },
                isIslamicObservance = (meta.month to day) in islamicDotDates,
                events = dayEvents,
            )
        }
        CalendarMonthData(
            month = meta.month,
            name = monthNames[meta.month - 1],
            shortName = monthShortNames[meta.month - 1],
            hijriRange = meta.hijriRange,
            monthStartNote = meta.monthStartNote,
            photoRes = meta.photoRes,
            photoCaption = meta.photoCaption,
            daysInMonth = meta.daysInMonth,
            firstDayOfWeek = meta.firstDayOfWeek,
            days = days,
            legendItems = monthLegends[meta.month].orEmpty(),
        )
    }

    fun getDay(month: Int, day: Int): CalendarDay? =
        months.getOrNull(month - 1)?.days?.getOrNull(day - 1)

    fun formatFullGregorianDate(calendarDay: CalendarDay): String {
        val dayName = dayNamesFull[calendarDay.dayOfWeek - 1]
        val monthName = monthNames[calendarDay.month - 1]
        return "$dayName, ${calendarDay.day} $monthName 2027"
    }

    fun countNationalHolidayDays(): Int =
        months.sumOf { m -> m.days.count { it.isNationalHoliday } }

    fun countCutiBersamaDays(): Int =
        months.sumOf { m -> m.days.count { it.isCutiBersama } }

    fun countIslamicMajorDays(): Int = coverMajorIslamicDays.size
}
