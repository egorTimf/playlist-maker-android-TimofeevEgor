package ru.egortimf.playlistmaker.domain.api

import ru.egortimf.playlistmaker.domain.model.Track

internal interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
    suspend fun loadTrackDetail(trackId: Int): Track?
}
