package ru.egortimf.playlistmaker.data.di

import org.koin.dsl.module
import ru.egortimf.playlistmaker.data.NetworkClient
import ru.egortimf.playlistmaker.data.network.DemoNetworkClient
import ru.egortimf.playlistmaker.data.network.TracksRepositoryImpl
import ru.egortimf.playlistmaker.domain.api.TracksRepository

internal val repositoryModule = module {
    factory<NetworkClient> { DemoNetworkClient() }
    factory<TracksRepository> { TracksRepositoryImpl(get()) }
}
