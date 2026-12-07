package ru.egortimf.playlistmaker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.rememberNavController
import org.koin.androidx.viewmodel.ext.android.viewModel
import ru.egortimf.playlistmaker.search.SearchViewModel

class MainActivity : ComponentActivity() {
    private val searchViewModel: SearchViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val preferences = getSharedPreferences("appearance", MODE_PRIVATE)
        setContent {
            val systemDark = isSystemInDarkTheme()
            var darkOverride by remember {
                mutableStateOf(
                    if (preferences.contains("dark_theme")) preferences.getBoolean("dark_theme", false)
                    else null
                )
            }
            val darkTheme = darkOverride ?: systemDark
            PlaylistTheme(darkTheme = darkTheme) {
                PlaylistHost(
                    navController = rememberNavController(),
                    darkTheme = darkTheme,
                    searchViewModel = searchViewModel,
                    onThemeChanged = { enabled ->
                        darkOverride = enabled
                        preferences.edit().putBoolean("dark_theme", enabled).apply()
                    }
                )
            }
        }
    }
}
