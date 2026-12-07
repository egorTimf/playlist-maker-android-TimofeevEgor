package ru.egortimf.playlistmaker.data

import ru.egortimf.playlistmaker.data.dto.TracksSearchRequest
import ru.egortimf.playlistmaker.data.dto.TracksSearchResponse

internal fun interface NetworkClient {
    suspend fun doRequest(request: TracksSearchRequest): TracksSearchResponse
}
