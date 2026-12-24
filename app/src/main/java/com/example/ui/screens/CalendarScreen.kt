package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CalendarDay
import com.example.data.CalendarMonthData
import com.example.data.EventBadge
import com.example.data.Kalender2027Data
import com.example.ui.components.EventBadgePill
import com.example.ui.components.EventMarkerSquare
import com.example.ui.theme.CalendarTheme
import kotlinx.coroutines.launch

@Composable
fun CalendarScreen(
    selectedMonthIndex: Int,
    notes: Map<String, String>,
    todayKey: String?,
    onSelectMonth: (Int) -> Unit,
    onDayClick: (CalendarDay) -> Unit,
    onPhotoClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val pagerState = rememberPagerState(
        initialPage = selectedMonthIndex,
        pageCount = { Kalender2027Data.months.size },
    )
    val chipListState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    // Sync pager -> ViewModel
    LaunchedEffect(pagerState.currentPage) {
        if (pagerState.currentPage != selectedMonthIndex) {
            onSelectMonth(pagerState.currentPage)
        }
        chipListState.animateScrollToItem(
            index = (pagerState.currentPage - 2).coerceAtLeast(0),
        )
    }

    // Sync external jumps (e.g. from Hari Besar tab) -> pager
    LaunchedEffect(selectedMonthIndex) {
        if (pagerState.currentPage != selectedMonthIndex) {
            pagerState.animateScrollToPage(selectedMonthIndex)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Month navigation header bar + scrollable month pill strip
        Column(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxWidth()
                .padding(top = 6.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                IconButton(
                    onClick = {
                        val prev = (pagerState.currentPage - 1).coerceAtLeast(0)
                        coroutineScope.launch { pagerState.animateScrollToPage(prev) }
                    },
                    enabled = pagerState.currentPage > 0,
                    modifier = Modifier.testTag("prev_month_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "Bulan sebelumnya",
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${Kalender2027Data.months[pagerState.currentPage].name} 2027",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = stringResource(R.string.masjid_name),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                IconButton(
                    onClick = {
                        val next = (pagerState.currentPage + 1).coerceAtMost(11)
                        coroutineScope.launch { pagerState.animateScrollToPage(next) }
                    },
                    enabled = pagerState.currentPage < 11,
                    modifier = Modifier.testTag("next_month_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = "Bulan berikutnya",
                    )
                }
            }

            LazyRow(
                state = chipListState,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                itemsIndexed(Kalender2027Data.months) { index, monthData ->
                    val selected = index == pagerState.currentPage
                    val bg by animateColorAsState(
                        targetValue = if (selected) {
                            CalendarTheme.colors.headerEmerald
                        } else {
                            MaterialTheme.colorScheme.surface
                        },
                        animationSpec = spring(),
                        label = "monthChipBg",
                    )
                    val fg by animateColorAsState(
                        targetValue = if (selected) {
                            CalendarTheme.colors.onHeaderEmerald
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        animationSpec = spring(),
                        label = "monthChipFg",
                    )
                    val hasSpecial = monthData.legendItems.isNotEmpty()
                    Surface(
                        color = bg,
                        border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                coroutineScope.launch { pagerState.animateScrollToPage(index) }
                            }
                            .testTag("month_chip_${monthData.shortName.lowercase()}"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Text(
                                text = monthData.shortName,
                                color = fg,
                                style = MaterialTheme.typography.labelLarge,
                            )
                            if (hasSpecial) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (selected) CalendarTheme.colors.goldDot
                                            else CalendarTheme.colors.holidayRed.copy(alpha = 0.7f),
                                        ),
                                )
                            }
                        }
                    }
                }
            }
        }

        // Swipeable 12-month pages
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) { page ->
            val monthData = Kalender2027Data.months[page]
            MonthPageContent(
                monthData = monthData,
                notes = notes,
                todayKey = todayKey,
                onDayClick = onDayClick,
                onPhotoClick = { onPhotoClick(page) },
            )
        }
    }
}

@Composable
private fun MonthPageContent(
    monthData: CalendarMonthData,
    notes: Map<String, String>,
    todayKey: String?,
    onDayClick: (CalendarDay) -> Unit,
    onPhotoClick: () -> Unit,
) {
    val colors = CalendarTheme.colors
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Full-width Editorial Hero Card with Large Mosque Photo
            Surface(
                shape = RoundedCornerShape(22.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                color = colors.headerEmerald,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(216.dp)
                            .clickable(onClick = onPhotoClick)
                            .testTag("month_photo_card_${monthData.month}"),
                    ) {
                        Image(
                            painter = painterResource(id = monthData.photoRes),
                            contentDescription = "Foto ${monthData.name} Masjid Agung Sudirman",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomStart)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.Transparent,
                                            colors.headerEmerald.copy(alpha = 0.82f),
                                        ),
                                    ),
                                )
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = monthData.photoCaption,
                                    color = Color.White,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f),
                                )
                                Icon(
                                    imageVector = Icons.Outlined.ZoomIn,
                                    contentDescription = "Perbesar foto",
                                    tint = Color.White.copy(alpha = 0.95f),
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }

                    // Deep Emerald Month & Hijri Strip
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(colors.headerEmerald, colors.headerEmeraldEnd),
                                ),
                            )
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom,
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                Text(
                                    text = stringResource(R.string.calendar_kicker),
                                    color = colors.onHeaderEmerald.copy(alpha = 0.72f),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        letterSpacing = 1.2.sp,
                                        fontSize = 9.sp,
                                    ),
                                )
                                Text(
                                    text = "${monthData.name} 2027",
                                    color = colors.onHeaderEmerald,
                                    style = MaterialTheme.typography.headlineMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }

                            Column(
                                horizontalAlignment = Alignment.End,
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                                modifier = Modifier
                                    .weight(1.1f)
                                    .padding(start = 10.dp),
                            ) {
                                Text(
                                    text = monthData.hijriRange,
                                    color = colors.goldDot,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.5.sp,
                                        lineHeight = 13.sp,
                                    ),
                                    textAlign = TextAlign.End,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = monthData.monthStartNote,
                                    color = colors.onHeaderEmerald.copy(alpha = 0.78f),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 8.5.sp,
                                        lineHeight = 11.sp,
                                    ),
                                    textAlign = TextAlign.End,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }

            // Weekday Header Row (SEN..MIN)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                Kalender2027Data.dayNamesShort.forEachIndexed { idx, label ->
                    val (bg, fg) = when (idx) {
                        5 -> colors.saturdayBlueBg to colors.saturdayBlue
                        6 -> colors.holidayRedBg to colors.holidayRed
                        else -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    Surface(
                        color = bg,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(28.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = label,
                                color = fg,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.4.sp,
                                ),
                            )
                        }
                    }
                }
            }

            // Calendar Grid (Weeks starting Monday)
            val leadingBlanks = monthData.firstDayOfWeek - 1
            val totalCells = ((leadingBlanks + monthData.daysInMonth + 6) / 7) * 7
            val rows = totalCells / 7

            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                for (r in 0 until rows) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        for (c in 0 until 7) {
                            val cellIndex = r * 7 + c
                            val dayNum = cellIndex - leadingBlanks + 1
                            if (dayNum in 1..monthData.daysInMonth) {
                                val day = monthData.days[dayNum - 1]
                                DayCell(
                                    day = day,
                                    hasNote = notes.containsKey(day.dateKey),
                                    isToday = day.dateKey == todayKey,
                                    onClick = { onDayClick(day) },
                                    modifier = Modifier.weight(1f),
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(54.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(colors.cellEmpty)
                                        .border(
                                            width = 0.6.dp,
                                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                            shape = RoundedCornerShape(10.dp),
                                        ),
                                )
                            }
                        }
                    }
                }
            }

            // Month Holiday & Islamic Events Card
            Surface(
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Libur Nasional, Cuti Bersama & Hari Besar Islam",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }

                    if (monthData.legendItems.isEmpty()) {
                        Text(
                            text = stringResource(R.string.no_events_month),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            monthData.legendItems.forEach { item ->
                                Surface(
                                    color = Color.Transparent,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable {
                                            Kalender2027Data.getDay(item.month, item.day)?.let(onDayClick)
                                        },
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        EventMarkerSquare(
                                            badge = item.badge,
                                            modifier = Modifier.padding(top = 3.dp),
                                        )
                                        Text(
                                            text = "${item.dateLabel} — ${item.title}",
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                fontWeight = FontWeight.Medium,
                                            ),
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Footnote matching PDF
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .padding(top = 1.dp)
                            .size(16.dp),
                    )
                    Text(
                        text = stringResource(R.string.calendar_footnote),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun DayCell(
    day: CalendarDay,
    hasNote: Boolean,
    isToday: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = CalendarTheme.colors
    val backgroundColor = when {
        day.isRamadan -> colors.ramadanCell
        else -> colors.cellDefault
    }
    val borderColor = when {
        day.isNationalHoliday -> colors.holidayRed
        day.isCutiBersama -> colors.cutiPurple
        isToday -> MaterialTheme.colorScheme.primary
        day.isRamadan -> colors.ramadanBorder
        else -> colors.cellBorder
    }
    val borderWidth = when {
        day.isNationalHoliday || day.isCutiBersama || isToday -> 1.8.dp
        else -> 0.8.dp
    }
    val dateNumberColor = when {
        day.isSunday || day.isNationalHoliday -> colors.holidayRed
        day.isSaturday -> colors.saturdayBlue
        else -> MaterialTheme.colorScheme.onSurface
    }

    Box(
        modifier = modifier
            .height(54.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(backgroundColor)
            .border(borderWidth, borderColor, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp, vertical = 3.dp)
            .testTag("day_cell_${day.month}_${day.day}"),
    ) {
        // Top row: Gregorian date + LN/CB badge
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                text = day.day.toString(),
                color = dateNumberColor,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = if (day.isNationalHoliday || day.isCutiBersama || isToday) {
                        FontWeight.ExtraBold
                    } else {
                        FontWeight.Bold
                    },
                    fontSize = 14.sp,
                    lineHeight = 16.sp,
                ),
            )
            when {
                day.isNationalHoliday -> EventBadgePill(EventBadge.LIBUR_NASIONAL, compact = true)
                day.isCutiBersama -> EventBadgePill(EventBadge.CUTI_BERSAMA, compact = true)
            }
        }

        // Bottom row: Gold dot (Islamic observance) + Note dot + Hijri date
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (day.isIslamicObservance) {
                    Box(
                        modifier = Modifier
                            .size(6.5.dp)
                            .clip(CircleShape)
                            .background(colors.goldDot),
                    )
                }
                if (hasNote) {
                    Box(
                        modifier = Modifier
                            .size(5.5.dp)
                            .clip(CircleShape)
                            .background(colors.noteDot),
                    )
                }
            }

            Text(
                text = day.hijri.day.toString(),
                color = colors.hijriText,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 9.5.sp,
                    lineHeight = 10.sp,
                    fontWeight = if (day.hijri.day == 1) FontWeight.Bold else FontWeight.Medium,
                ),
                textAlign = TextAlign.End,
            )
        }
    }
}
