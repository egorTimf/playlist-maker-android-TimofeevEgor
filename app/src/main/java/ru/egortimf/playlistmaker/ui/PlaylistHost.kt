package ru.egortimf.playlistmaker.ui

import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ru.egortimf.playlistmaker.domain.model.Track
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf
import ru.egortimf.playlistmaker.R

internal enum class PlaylistScreen { Main, Search, Settings, Track }

@Composable
internal fun PlaylistHost(
    navController: NavHostController,
    darkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit
) {
    val context = LocalContext.current
    fun open(screen: PlaylistScreen) {
        navController.navigate(screen.name) { launchSingleTop = true }
    }
    fun openTrack(track: Track) {
        navController.navigate(PlaylistScreen.Track.name + "/" + track.id) {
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
                    viewModel = koinViewModel(),
                    onTrackSelected = ::openTrack,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(
                route = PlaylistScreen.Track.name + "/{trackId}",
                arguments = listOf(navArgument("trackId") { type = NavType.IntType })
            ) { entry ->
                val trackId = requireNotNull(entry.arguments).getInt("trackId")
                TrackScreen(
                    viewModel = koinViewModel(parameters = { parametersOf(trackId) }),
                    onBack = { navController.popBackStack() }
                )
            }
            composable(PlaylistScreen.Settings.name) {
                SettingsScreen(darkTheme, onThemeChanged, onBack = { navController.popBackStack() })
            }
        }
    }
}
