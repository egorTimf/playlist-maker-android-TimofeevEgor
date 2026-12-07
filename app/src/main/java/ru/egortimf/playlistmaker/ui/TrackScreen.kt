package ru.egortimf.playlistmaker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.egortimf.playlistmaker.R
import ru.egortimf.playlistmaker.domain.model.Track
import ru.egortimf.playlistmaker.presentation.track.TrackScreenState
import ru.egortimf.playlistmaker.presentation.track.TrackViewModel

@Composable
internal fun TrackScreen(viewModel: TrackViewModel, onBack: () -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Column {
        ScreenHeader(R.string.track_details, onBack)
        when (val current = state) {
            TrackScreenState.Initial -> TrackStatus(R.string.track_load_hint, viewModel::loadTrack)
            TrackScreenState.Loading -> TrackStatus(R.string.track_loading, isLoading = true)
            is TrackScreenState.Content -> TrackContent(current.track)
            TrackScreenState.Error -> TrackStatus(R.string.track_load_error, viewModel::loadTrack)
        }
    }
}

@Composable
private fun TrackStatus(message: Int, onLoad: (() -> Unit)? = null, isLoading: Boolean = false) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        if (isLoading) CircularProgressIndicator()
        Text(stringResource(message))
        if (onLoad != null) {
            Button(onClick = onLoad) { Text(stringResource(R.string.load_track)) }
        }
    }
}

@Composable
private fun TrackContent(track: Track) {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Icon(Icons.Default.MusicNote, contentDescription = null, Modifier.size(64.dp))
        Text(track.title, style = MaterialTheme.typography.headlineSmall)
        Text(track.artist, style = MaterialTheme.typography.titleMedium)
        Text(track.duration, style = MaterialTheme.typography.bodyMedium)
    }
}
