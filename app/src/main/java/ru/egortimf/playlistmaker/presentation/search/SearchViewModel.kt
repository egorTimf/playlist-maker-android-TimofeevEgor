package ru.egortimf.playlistmaker.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.egortimf.playlistmaker.domain.api.TracksRepository

internal class SearchViewModel(private val tracksRepository: TracksRepository) : ViewModel() {
    private val screenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val state = screenState.asStateFlow()
    private var request: Job? = null

    fun search(expression: String) {
        clear()
        if (expression.isBlank()) return
        screenState.value = SearchState.Searching
        request = viewModelScope.launch {
            screenState.value = try {
                SearchState.Success(tracksRepository.searchTracks(expression))
            } catch (_: IOException) {
                SearchState.Fail
            }
        }
    }

    fun clear() {
        request?.cancel()
        request = null
        screenState.value = SearchState.Initial
    }
}
