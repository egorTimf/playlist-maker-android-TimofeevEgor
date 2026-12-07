package ru.egortimf.playlistmaker.search

import ru.egortimf.playlistmaker.domain.Track

internal sealed interface SearchState {
    data object Initial : SearchState
    data object Searching : SearchState
    data class Success(val tracks: List<Track>) : SearchState
    data object Fail : SearchState
}
