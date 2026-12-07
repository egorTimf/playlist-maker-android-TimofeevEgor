package ru.egortimf.playlistmaker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.egortimf.playlistmaker.R

@Composable
internal fun MainScreen(
    onSearch: () -> Unit,
    onPlaylists: () -> Unit,
    onFavorites: () -> Unit,
    onSettings: () -> Unit
) {
    Surface(Modifier.fillMaxSize()) {
        Column {
            Surface(color = PlaylistBlue, contentColor = Color.White) {
                Row(
                    modifier = Modifier.fillMaxWidth().height(64.dp).padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(R.string.app_name), style = MaterialTheme.typography.titleLarge)
                }
            }
            MenuItem(stringResource(R.string.search), Icons.Default.Search, onClick = onSearch)
            MenuItem(stringResource(R.string.playlists), Icons.Default.LibraryMusic, onClick = onPlaylists)
            MenuItem(stringResource(R.string.favorites), Icons.Default.FavoriteBorder, onClick = onFavorites)
            MenuItem(stringResource(R.string.settings), Icons.Default.Settings, onClick = onSettings)
        }
    }
}

@Composable
internal fun MenuItem(
    label: String,
    icon: ImageVector,
    trailingIcon: Boolean = false,
    onClick: () -> Unit
) {
    Surface(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth().height(64.dp).padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!trailingIcon) {
                    Icon(icon, contentDescription = null)
                    Spacer(Modifier.width(16.dp))
                }
                Text(label, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                Icon(if (trailingIcon) icon else Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}
