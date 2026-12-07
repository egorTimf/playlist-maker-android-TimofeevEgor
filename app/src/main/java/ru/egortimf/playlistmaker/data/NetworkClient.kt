package ru.egortimf.playlistmaker.data

import ru.egortimf.playlistmaker.data.dto.TrackDto
import ru.egortimf.playlistmaker.data.dto.TracksSearchRequest
import ru.egortimf.playlistmaker.data.dto.TracksSearchResponse

internal interface NetworkClient {
    suspend fun doRequest(request: TracksSearchRequest): TracksSearchResponse
    suspend fun loadTrack(trackId: Int): TrackDto?
}
