package ru.egortimf.playlistmaker.data

import ru.egortimf.playlistmaker.domain.Track
import ru.egortimf.playlistmaker.domain.TracksRepository

internal class TracksRepositoryImpl(private val source: TrackSource) : TracksRepository {
    override suspend fun searchTracks(expression: String): List<Track> {
        val phrase = expression.trim()
        if (phrase.isEmpty()) return emptyList()
        return source.tracks()
            .filter { it.title.contains(phrase, ignoreCase = true) }
            .map { Track(it.id, it.title, it.artist, it.duration) }
    }
}
