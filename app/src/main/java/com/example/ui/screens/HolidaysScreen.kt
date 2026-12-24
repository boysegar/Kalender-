package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.EventBusy
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CalendarEvent
import com.example.data.EventBadge
import com.example.data.HolidayFilter
import com.example.data.Kalender2027Data
import com.example.ui.components.EventBadgePill
import com.example.ui.theme.CalendarTheme

@Composable
fun HolidaysScreen(
    events: List<CalendarEvent>,
    selectedFilter: HolidayFilter,
    searchQuery: String,
    onFilterChange: (HolidayFilter) -> Unit,
    onSearchChange: (String) -> Unit,
    onEventClick: (CalendarEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = CalendarTheme.colors
    val grouped = remember(events) { events.groupBy { it.month } }
    val islamCount = remember { Kalender2027Data.countIslamicMajorDays() }
    val lnCount = remember { Kalender2027Data.countNationalHolidayDays() }
    val cbCount = remember { Kalender2027Data.countCutiBersamaDays() }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Hero Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(212.dp)
                        .clip(RoundedCornerShape(22.dp)),
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.mosque_cover),
                        contentDescription = "Masjid Agung Sudirman",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color.Transparent,
                                        colors.headerEmerald.copy(alpha = 0.35f),
                                        colors.headerEmerald.copy(alpha = 0.94f),
                                    ),
                                ),
                            ),
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.Bottom,
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "SKB 3 MENTERI 2027",
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.goldDot,
                            )
                            Text(
                                text = "Hari Besar & Libur",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White,
                            )
                            Text(
                                text = "1448–1449 Hijriyah · Masjid Agung Sudirman",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.88f),
                            )
                        }
                        Box(modifier = Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            SummaryStatChip(label = "$islamCount Islam", color = colors.goldDot)
                            SummaryStatChip(label = "$lnCount LN", color = colors.holidayRed)
                            SummaryStatChip(label = "$cbCount CB", color = colors.cutiPurple)
                        }
                    }
                }
            }

            // Search Input
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text(stringResource(R.string.search_holiday_hint)) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { onSearchChange("") },
                                modifier = Modifier.testTag("clear_search_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Hapus pencarian",
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("holiday_search_input"),
                )
            }

            // Filter Chips Row
            item {
                val filterItems = listOf(
                    HolidayFilter.SEMUA to stringResource(R.string.filter_all),
                    HolidayFilter.ISLAM to stringResource(R.string.filter_islamic),
                    HolidayFilter.LIBUR_NASIONAL to stringResource(R.string.filter_ln),
                    HolidayFilter.CUTI_BERSAMA to stringResource(R.string.filter_cb),
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(filterItems) { (filter, label) ->
                        val selected = selectedFilter == filter
                        FilterChip(
                            selected = selected,
                            onClick = { onFilterChange(filter) },
                            label = { Text(label) },
                            shape = RoundedCornerShape(12.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = colors.headerEmerald,
                                selectedLabelColor = colors.onHeaderEmerald,
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("filter_chip_${filter.name.lowercase()}"),
                        )
                    }
                }
            }

            if (grouped.isEmpty()) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.EventBusy,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(36.dp),
                            )
                            Text(
                                text = "Tidak ada hasil ditemukan",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = "Coba ubah filter atau kata kunci pencarian.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            } else {
                grouped.forEach { (month, monthEvents) ->
                    item(key = "header_$month") {
                        Text(
                            text = "${Kalender2027Data.monthNames[month - 1]} 2027",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(top = 6.dp, bottom = 2.dp),
                        )
                    }
                    items(
                        items = monthEvents,
                        key = { "${it.month}_${it.day}_${it.title}" },
                    ) { event ->
                        HolidayEventRow(
                            event = event,
                            onClick = { onEventClick(event) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryStatChip(label: String, color: Color) {
    Surface(
        color = color.copy(alpha = 0.92f),
        shape = RoundedCornerShape(8.dp),
    ) {
        Text(
            text = label,
            color = Color.White,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
        )
    }
}

@Composable
private fun HolidayEventRow(
    event: CalendarEvent,
    onClick: () -> Unit,
) {
    val colors = CalendarTheme.colors
    val dayObj = Kalender2027Data.getDay(event.month, event.day)
    val accentBg = when (event.badge) {
        EventBadge.LIBUR_NASIONAL -> colors.holidayRedBg
        EventBadge.CUTI_BERSAMA -> colors.cutiPurpleBg
        EventBadge.HARI_BESAR_ISLAM -> colors.ramadanCell
    }
    val accentFg = when (event.badge) {
        EventBadge.LIBUR_NASIONAL -> colors.holidayRed
        EventBadge.CUTI_BERSAMA -> colors.cutiPurple
        EventBadge.HARI_BESAR_ISLAM -> colors.goldDot
    }

    Surface(
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("holiday_row_${event.month}_${event.day}"),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Date Block
            Surface(
                color = accentBg,
                border = BorderStroke(1.dp, accentFg.copy(alpha = 0.45f)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.size(width = 50.dp, height = 52.dp),
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = event.day.toString(),
                        color = accentFg,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    )
                    Text(
                        text = Kalender2027Data.monthShortNames[event.month - 1].uppercase(),
                        color = accentFg,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EventBadgePill(event.badge, compact = true)
                    if (event.isIslamic && event.badge != EventBadge.HARI_BESAR_ISLAM) {
                        EventBadgePill(EventBadge.HARI_BESAR_ISLAM, compact = true)
                    }
                    if (dayObj != null) {
                        Text(
                            text = dayObj.hijri.fullLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                Text(
                    text = event.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = event.detail,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Buka di kalender",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
