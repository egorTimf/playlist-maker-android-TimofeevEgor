package ru.egortimf.playlistmaker.data.di

import org.koin.dsl.module
import ru.egortimf.playlistmaker.data.DemoTrackSource
import ru.egortimf.playlistmaker.data.TrackSource
import ru.egortimf.playlistmaker.data.TracksRepositoryImpl
import ru.egortimf.playlistmaker.domain.TracksRepository

internal val repositoryModule = module {
    factory<TrackSource> { DemoTrackSource() }
    factory<TracksRepository> { TracksRepositoryImpl(get()) }
}
