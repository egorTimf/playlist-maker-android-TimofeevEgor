package ru.egortimf.playlistmaker.presentation.track

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.egortimf.playlistmaker.domain.api.TracksRepository
import ru.egortimf.playlistmaker.domain.model.Track

internal sealed interface TrackScreenState {
    data object Initial : TrackScreenState
    data object Loading : TrackScreenState
    data class Content(val track: Track) : TrackScreenState
    data object Error : TrackScreenState
}

internal class TrackViewModel(
    private val trackId: Int,
    private val repository: TracksRepository
) : ViewModel() {
    private val screenState = MutableStateFlow<TrackScreenState>(TrackScreenState.Initial)
    val state = screenState.asStateFlow()

    fun loadTrack() {
        if (screenState.value == TrackScreenState.Loading) return
        screenState.value = TrackScreenState.Loading
        viewModelScope.launch {
            screenState.value = try {
                repository.loadTrackDetail(trackId)?.let { TrackScreenState.Content(it) }
                    ?: TrackScreenState.Error
            } catch (_: IOException) {
                TrackScreenState.Error
            }
        }
    }
}
