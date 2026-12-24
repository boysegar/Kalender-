package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.Mosque
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppTab
import com.example.ui.components.DayDetailSheet
import com.example.ui.components.PhotoPreviewDialog
import com.example.ui.components.photoForPreviewIndex
import com.example.ui.screens.CalendarScreen
import com.example.ui.screens.HolidaysScreen
import com.example.ui.screens.MasjidInfoScreen
import com.example.ui.theme.CalendarTheme
import com.example.ui.theme.KalenderMasjidTheme
import com.example.viewmodel.CalendarViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KalenderMasjidTheme {
                KalenderMasjidApp()
            }
        }
    }
}

private data class NavDestination(
    val tab: AppTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val navDestinations = listOf(
    NavDestination(
        tab = AppTab.KALENDER,
        labelRes = R.string.tab_calendar,
        selectedIcon = Icons.Filled.CalendarMonth,
        unselectedIcon = Icons.Outlined.CalendarMonth,
        testTag = "nav_tab_kalender",
    ),
    NavDestination(
        tab = AppTab.HARI_BESAR,
        labelRes = R.string.tab_holidays,
        selectedIcon = Icons.Filled.Event,
        unselectedIcon = Icons.Outlined.Event,
        testTag = "nav_tab_hari_besar",
    ),
    NavDestination(
        tab = AppTab.MASJID,
        labelRes = R.string.tab_info,
        selectedIcon = Icons.Filled.Mosque,
        unselectedIcon = Icons.Outlined.Mosque,
        testTag = "nav_tab_masjid",
    ),
)

@Composable
private fun KalenderMasjidApp(
    viewModel: CalendarViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(toastMessage) {
        val msg = toastMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearToastMessage()
        }
    }

    // Back button returns to Kalender tab from secondary tabs
    BackHandler(enabled = uiState.activeTab != AppTab.KALENDER) {
        viewModel.selectTab(AppTab.KALENDER)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 700.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                    ) {
                        navDestinations.forEach { dest ->
                            val selected = uiState.activeTab == dest.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        style = MaterialTheme.typography.labelMedium,
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = CalendarTheme.colors.headerEmerald,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                modifier = Modifier.testTag(dest.testTag),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.windowInsetsPadding(WindowInsets(0, 0, 0, 0)),
                    ) {
                        navDestinations.forEach { dest ->
                            val selected = uiState.activeTab == dest.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        style = MaterialTheme.typography.labelMedium,
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = CalendarTheme.colors.headerEmerald,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                ),
                                modifier = Modifier.testTag(dest.testTag),
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    Crossfade(
                        targetState = uiState.activeTab,
                        label = "mainTabCrossfade",
                    ) { tab ->
                        when (tab) {
                            AppTab.KALENDER -> CalendarScreen(
                                selectedMonthIndex = uiState.selectedMonthIndex,
                                notes = uiState.notes,
                                todayKey = uiState.todayKey,
                                onSelectMonth = viewModel::selectMonth,
                                onDayClick = viewModel::openDayDetail,
                                onPhotoClick = viewModel::openPhotoPreview,
                            )

                            AppTab.HARI_BESAR -> HolidaysScreen(
                                events = uiState.filteredEvents,
                                selectedFilter = uiState.holidayFilter,
                                searchQuery = uiState.searchQuery,
                                onFilterChange = viewModel::setHolidayFilter,
                                onSearchChange = viewModel::setSearchQuery,
                                onEventClick = { event ->
                                    viewModel.jumpToDate(event.month, event.day, openSheet = true)
                                },
                            )

                            AppTab.MASJID -> MasjidInfoScreen(
                                notes = uiState.notes,
                                onJumpToDate = { m, d ->
                                    viewModel.jumpToDate(m, d, openSheet = true)
                                },
                                onCoverPhotoClick = { viewModel.openPhotoPreview(-1) },
                            )
                        }
                    }
                }
            }
        }
    }

    // Selected Date Detail Sheet
    val selectedDay = uiState.selectedDay
    if (selectedDay != null) {
        DayDetailSheet(
            day = selectedDay,
            savedNote = uiState.notes[selectedDay.dateKey].orEmpty(),
            isToday = selectedDay.dateKey == uiState.todayKey,
            onSaveNote = { text -> viewModel.saveNote(selectedDay.dateKey, text) },
            onDeleteNote = { viewModel.deleteNote(selectedDay.dateKey) },
            onDismiss = viewModel::closeDayDetail,
        )
    }

    // Fullscreen Mosque Photo Lightbox
    val previewIdx = uiState.previewPhotoMonthIndex
    if (previewIdx != null) {
        val (photoRes, title, subtitle) = photoForPreviewIndex(previewIdx)
        PhotoPreviewDialog(
            photoRes = photoRes,
            title = title,
            subtitle = subtitle,
            onDismiss = viewModel::closePhotoPreview,
        )
    }
}
