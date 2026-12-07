package ru.egortimf.playlistmaker.data.network

import java.io.IOException
import java.util.Locale
import ru.egortimf.playlistmaker.data.NetworkClient
import ru.egortimf.playlistmaker.data.dto.TracksSearchRequest
import ru.egortimf.playlistmaker.domain.api.TracksRepository
import ru.egortimf.playlistmaker.domain.model.Track

internal class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {
    override suspend fun searchTracks(expression: String): List<Track> {
        val phrase = expression.trim()
        if (phrase.isEmpty()) return emptyList()

        val response = networkClient.doRequest(TracksSearchRequest(phrase))
        if (response.resultCode != 200) {
            throw IOException("Track search failed with status ${response.resultCode}")
        }
        return response.results.map {
            val seconds = it.trackTimeMillis / 1_000
            val duration = String.format(Locale.ROOT, "%02d:%02d", seconds / 60, seconds % 60)
            Track(it.id, it.trackName, it.artistName, duration)
        }
    }
}
