package ru.egortimf.playlistmaker

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.egortimf.playlistmaker.data.di.repositoryModule
import ru.egortimf.playlistmaker.presentation.search.searchModule
import ru.egortimf.playlistmaker.presentation.track.trackModule

class PlaylistApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@PlaylistApplication)
            modules(repositoryModule, searchModule, trackModule)
        }
    }
}
