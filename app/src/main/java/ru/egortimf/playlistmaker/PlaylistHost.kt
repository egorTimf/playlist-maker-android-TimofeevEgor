package ru.egortimf.playlistmaker

import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ru.egortimf.playlistmaker.domain.Track
import ru.egortimf.playlistmaker.search.SearchViewModel

internal enum class PlaylistScreen { Main, Search, Settings, Track }

@Composable
internal fun PlaylistHost(
    navController: NavHostController,
    darkTheme: Boolean,
    searchViewModel: SearchViewModel,
    onThemeChanged: (Boolean) -> Unit
) {
    val context = LocalContext.current
    fun open(screen: PlaylistScreen) {
        navController.navigate(screen.name) { launchSingleTop = true }
    }
    fun openTrack(track: Track) {
        val parts = listOf(track.title, track.artist, track.duration).map(Uri::encode)
        navController.navigate(PlaylistScreen.Track.name + "/" + parts.joinToString("/")) {
            launchSingleTop = true
        }
    }
    fun showComingSoon(label: Int) {
        val message = context.getString(R.string.menu_toast, context.getString(label))
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    Surface(Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = PlaylistScreen.Main.name,
            modifier = Modifier.safeDrawingPadding()
        ) {
            composable(PlaylistScreen.Main.name) {
                MainScreen(
                    onSearch = { open(PlaylistScreen.Search) },
                    onPlaylists = { showComingSoon(R.string.playlists) },
                    onFavorites = { showComingSoon(R.string.favorites) },
                    onSettings = { open(PlaylistScreen.Settings) }
                )
            }
            composable(PlaylistScreen.Search.name) {
                SearchScreen(
                    viewModel = searchViewModel,
                    onTrackSelected = ::openTrack,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(PlaylistScreen.Track.name + "/{title}/{artist}/{duration}") { entry ->
                TrackScreen(
                    title = entry.arguments?.getString("title").orEmpty(),
                    artist = entry.arguments?.getString("artist").orEmpty(),
                    duration = entry.arguments?.getString("duration").orEmpty(),
                    onBack = { navController.popBackStack() }
                )
            }
            composable(PlaylistScreen.Settings.name) {
                SettingsScreen(darkTheme, onThemeChanged, onBack = { navController.popBackStack() })
            }
        }
    }
}
