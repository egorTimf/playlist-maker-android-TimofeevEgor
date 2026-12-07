package ru.egortimf.playlistmaker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.egortimf.playlistmaker.domain.model.Track
import ru.egortimf.playlistmaker.presentation.search.SearchState
import ru.egortimf.playlistmaker.presentation.search.SearchViewModel
import androidx.compose.ui.unit.dp
import ru.egortimf.playlistmaker.R

@Composable
internal fun SearchScreen(
    viewModel: SearchViewModel,
    onTrackSelected: (Track) -> Unit,
    onBack: () -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current
    fun runSearch() {
        focusManager.clearFocus()
        viewModel.search(query)
    }

    Column {
        ScreenHeader(R.string.search, onBack)
        SearchInput(
            query = query,
            onQueryChanged = {
                query = it
                viewModel.clear()
            },
            onSearch = ::runSearch
        )
        when (val result = state) {
            SearchState.Initial -> Unit
            SearchState.Searching -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is SearchState.Success -> if (result.tracks.isEmpty()) {
                SearchMessage(R.string.no_tracks)
            } else {
                LazyColumn(Modifier.padding(top = 8.dp)) {
                    items(result.tracks, key = { it.id }) { track ->
                        TrackListItem(track, onClick = { onTrackSelected(track) })
                    }
                }
            }
            SearchState.Fail -> SearchMessage(R.string.search_error, onRetry = ::runSearch)
        }
    }
}

@Composable
internal fun SearchInput(query: String, onQueryChanged: (String) -> Unit, onSearch: () -> Unit) {
    val focusManager = LocalFocusManager.current
    val colors = MaterialTheme.colorScheme
    val label = stringResource(R.string.search)
    BasicTextField(
        value = query,
        onValueChange = onQueryChanged,
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyMedium.copy(color = colors.onSurface),
        cursorBrush = SolidColor(colors.primary),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = {
            focusManager.clearFocus()
            onSearch()
        }),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
            .semantics { contentDescription = label }
    ) { innerTextField ->
        Row(
            modifier = Modifier.fillMaxWidth().height(48.dp)
                .background(colors.outlineVariant, RoundedCornerShape(8.dp)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onSearch) {
                Icon(Icons.Default.Search, label, Modifier.size(20.dp), tint = colors.onSurface)
            }
            Box(Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(label, color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                }
                innerTextField()
            }
            if (query.isNotEmpty()) {
                IconButton(onClick = {
                    onQueryChanged("")
                    focusManager.clearFocus()
                }) {
                    Icon(Icons.Default.Clear, stringResource(R.string.clear_search), tint = colors.onSurface)
                }
            }
        }
    }
}

@Composable
private fun TrackListItem(track: Track, onClick: () -> Unit) {
    Surface(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(44.dp)
                    .background(MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.MusicNote, contentDescription = null)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(track.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(
                    stringResource(R.string.track_caption, track.artist, track.duration),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
        }
    }
}

@Composable
private fun SearchMessage(message: Int, onRetry: (() -> Unit)? = null) {
    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                if (onRetry == null) Icons.Default.SearchOff else Icons.Default.WarningAmber,
                contentDescription = null,
                modifier = Modifier.size(64.dp)
            )
            Text(stringResource(message), Modifier.padding(vertical = 12.dp))
            if (onRetry != null) {
                Button(onClick = onRetry) { Text(stringResource(R.string.search_retry)) }
            }
        }
    }
}
