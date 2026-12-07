package ru.egortimf.playlistmaker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.egortimf.playlistmaker.R

@Composable
internal fun TrackScreen(title: String, artist: String, duration: String, onBack: () -> Unit) {
    Column {
        ScreenHeader(R.string.track_details, onBack)
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.headlineSmall)
            Text(artist, style = MaterialTheme.typography.titleMedium)
            Text(duration, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
