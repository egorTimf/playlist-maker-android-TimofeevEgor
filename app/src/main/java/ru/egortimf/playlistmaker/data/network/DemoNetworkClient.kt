package ru.egortimf.playlistmaker.data.network

import kotlinx.coroutines.delay
import ru.egortimf.playlistmaker.data.NetworkClient
import ru.egortimf.playlistmaker.data.dto.TrackDto
import ru.egortimf.playlistmaker.data.dto.TracksSearchRequest
import ru.egortimf.playlistmaker.data.dto.TracksSearchResponse

internal class DemoNetworkClient : NetworkClient {
    override suspend fun doRequest(request: TracksSearchRequest): TracksSearchResponse {
        delay(3_000)
        val matches = catalog.filter { it.trackName.contains(request.expression, ignoreCase = true) }
        return TracksSearchResponse(200, matches)
    }

    override suspend fun loadTrack(trackId: Int): TrackDto? {
        delay(3_000)
        return catalog.firstOrNull { it.id == trackId }
    }

    private val catalog = listOf(
        TrackDto(1, "Smells Like Teen Spirit", "Nirvana", 301_000),
        TrackDto(2, "Billie Jean", "Michael Jackson", 294_000),
        TrackDto(3, "Stayin' Alive", "Bee Gees", 285_000),
        TrackDto(4, "Whole Lotta Love", "Led Zeppelin", 334_000),
        TrackDto(5, "Sweet Child O' Mine", "Guns N' Roses", 356_000),
        TrackDto(6, "Bohemian Rhapsody", "Queen", 355_000),
        TrackDto(7, "Somebody to Love", "Queen", 296_000),
        TrackDto(8, "Can't Help Falling in Love", "Elvis Presley", 182_000),
        TrackDto(9, "Come As You Are", "Nirvana", 219_000)
    )
}
