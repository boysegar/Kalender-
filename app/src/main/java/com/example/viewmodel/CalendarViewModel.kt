package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppTab
import com.example.data.CalendarDay
import com.example.data.CalendarEvent
import com.example.data.EventBadge
import com.example.data.HolidayFilter
import com.example.data.Kalender2027Data
import com.example.data.NotesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

data class CalendarUiState(
    val activeTab: AppTab = AppTab.KALENDER,
    val selectedMonthIndex: Int = 0, // 0..11
    val selectedDay: CalendarDay? = null,
    val holidayFilter: HolidayFilter = HolidayFilter.SEMUA,
    val searchQuery: String = "",
    val previewPhotoMonthIndex: Int? = null, // null = closed, 0..11 = month photo, -1 = cover photo
    val notes: Map<String, String> = emptyMap(),
    val todayKey: String? = null,
) {
    val filteredEvents: List<CalendarEvent>
        get() {
            val base = when (holidayFilter) {
                HolidayFilter.SEMUA -> Kalender2027Data.allEvents
                HolidayFilter.ISLAM -> Kalender2027Data.allEvents.filter { it.isIslamic }
                HolidayFilter.LIBUR_NASIONAL -> Kalender2027Data.allEvents.filter { it.badge == EventBadge.LIBUR_NASIONAL }
                HolidayFilter.CUTI_BERSAMA -> Kalender2027Data.allEvents.filter { it.badge == EventBadge.CUTI_BERSAMA }
            }
            val q = searchQuery.trim().lowercase()
            if (q.isEmpty()) return base
            return base.filter { event ->
                val monthName = Kalender2027Data.monthNames[event.month - 1].lowercase()
                event.title.lowercase().contains(q) ||
                    event.detail.lowercase().contains(q) ||
                    monthName.contains(q) ||
                    event.day.toString() == q
            }
        }
}

class CalendarViewModel(application: Application) : AndroidViewModel(application) {

    private val notesRepository = NotesRepository(application.applicationContext)

    private val initialToday = computeInitialToday()

    private val _activeTab = MutableStateFlow(AppTab.KALENDER)
    private val _selectedMonthIndex = MutableStateFlow(initialToday.first)
    private val _selectedDay = MutableStateFlow<CalendarDay?>(null)
    private val _holidayFilter = MutableStateFlow(HolidayFilter.SEMUA)
    private val _searchQuery = MutableStateFlow("")
    private val _previewPhotoMonthIndex = MutableStateFlow<Int?>(null)

    val uiState: StateFlow<CalendarUiState> = combine(
        _activeTab,
        _selectedMonthIndex,
        _selectedDay,
        _holidayFilter,
        _searchQuery,
    ) { tab, monthIdx, day, filter, query ->
        CalendarUiState(
            activeTab = tab,
            selectedMonthIndex = monthIdx,
            selectedDay = day,
            holidayFilter = filter,
            searchQuery = query,
            todayKey = initialToday.second,
        )
    }.combine(_previewPhotoMonthIndex) { state, photoIdx ->
        state.copy(previewPhotoMonthIndex = photoIdx)
    }.combine(notesRepository.allNotes) { state, notes ->
        state.copy(notes = notes)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CalendarUiState(
            selectedMonthIndex = initialToday.first,
            todayKey = initialToday.second,
        ),
    )

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    fun selectTab(tab: AppTab) {
        _activeTab.value = tab
    }

    fun selectMonth(index: Int) {
        _selectedMonthIndex.value = index.coerceIn(0, 11)
    }

    fun openDayDetail(day: CalendarDay) {
        _selectedDay.value = day
    }

    fun closeDayDetail() {
        _selectedDay.value = null
    }

    fun jumpToDate(month: Int, day: Int, openSheet: Boolean = true) {
        val monthIdx = (month - 1).coerceIn(0, 11)
        _selectedMonthIndex.value = monthIdx
        _activeTab.value = AppTab.KALENDER
        if (openSheet) {
            _selectedDay.value = Kalender2027Data.getDay(month, day)
        }
    }

    fun setHolidayFilter(filter: HolidayFilter) {
        _holidayFilter.value = filter
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun openPhotoPreview(monthIndex: Int) {
        _previewPhotoMonthIndex.value = monthIndex
    }

    fun closePhotoPreview() {
        _previewPhotoMonthIndex.value = null
    }

    fun saveNote(dateKey: String, text: String) {
        viewModelScope.launch {
            if (text.isBlank()) {
                notesRepository.deleteNote(dateKey)
                _toastMessage.value = "Catatan dihapus"
            } else {
                notesRepository.saveNote(dateKey, text)
                _toastMessage.value = "Catatan tersimpan"
            }
        }
    }

    fun deleteNote(dateKey: String) {
        viewModelScope.launch {
            notesRepository.deleteNote(dateKey)
            _toastMessage.value = "Catatan dihapus"
        }
    }

    fun clearToastMessage() {
        _toastMessage.value = null
    }

    private fun computeInitialToday(): Pair<Int, String?> {
        val cal = Calendar.getInstance()
        val year = cal.get(Calendar.YEAR)
        return if (year == 2027) {
            val m = cal.get(Calendar.MONTH) // 0..11
            val d = cal.get(Calendar.DAY_OF_MONTH)
            m to "%04d-%02d-%02d".format(2027, m + 1, d)
        } else {
            0 to null
        }
    }
}
