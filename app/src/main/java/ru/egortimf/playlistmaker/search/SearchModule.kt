package ru.egortimf.playlistmaker.search

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

internal val searchModule = module {
    viewModelOf(::SearchViewModel)
}
