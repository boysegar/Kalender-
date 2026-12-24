package com.example.ui.components

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.CalendarDay
import com.example.data.EventBadge
import com.example.data.Kalender2027Data
import com.example.ui.theme.CalendarTheme

@Composable
fun EventBadgePill(
    badge: EventBadge,
    compact: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val colors = CalendarTheme.colors
    val (bg, fg, label) = when (badge) {
        EventBadge.LIBUR_NASIONAL -> Triple(
            colors.holidayRed,
            Color.White,
            if (compact) "LN" else "Libur Nasional",
        )
        EventBadge.CUTI_BERSAMA -> Triple(
            colors.cutiPurple,
            Color.White,
            if (compact) "CB" else "Cuti Bersama",
        )
        EventBadge.HARI_BESAR_ISLAM -> Triple(
            colors.goldDot,
            Color.White,
            if (compact) "HI" else "Hari Besar Islam",
        )
    }

    Surface(
        color = bg,
        shape = RoundedCornerShape(if (compact) 4.dp else 8.dp),
        modifier = modifier,
    ) {
        Text(
            text = label,
            color = fg,
            style = if (compact) {
                MaterialTheme.typography.labelSmall.copy(
                    fontSize = 8.sp,
                    lineHeight = 9.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.2.sp,
                )
            } else {
                MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
            },
            modifier = Modifier.padding(
                horizontal = if (compact) 3.5.dp else 8.dp,
                vertical = if (compact) 1.5.dp else 4.dp,
            ),
            maxLines = 1,
        )
    }
}

@Composable
fun EventMarkerSquare(
    badge: EventBadge,
    modifier: Modifier = Modifier,
) {
    val colors = CalendarTheme.colors
    when (badge) {
        EventBadge.LIBUR_NASIONAL -> {
            Surface(
                color = colors.holidayRedBg,
                border = BorderStroke(1.5.dp, colors.holidayRed),
                shape = RoundedCornerShape(4.dp),
                modifier = modifier.size(12.dp),
            ) {}
        }
        EventBadge.CUTI_BERSAMA -> {
            Surface(
                color = colors.cutiPurpleBg,
                border = BorderStroke(1.5.dp, colors.cutiPurple),
                shape = RoundedCornerShape(4.dp),
                modifier = modifier.size(12.dp),
            ) {}
        }
        EventBadge.HARI_BESAR_ISLAM -> {
            Box(
                modifier = modifier
                    .size(11.dp)
                    .clip(CircleShape)
                    .background(colors.goldDot),
            )
        }
    }
}

@Composable
fun PhotoPreviewDialog(
    photoRes: Int,
    title: String,
    subtitle: String,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.94f))
                .padding(horizontal = 8.dp, vertical = 16.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp)),
                ) {
                    Image(
                        painter = painterResource(id = photoRes),
                        contentDescription = title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f),
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.BottomStart)
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f)),
                                ),
                            )
                            .padding(16.dp),
                    ) {
                        Column {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                            )
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f),
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Surface(
                        color = Color.White.copy(alpha = 0.16f),
                        shape = CircleShape,
                    ) {
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("close_photo_preview_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Tutup foto",
                                tint = Color.White,
                            )
                        }
                    }
                }
            }
        }
    }
}

fun shareDateText(context: Context, day: CalendarDay, note: String) {
    val lines = buildString {
        appendLine("Kalender 2027 · Masjid Agung Sudirman")
        appendLine("Tanggal: ${Kalender2027Data.formatFullGregorianDate(day)}")
        appendLine("Hijriyah: ${day.hijri.fullLabel} (Ummul Qura)")
        if (day.isRamadan) {
            appendLine("Bulan suci Ramadan 1448 H")
        }
        if (day.events.isNotEmpty()) {
            appendLine()
            appendLine("Keterangan:")
            day.events.forEach { ev ->
                val tag = when (ev.badge) {
                    EventBadge.LIBUR_NASIONAL -> "[LN]"
                    EventBadge.CUTI_BERSAMA -> "[CB]"
                    EventBadge.HARI_BESAR_ISLAM -> "[Islam]"
                }
                appendLine("• $tag ${ev.title}")
            }
        }
        if (note.isNotBlank()) {
            appendLine()
            appendLine("Catatan: $note")
        }
    }
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "Kalender 2027 - ${day.day} ${Kalender2027Data.monthNames[day.month - 1]}")
        putExtra(Intent.EXTRA_TEXT, lines.trim())
    }
    context.startActivity(Intent.createChooser(intent, "Bagikan Tanggal"))
}

fun shareMajorIslamicSummary(context: Context) {
    val text = buildString {
        appendLine("Kalender 2027 · Masjid Agung Sudirman")
        appendLine("Denpasar, Bali · 1448–1449 Hijriyah")
        appendLine()
        appendLine("Hari Besar Islam 2027:")
        Kalender2027Data.coverMajorIslamicDays.forEach { item ->
            appendLine("• ${item.dateLabel} — ${item.title} (${item.hijriNote})")
        }
        appendLine()
        append("Tanggal Hijriyah menurut kalender Ummul Qura; hari besar mengikuti SKB 3 Menteri 2027.")
    }
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "Hari Besar Islam 2027 - Masjid Agung Sudirman")
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(intent, "Bagikan Jadwal 2027"))
}

fun photoForPreviewIndex(index: Int): Triple<Int, String, String> {
    if (index == -1) {
        return Triple(
            R.drawable.mosque_cover,
            "Masjid Agung Sudirman",
            "Denpasar, Bali · Kalender 2027 (1448–1449 H)",
        )
    }
    val monthData = Kalender2027Data.months[index.coerceIn(0, 11)]
    return Triple(
        monthData.photoRes,
        "${monthData.name} 2027 · ${monthData.hijriRange}",
        monthData.photoCaption,
    )
}
