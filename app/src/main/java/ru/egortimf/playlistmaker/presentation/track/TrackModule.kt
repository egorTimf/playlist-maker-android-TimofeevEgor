package ru.egortimf.playlistmaker.presentation.track

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

internal val trackModule = module {
    viewModel { (trackId: Int) -> TrackViewModel(trackId, get()) }
}
